package com.quanlygiaoduc.service;

import com.quanlygiaoduc.dto.KhoiLuongDto;
import com.quanlygiaoduc.entity.*;
import com.quanlygiaoduc.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service tính toán khối lượng giảng dạy (giờ chuẩn quy đổi)
 *
 * ============================================================
 * CÔNG THỨC (theo Thông tư 20/2020/TT-BGDĐT + thông lệ phổ biến):
 *
 *   Giờ chuẩn = Số tiết × K_loaiMon × K_siSo
 *
 * Trong đó:
 *
 * K_loaiMon – Hệ số loại môn học:
 *   LY_THUYET : K = 1.00  (1 tiết lý thuyết = 1,0 giờ chuẩn)
 *   THUC_HANH : K = 0.65  (1 tiết thực hành = 0,65 giờ chuẩn)
 *   DO_AN     : K = 0.50  (đồ án / chuyên đề = 0,5 giờ chuẩn/tiết)
 *
 * K_siSo – Hệ số theo sĩ số lớp:
 *   ≤ 40  sv : K = 1.00
 *   41–80 sv : K = 1.20
 *   > 80  sv : K = 1.40
 *
 * Định mức chuẩn/năm (từ bảng dinh_muc – theo chức danh):
 *   GIANG_VIEN       : 220 – 500 giờ/năm → mỗi HK ≈ 110 – 250
 *   GIANG_VIEN_CHINH : 200 – 400 giờ/năm → mỗi HK ≈ 100 – 200
 *   PGS              : 150 – 400 giờ/năm → mỗi HK ≈  80 – 200
 *   GS               : 100 – 320 giờ/năm → mỗi HK ≈  50 – 160
 *
 * Đánh giá xét đạt của GV trong 1 học kỳ:
 *   tongGio ≥ dinhMucMin → ĐẠT CHUẨN
 *   tongGio < dinhMucMin → CHƯA ĐỦ GIỜ
 *   tongGio > dinhMucMax → VƯỢT ĐỊNH MỨC
 * ============================================================
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class KhoiLuongService {

    private final PhanCongRepository phanCongRepository;
    private final GiangVienRepository giangVienRepository;
    private final HeSoQuyDoiRepository heSoQuyDoiRepository;
    private final DinhMucRepository dinhMucRepository;

    // ============================================================
    // HỆ SỐ LOẠI MÔN (K_loaiMon) — Thông tư 20
    // ============================================================
    private static final double K_LY_THUYET  = 1.00;
    private static final double K_THUC_HANH  = 0.65;
    private static final double K_DO_AN      = 0.50;

    /**
     * Trả về hệ số loại môn theo loaiMon của MonHoc.
     */
    public double layHeSoLoaiMon(String loaiMon) {
        if (loaiMon == null) return K_LY_THUYET;
        return switch (loaiMon.toUpperCase()) {
            case "THUC_HANH" -> K_THUC_HANH;
            case "DO_AN"     -> K_DO_AN;
            default          -> K_LY_THUYET;  // LY_THUYET + mặc định
        };
    }

    // ============================================================
    // HỆ SỐ SĨ SỐ (K_siSo) — tính trực tiếp theo dải
    // (DB he_so_quy_doi vẫn là backup fallback)
    // ============================================================

    /**
     * Tính hệ số sĩ số theo quy tắc phổ biến TT20:
     *   ≤ 40  → 1.00
     *   41–80 → 1.20
     *   > 80  → 1.40
     *
     * Ưu tiên dùng bảng DB (he_so_quy_doi) nếu có cấu hình riêng,
     * fallback về công thức trên nếu không tìm thấy.
     */
    public double tinhHeSoSiSo(int siSo, String namHoc) {
        // Thử tra DB trước (cho phép admin tùy chỉnh từng trường)
        double heSoDb = heSoQuyDoiRepository.findHeSoPhuhop(siSo, namHoc)
                .map(HeSoQuyDoi::getHeSo)
                .orElse(-1.0);
        if (heSoDb > 0) return heSoDb;

        // Fallback: công thức chuẩn TT20
        if (siSo <= 40) return 1.00;
        if (siSo <= 80) return 1.20;
        return 1.40;
    }

    /**
     * Tương thích ngược – dùng ở chỗ cũ chỉ cần hệ số sĩ số
     */
    public double timHeSoQuyDoi(int siSo, String namHoc) {
        return tinhHeSoSiSo(siSo, namHoc);
    }

    // ============================================================
    // TÍNH GIỜ CHUẨN CHO 1 LỚP HỌC PHẦN
    // ============================================================

    /**
     * Giờ chuẩn = soTiet × K_loaiMon × K_siSo
     *
     * @param lop    Lớp học phần (cần monHoc.loaiMon và lop.siSo)
     * @param namHoc Năm học (để tra bảng hệ số sĩ số DB nếu có)
     * @return giờ chuẩn quy đổi
     */
    public double tinhGioChuan(LopHocPhan lop, String namHoc) {
        int soTiet = lop.getMonHoc().getSoTiet();
        String loaiMon = lop.getMonHoc().getLoaiMon();

        double kLoai = layHeSoLoaiMon(loaiMon);
        double kSiSo = tinhHeSoSiSo(lop.getSiSo(), namHoc);
        double gioChuan = soTiet * kLoai * kSiSo;

        log.debug("Giờ chuẩn [{}]: {} tiết × {}(loại={}) × {}(sĩ số={}) = {}h",
                lop.getMaLop(), soTiet,
                String.format("%.2f", kLoai), loaiMon,
                String.format("%.2f", kSiSo), lop.getSiSo(),
                String.format("%.2f", gioChuan));
        return gioChuan;
    }

    /**
     * Tính giờ chuẩn từ snapshot (dùng khi tạo phân công mới).
     * Trả về cả giá trị giờ chuẩn VÀ hệ số tổng hợp (kLoai × kSiSo).
     */
    public double[] tinhGioChuanVaHeSo(LopHocPhan lop, String namHoc) {
        int soTiet = lop.getMonHoc().getSoTiet();
        String loaiMon = lop.getMonHoc().getLoaiMon();
        double kLoai = layHeSoLoaiMon(loaiMon);
        double kSiSo = tinhHeSoSiSo(lop.getSiSo(), namHoc);
        double heSoTongHop = kLoai * kSiSo;
        double gioChuan = soTiet * heSoTongHop;
        return new double[]{ gioChuan, heSoTongHop };
    }

    // ============================================================
    // TỔNG GIỜ CHUẨN CỦA GIẢNG VIÊN (từ snapshot đã lưu)
    // ============================================================

    public double tinhTongGioChuan(Long giangVienId, Long hocKyId) {
        Double tong = phanCongRepository.tinhTongGioChuan(giangVienId, hocKyId);
        return tong != null ? tong : 0.0;
    }

    // ============================================================
    // ĐÁNH GIÁ ĐẠT / CHƯA ĐỦ / VƯỢT ĐỊNH MỨC
    // ============================================================

    /**
     * Tính KhoiLuongDto đầy đủ cho một giảng viên trong một học kỳ.
     *
     * Tiêu chí xét đạt (theo học kỳ):
     *   - ĐẠT CHUẨN   : tongGio ≥ dinhMucMin
     *   - CHƯA ĐỦ GIỜ : tongGio < dinhMucMin
     *   - VƯỢT ĐỊNH MỨC: tongGio > dinhMucMax
     */
    public KhoiLuongDto tinhKhoiLuong(GiangVien giangVien, Long hocKyId, String namHoc) {
        Long giangVienId = giangVien.getId();
        double tongGio = tinhTongGioChuan(giangVienId, hocKyId);

        DinhMuc dinhMuc = dinhMucRepository
                .findByChucDanhAndNamHoc(giangVien.getChucDanh(), namHoc)
                .orElse(null);

        // Định mức mặc định theo chức danh nếu chưa cấu hình
        double[] defaults = layDinhMucMacDinh(giangVien.getChucDanh());
        double dinhMucMin = dinhMuc != null ? dinhMuc.getGioChuanMin() : defaults[0];
        double dinhMucMax = dinhMuc != null ? dinhMuc.getGioChuanMax() : defaults[1];
        double dinhMucNckhMin = (dinhMuc != null && dinhMuc.getGioNckhMin() != null) ? dinhMuc.getGioNckhMin() : defaults[2];

        List<PhanCong> phanCongList = phanCongRepository
                .findPhanCongCuaGiangVien(giangVienId, hocKyId);

        return KhoiLuongDto.builder()
                .giangVienId(giangVien.getNguoiDungId())
                .hoTen(giangVien.getHoTen())
                .maNhanVien(giangVien.getMaNhanVien())
                .chucDanh(giangVien.getChucDanh())
                .tenChucDanh(giangVien.getTenChucDanh())
                .tongGioChuan(tongGio)
                .dinhMucMin(dinhMucMin)
                .dinhMucMax(dinhMucMax)
                .gioNckhMin(dinhMucNckhMin)
                .gioNckhThucTe(giangVien.getGioNckhThucTe() != null ? giangVien.getGioNckhThucTe() : 0.0)
                // gioVuot > 0  ↔  vượt max
                .gioVuot(Math.max(0, tongGio - dinhMucMax))
                // gioThieu > 0 ↔  chưa đủ min
                .gioThieu(Math.max(0, dinhMucMin - tongGio))
                .soLopDang(phanCongList.size())
                .build();
    }

    /**
     * Tính khối lượng cho tất cả giảng viên của một khoa trong một học kỳ.
     */
    public List<KhoiLuongDto> tinhKhoiLuongKhoa(Long khoaId, Long hocKyId, String namHoc) {
        List<GiangVien> giangVienList = giangVienRepository.findByKhoaId(khoaId);
        return giangVienList.stream()
                .map(gv -> tinhKhoiLuong(gv, hocKyId, namHoc))
                .collect(Collectors.toList());
    }

    // ============================================================
    // HELPER: Định mức mặc định theo chức danh (1 học kỳ)
    // Dùng khi bảng dinh_muc chưa có dòng tương ứng
    // ============================================================
    private double[] layDinhMucMacDinh(String chucDanh) {
        // Trả về mảng 3 phần tử: [gioChuanMin, gioChuanMax, gioNckhMin]
        if (chucDanh == null) return new double[]{110, 250, 50};
        return switch (chucDanh.toUpperCase()) {
            case "GS"               -> new double[]{50,  160, 150};
            case "PGS"              -> new double[]{80,  200, 100};
            case "GIANG_VIEN_CHINH" -> new double[]{110, 200, 80};
            default                 -> new double[]{110, 250, 50}; // GIANG_VIEN
        };
    }
}
