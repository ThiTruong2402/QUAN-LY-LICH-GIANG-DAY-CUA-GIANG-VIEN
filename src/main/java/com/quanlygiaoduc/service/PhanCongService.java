package com.quanlygiaoduc.service;

import com.quanlygiaoduc.dto.KiemTraResult;
import com.quanlygiaoduc.dto.PhanCongDto;
import com.quanlygiaoduc.entity.*;
import com.quanlygiaoduc.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service xử lý nghiệp vụ phân công giảng dạy
 *
 * Phân biệt ràng buộc:
 * - CỨNG: Trùng lịch → bắt buộc chặn, không thể override
 * - MỀM: Vượt định mức → cảnh báo, Trưởng khoa có thể xác nhận để lưu
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PhanCongService {

    private final PhanCongRepository phanCongRepository;
    private final LopHocPhanRepository lopHocPhanRepository;
    private final NguoiDungRepository nguoiDungRepository;
    private final HocKyRepository hocKyRepository;
    private final GiangVienRepository giangVienRepository;
    private final LichSuPhanCongRepository lichSuRepository;
    private final KhoiLuongService khoiLuongService;
    private final DinhMucRepository dinhMucRepository;

    // ============================================================
    // KIỂM TRA RÀNG BUỘC (có thể gọi qua AJAX trước khi lưu)
    // ============================================================

    /**
     * Kiểm tra đầy đủ ràng buộc cứng + mềm trước khi tạo phân công
     */
    @Transactional(readOnly = true)
    public KiemTraResult kiemTraPhanCong(Long nguoiDungId, Long lopHocPhanId, Long hocKyId) {
        KiemTraResult result = new KiemTraResult();

        // Lookup GiangVien entity từ NguoiDung ID (form gửi nguoiDung.id)
        // BUG-04: Nếu không tìm thấy GiangVien → báo lỗi sớm, tránh dùng gvId=-1 làm bypass kiểm tra
        GiangVien giangVien = giangVienRepository.findByNguoiDung_Id(nguoiDungId).orElse(null);
        if (giangVien == null) {
            result.setTrungLich(true);
            result.setThongBaoTrungLich("Không tìm thấy hồ sơ giảng viên cho tài khoản này!");
            return result;
        }
        Long gvId = giangVien.getId();

        LopHocPhan lop = lopHocPhanRepository.findById(lopHocPhanId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lớp học phần"));

        HocKy hocKy = hocKyRepository.findById(hocKyId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy học kỳ"));

        // === KIỂM TRA ĐÃ PHÂN CÔNG RỒI (chỉ tính phân công chưa bị hủy) ===
        // BUG-03: Dùng query lọc DA_HUY để cho phép phân công lại sau khi đã hủy
        if (phanCongRepository.existsByGiangVien_IdAndLopHocPhan_IdAndTrangThaiNot(
                gvId, lopHocPhanId, "DA_HUY")) {
            result.setTrungLich(true);
            result.setThongBaoTrungLich("Giảng viên này đã được phân công lớp học phần này!");
            return result;
        }

        // ===================================
        // RÀNG BUỘC CỨNG: KIỂM TRA TRÙNG LỊCH
        // ===================================
        if (lop.getThu() != null && lop.getTietBatDau() != null) {
            List<LopHocPhan> lopTrung = lopHocPhanRepository.findLopTrungLich(
                    gvId, hocKyId,
                    lop.getThu(), lop.getTietBatDau(), lop.getTietKetThuc())
                    .stream()
                    .filter(l -> !l.getId().equals(lopHocPhanId))
                    .toList();

            if (!lopTrung.isEmpty()) {
                result.setTrungLich(true);
                String tenLopTrung = lopTrung.stream()
                        .map(l -> l.getMaLop() + " (" + l.getLichHocString() + ")")
                        .findFirst().orElse("");
                result.setThongBaoTrungLich(
                    "❌ Trùng lịch với: " + tenLopTrung +
                    ". Giảng viên đang dạy " + lop.getTenThu() +
                    " tiết " + lop.getTietBatDau() + "-" + lop.getTietKetThuc() + "!");
                return result;
            }
        }

        // ===================================
        // TÍNH GIỜ CHUẨN SẼ THÊM  (TT20: soTiet × K_loaiMon × K_siSo)
        // ===================================
        double[] gioChuanVaHeSo = khoiLuongService.tinhGioChuanVaHeSo(lop, hocKy.getNamHoc());
        double gioChuanSeThem = gioChuanVaHeSo[0];
        double heSoTongHop    = gioChuanVaHeSo[1];  // K_loai × K_siSo
        result.setGioChuanSeTinh(gioChuanSeThem);
        result.setHeSoApDung(heSoTongHop);

        // ===================================
        // RÀNG BUỘC MẬM: KIỂM TRA VƯỢT ĐỊNH MỨC
        // ===================================
        double tongHienTai = khoiLuongService.tinhTongGioChuan(gvId, hocKyId);
        double tongSauKhiThem = tongHienTai + gioChuanSeThem;
        result.setTongGioChuanHienTai(tongHienTai);
        result.setGioChuanSeThem(gioChuanSeThem);
        result.setTongSauKhiThem(tongSauKhiThem);

        if (giangVien != null) {
            DinhMuc dinhMuc = dinhMucRepository
                    .findByChucDanhAndNamHoc(giangVien.getChucDanh(), hocKy.getNamHoc())
                    .orElse(null);

            if (dinhMuc != null && tongSauKhiThem > dinhMuc.getGioChuanMax()) {
                result.setVuotDinhMuc(true);
                result.setDinhMucMax(dinhMuc.getGioChuanMax());
                result.setGioVuot(tongSauKhiThem - dinhMuc.getGioChuanMax());
                result.setThongBaoVuotDinhMuc(String.format(
                    "⚠️ Vượt định mức: Tổng giờ sẽ là %.1f / %.0f (max). " +
                    "Vượt %.1f giờ. Bạn có muốn tiếp tục?",
                    tongSauKhiThem, dinhMuc.getGioChuanMax(), result.getGioVuot()));
            }
        }

        return result;
    }

    // ============================================================
    // TẠO PHÂN CÔNG MỚI
    // Isolation.SERIALIZABLE để tránh race-condition
    // ============================================================

    /**
     * Tạo phân công mới.
     * @param dto - dữ liệu phân công
     * @param nguoiThucHienId - ID Trưởng khoa thực hiện
     */
    @Transactional(isolation = Isolation.SERIALIZABLE)
    @PreAuthorize("hasAnyRole('ADMIN', 'TRUONG_KHOA')")
    public PhanCong taoPhanCong(PhanCongDto dto, Long nguoiThucHienId) {
        // Kiểm tra lại trong transaction (tránh race-condition)
        KiemTraResult kiemTra = kiemTraPhanCong(dto.getGiangVienId(), dto.getLopHocPhanId(), dto.getHocKyId());

        // Ràng buộc CỨNG: trùng lịch → không cho lưu
        if (kiemTra.isTrungLich()) {
            throw new RuntimeException("TRUNG_LICH: " + kiemTra.getThongBaoTrungLich());
        }

        // Ràng buộc MỀM: vượt định mức → chỉ cho lưu nếu đã xác nhận
        if (kiemTra.isVuotDinhMuc() && !dto.isXacNhanVuotDinhMuc()) {
            throw new RuntimeException("VUOT_DINH_MUC: " + kiemTra.getThongBaoVuotDinhMuc());
        }

        GiangVien giangVien = giangVienRepository.findByNguoiDung_Id(dto.getGiangVienId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên"));
        LopHocPhan lop = lopHocPhanRepository.findById(dto.getLopHocPhanId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lớp học phần"));
        HocKy hocKy = hocKyRepository.findById(dto.getHocKyId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy học kỳ"));
        NguoiDung nguoiThucHien = nguoiDungRepository.findById(nguoiThucHienId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người thực hiện"));

        // Tính và lưu snapshot giờ chuẩn + hệ số tại thời điểm phân công (TT20)
        double[] snap = khoiLuongService.tinhGioChuanVaHeSo(lop, hocKy.getNamHoc());
        double gioChuanSnapshot = snap[0];  // soTiet × K_loai × K_siSo
        double heSoSnapshot     = snap[1];  // K_tong (để lưu lại tham chiếu)

        PhanCong phanCong = PhanCong.builder()
                .giangVien(giangVien)
                .lopHocPhan(lop)
                .hocKy(hocKy)
                .ngayPhanCong(LocalDateTime.now())
                .gioChuanSnapshot(gioChuanSnapshot)
                .heSoSnapshot(heSoSnapshot)
                .trangThai("NHAP")
                .ghiChu(dto.getGhiChu())
                .build();

        phanCong = phanCongRepository.save(phanCong);

        // Ghi audit log
        String tenGV = giangVien.getNguoiDung() != null ? giangVien.getNguoiDung().getHoTen() : giangVien.getMaNhanVien();
        ghiLichSu(phanCong, "TAO_MOI", nguoiThucHien,
            String.format("Phân công %s dạy %s. Giờ chuẩn: %.1f (hệ số %.2f)%s",
                tenGV, lop.getMaLop(), gioChuanSnapshot, heSoSnapshot,
                kiemTra.isVuotDinhMuc() ? " [VƯỢT ĐỊNH MỨC - đã xác nhận]" : ""));

        log.info("Tạo phân công thành công: {} → {} ({}h chuẩn)", tenGV, lop.getMaLop(), gioChuanSnapshot);

        return phanCong;
    }

    // ============================================================
    // DUYỆT PHÂN CÔNG
    // ============================================================

    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'TRUONG_KHOA')")
    public PhanCong duyetPhanCong(Long phanCongId, Long nguoiDuyetId) {
        PhanCong pc = phanCongRepository.findById(phanCongId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phân công"));

        if (!"NHAP".equals(pc.getTrangThai())) {
            throw new RuntimeException("Chỉ có thể duyệt phân công ở trạng thái Nháp!");
        }

        NguoiDung nguoiDuyet = nguoiDungRepository.findById(nguoiDuyetId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người duyệt"));

        pc.setTrangThai("DA_DUYET");
        pc.setNguoiDuyet(nguoiDuyet);
        pc.setNgayDuyet(LocalDateTime.now());
        pc = phanCongRepository.save(pc);

        ghiLichSu(pc, "DUYET", nguoiDuyet, "Đã duyệt phân công");
        log.info("Duyệt phân công #{} bởi {}", phanCongId, nguoiDuyet.getHoTen());

        return pc;
    }

    // ============================================================
    // HỦY PHÂN CÔNG
    // ============================================================

    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'TRUONG_KHOA')")
    public PhanCong huyPhanCong(Long phanCongId, Long nguoiThucHienId, String lyDo) {
        PhanCong pc = phanCongRepository.findById(phanCongId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phân công"));

        if ("DA_HUY".equals(pc.getTrangThai())) {
            throw new RuntimeException("Phân công này đã bị hủy trước đó!");
        }

        NguoiDung nguoiThucHien = nguoiDungRepository.findById(nguoiThucHienId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người thực hiện"));

        String trangThaiCu = pc.getTrangThai();
        pc.setTrangThai("DA_HUY");
        pc = phanCongRepository.save(pc);

        ghiLichSu(pc, "HUY", nguoiThucHien,
            String.format("Hủy phân công (từ trạng thái %s). Lý do: %s",
                trangThaiCu, lyDo != null ? lyDo : "Không có"));
        log.info("Hủy phân công #{} bởi {}. Lý do: {}", phanCongId, nguoiThucHien.getHoTen(), lyDo);

        return pc;
    }

    // ============================================================
    // LẤY DANH SÁCH PHÂN CÔNG
    // ============================================================

    @Transactional(readOnly = true)
    public List<PhanCong> layDanhSachPhancong(Long hocKyId, Long khoaId) {
        return phanCongRepository.findByHocKyAndKhoa(hocKyId, khoaId);
    }

    @Transactional(readOnly = true)
    public List<PhanCong> layPhanCongGiangVien(Long giangVienId, Long hocKyId) {
        return phanCongRepository.findPhanCongCuaGiangVien(giangVienId, hocKyId);
    }

    // ============================================================
    // ĐỒNG BỘ SNAPSHOT KHI DỮ LIỆU THAY ĐỔI (TT20)
    // ============================================================

    /**
     * Tính lại gioChuanSnapshot + heSoSnapshot cho tất cả phân công active
     * của một lớp học phần. Gọi sau khi sĩ số lớp hoặc lịch học thay đổi.
     *
     * @param lopHocPhanId ID lớp học phần vừa được cập nhật
     */
    @Transactional
    public void capNhatSnapshotTheoLop(Long lopHocPhanId) {
        List<PhanCong> danhSach = phanCongRepository.findActiveByLopHocPhan_Id(lopHocPhanId);
        if (danhSach.isEmpty()) return;

        // Lấy lớp (đã được JOIN FETCH monHoc trong query)
        LopHocPhan lop = danhSach.get(0).getLopHocPhan();

        // BUG-06: Không dùng getHocKy().getNamHoc() vì HocKy là LAZY và có thể gây
        // LazyInitializationException. Thay bằng truy vấn trực tiếp HocKyRepository.
        Long hocKyId = danhSach.get(0).getHocKy() != null
                ? danhSach.get(0).getHocKy().getId() : null;
        if (hocKyId == null) {
            log.warn("Không xác định được học kỳ cho lopHocPhanId={}, bỏ qua cập nhật snapshot", lopHocPhanId);
            return;
        }
        String namHoc = hocKyRepository.findById(hocKyId)
                .map(HocKy::getNamHoc)
                .orElse(null);
        if (namHoc == null) {
            log.warn("Không tìm thấy học kỳ id={} để cập nhật snapshot", hocKyId);
            return;
        }

        double[] snap = khoiLuongService.tinhGioChuanVaHeSo(lop, namHoc);
        double gioChuanMoi = snap[0];
        double heSoMoi     = snap[1];

        for (PhanCong pc : danhSach) {
            double gioChuanCu = pc.getGioChuanSnapshot() != null ? pc.getGioChuanSnapshot() : 0.0;
            pc.setGioChuanSnapshot(gioChuanMoi);
            pc.setHeSoSnapshot(heSoMoi);
            phanCongRepository.save(pc);
            log.info("Cập nhật snapshot lớp {}: giờ chuẩn {} → {} (hệ số {})",
                    lop.getMaLop(), gioChuanCu, gioChuanMoi, heSoMoi);
        }
    }

    /**
     * Tính lại snapshot cho toàn bộ phân công active thuộc tất cả lớp của môn học.
     * Gọi sau khi Admin cập nhật số tiết hoặc loại môn.
     *
     * @param monHocId ID môn học vừa được cập nhật
     */
    @Transactional
    public void capNhatSnapshotTheoMon(Long monHocId) {
        List<PhanCong> danhSach = phanCongRepository.findActiveByMonHoc_Id(monHocId);
        if (danhSach.isEmpty()) return;

        // Gom nhóm theo lớp để tránh tính lại nhiều lần cùng lớp
        danhSach.stream()
                .map(pc -> pc.getLopHocPhan().getId())
                .distinct()
                .forEach(this::capNhatSnapshotTheoLop);

        log.info("Đã đồng bộ snapshot cho {} phân công thuộc monHocId={}",
                danhSach.size(), monHocId);
    }

    // ============================================================
    // HELPER
    // ============================================================

    private void ghiLichSu(PhanCong phanCong, String hanhDong,
                            NguoiDung nguoiThucHien, String ghiChu) {
        LichSuPhanCong ls = LichSuPhanCong.builder()
                .phanCong(phanCong)
                .hanhDong(hanhDong)
                .nguoiThucHien(nguoiThucHien)
                .thoiGian(LocalDateTime.now())
                .ghiChu(ghiChu)
                .build();
        lichSuRepository.save(ls);
    }
}
