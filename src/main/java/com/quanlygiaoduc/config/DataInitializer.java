package com.quanlygiaoduc.config;

import com.quanlygiaoduc.entity.*;
import com.quanlygiaoduc.repository.*;
import com.quanlygiaoduc.service.KhoiLuongService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final KhoaRepository khoaRepository;
    private final MonHocRepository monHocRepository;
    private final HocKyRepository hocKyRepository;
    private final HeSoQuyDoiRepository heSoQuyDoiRepository;
    private final DinhMucRepository dinhMucRepository;
    private final NguoiDungRepository nguoiDungRepository;
    private final GiangVienRepository giangVienRepository;
    private final LopHocPhanRepository lopHocPhanRepository;
    private final PhanCongRepository phanCongRepository;
    private final PasswordEncoder passwordEncoder;
    private final KhoiLuongService khoiLuongService;

    @Override
    @Transactional
    public void run(String... args) {
        try {
            log.info("=== Đang kiểm tra và đồng bộ dữ liệu mẫu hệ thống EduManage (5 NĂM: 2024–2029) ===");
            ensureKhoa();
            ensureHocKy();
            ensureHeSoVaDinhMuc();
            ensureUsersAndGiangVien();
            ensureMonHoc();
            ensureLopHocPhan();
            ensureLopHocPhanTuongLai();   // Lớp học phần mẫu cho 3 năm tới
            ensurePhanCong();
            log.info("=== Khởi tạo và đồng bộ dữ liệu mẫu thành công! ===");
        } catch (Exception e) {
            log.error("Lỗi khi khởi tạo dữ liệu mẫu: {}", e.getMessage(), e);
        }
    }

    private void ensureKhoa() {
        taoKhoaNeuChuaCo("CNTT", "Công nghệ thông tin", "Khoa Công nghệ thông tin - Đào tạo kỹ sư CNTT chất lượng cao");
        taoKhoaNeuChuaCo("DTVT", "Điện tử viễn thông", "Khoa Điện tử - Viễn thông & Hệ thống nhúng");
        taoKhoaNeuChuaCo("KTPM", "Kỹ thuật phần mềm", "Khoa Kỹ thuật phần mềm & Kiểm thử");
        taoKhoaNeuChuaCo("HTTT", "Hệ thống thông tin", "Khoa Hệ thống thông tin quản lý & Thương mại điện tử");
        taoKhoaNeuChuaCo("KHMT", "Khoa học máy tính", "Khoa Khoa học máy tính & Trí tuệ nhân tạo");
        taoKhoaNeuChuaCo("KTTC", "Kinh tế & Quản lý", "Khoa Kinh tế và Quản lý số");
    }

    private Khoa taoKhoaNeuChuaCo(String ma, String ten, String moTa) {
        return khoaRepository.findAll().stream()
                .filter(k -> k.getMaKhoa().equalsIgnoreCase(ma))
                .findFirst()
                .orElseGet(() -> khoaRepository.save(Khoa.builder().maKhoa(ma).tenKhoa(ten).moTa(moTa).build()));
    }

    private void ensureHocKy() {
        // ========== NĂM 1: 2024-2025 ==========
        capNhatHoacTaoHocKy("Học kỳ 1",  "2024-2025", LocalDate.of(2024, 9, 2),  LocalDate.of(2024, 12, 27), "DA_DONG");
        capNhatHoacTaoHocKy("Học kỳ 2",  "2024-2025", LocalDate.of(2025, 2, 3),  LocalDate.of(2025, 6, 6),   "DA_DONG");
        capNhatHoacTaoHocKy("Học kỳ Hè", "2024-2025", LocalDate.of(2025, 6, 16), LocalDate.of(2025, 8, 15), "DA_DONG");
        // ========== NĂM 2: 2025-2026 ==========
        capNhatHoacTaoHocKy("Học kỳ 1",  "2025-2026", LocalDate.of(2025, 9, 1),  LocalDate.of(2025, 12, 26), "DA_DONG");
        capNhatHoacTaoHocKy("Học kỳ 2",  "2025-2026", LocalDate.of(2026, 2, 2),  LocalDate.of(2026, 6, 12),  "DANG_MO");
        capNhatHoacTaoHocKy("Học kỳ Hè", "2025-2026", LocalDate.of(2026, 6, 22), LocalDate.of(2026, 8, 21), "CHUAN_BI");
        // ========== NĂM 3: 2026-2027 ==========
        capNhatHoacTaoHocKy("Học kỳ 1",  "2026-2027", LocalDate.of(2026, 9, 7),  LocalDate.of(2026, 12, 25), "CHUAN_BI");
        capNhatHoacTaoHocKy("Học kỳ 2",  "2026-2027", LocalDate.of(2027, 2, 1),  LocalDate.of(2027, 6, 11),  "CHUAN_BI");
        capNhatHoacTaoHocKy("Học kỳ Hè", "2026-2027", LocalDate.of(2027, 6, 21), LocalDate.of(2027, 8, 20), "CHUAN_BI");
        // ========== NĂM 4: 2027-2028 ==========
        capNhatHoacTaoHocKy("Học kỳ 1",  "2027-2028", LocalDate.of(2027, 9, 6),  LocalDate.of(2027, 12, 24), "CHUAN_BI");
        capNhatHoacTaoHocKy("Học kỳ 2",  "2027-2028", LocalDate.of(2028, 2, 7),  LocalDate.of(2028, 6, 9),   "CHUAN_BI");
        capNhatHoacTaoHocKy("Học kỳ Hè", "2027-2028", LocalDate.of(2028, 6, 19), LocalDate.of(2028, 8, 18), "CHUAN_BI");
        // ========== NĂM 5: 2028-2029 ==========
        capNhatHoacTaoHocKy("Học kỳ 1",  "2028-2029", LocalDate.of(2028, 9, 3),  LocalDate.of(2028, 12, 28), "CHUAN_BI");
        capNhatHoacTaoHocKy("Học kỳ 2",  "2028-2029", LocalDate.of(2029, 2, 5),  LocalDate.of(2029, 6, 13),  "CHUAN_BI");
        capNhatHoacTaoHocKy("Học kỳ Hè", "2028-2029", LocalDate.of(2029, 6, 23), LocalDate.of(2029, 8, 22), "CHUAN_BI");
    }

    private HocKy capNhatHoacTaoHocKy(String ten, String namHoc, LocalDate bd, LocalDate kt, String trangThai) {
        HocKy hk = hocKyRepository.findAll().stream()
                .filter(h -> h.getTenHocKy().equalsIgnoreCase(ten) && h.getNamHoc().equals(namHoc))
                .findFirst().orElse(null);
        if (hk == null) {
            return hocKyRepository.save(HocKy.builder()
                    .tenHocKy(ten).namHoc(namHoc).ngayBatDau(bd).ngayKetThuc(kt).trangThai(trangThai).build());
        } else {
            hk.setTrangThai(trangThai);
            hk.setNgayBatDau(bd);
            hk.setNgayKetThuc(kt);
            return hocKyRepository.save(hk);
        }
    }

    private void ensureHeSoVaDinhMuc() {
        // 5 năm học: 2024-2025 → 2028-2029
        String[] namHocs = {"2024-2025", "2025-2026", "2026-2027", "2027-2028", "2028-2029"};
        for (String namHoc : namHocs) {
            if (heSoQuyDoiRepository.findByNamHoc(namHoc).isEmpty()) {
                heSoQuyDoiRepository.saveAll(List.of(
                    HeSoQuyDoi.builder().siSoTu(0).siSoDen(35).heSo(1.0).namHoc(namHoc).build(),
                    HeSoQuyDoi.builder().siSoTu(36).siSoDen(60).heSo(1.2).namHoc(namHoc).build(),
                    HeSoQuyDoi.builder().siSoTu(61).siSoDen(90).heSo(1.4).namHoc(namHoc).build(),
                    HeSoQuyDoi.builder().siSoTu(91).siSoDen(null).heSo(1.6).namHoc(namHoc).build()
                ));
                log.info("Tạo hệ số quy đổi cho năm học: {}", namHoc);
            }
            // Định mức theo chức danh (mỗi năm): không nhân đôi vì hiện là tính theo học kỳ, các giá trị này là / học kỳ
            taoHoacCapNhatDinhMuc("GIANG_VIEN",       namHoc, 110.0, 250.0, 50.0);
            taoHoacCapNhatDinhMuc("GIANG_VIEN_CHINH", namHoc, 110.0, 200.0, 80.0);
            taoHoacCapNhatDinhMuc("PGS",              namHoc,  80.0, 200.0, 100.0);
            taoHoacCapNhatDinhMuc("GS",               namHoc,  50.0, 160.0, 150.0);
        }
    }

    private void taoHoacCapNhatDinhMuc(String chucDanh, String namHoc, double min, double max, double nckhMin) {
        DinhMuc dm = dinhMucRepository.findByChucDanhAndNamHoc(chucDanh, namHoc).orElse(null);
        if (dm == null) {
            dinhMucRepository.save(DinhMuc.builder().chucDanh(chucDanh).namHoc(namHoc).gioChuanMin(min).gioChuanMax(max).gioNckhMin(nckhMin).build());
        } else {
            dm.setGioChuanMin(min);
            dm.setGioChuanMax(max);
            dm.setGioNckhMin(nckhMin);
            dinhMucRepository.save(dm);
        }
    }

    private void ensureUsersAndGiangVien() {
        String passHash = passwordEncoder.encode("123456");
        Khoa cntt = findKhoa("CNTT"); Khoa dtvt = findKhoa("DTVT");
        Khoa ktpm = findKhoa("KTPM"); Khoa httt = findKhoa("HTTT");
        Khoa khmt = findKhoa("KHMT"); Khoa kttc = findKhoa("KTTC");

        if (nguoiDungRepository.findByUsername("admin").isEmpty()) {
            nguoiDungRepository.save(NguoiDung.builder()
                    .username("admin").password(passHash).hoTen("Quản trị viên Hệ thống")
                    .email("admin@edu.vn").vaiTro("ADMIN").enabled(true).build());
        }

        taoTruongKhoaUser("tk.cntt", passHash, "Bùi Văn Trường",         "truong.cntt@edu.vn", cntt, "TK001", "PGS",              "0901234567");
        taoTruongKhoaUser("tk.dtvt", passHash, "PGS.TS. Trần Thị Hoa",   "hoa.dtvt@edu.vn",    dtvt, "TK002", "PGS",              "0907654321");
        taoTruongKhoaUser("tk.ktpm", passHash, "TS. Ngô Quang Hải",      "hai.ktpm@edu.vn",    ktpm, "TK003", "GIANG_VIEN_CHINH", "0903456789");
        taoTruongKhoaUser("tk.httt", passHash, "PGS.TS. Bùi Minh Tâm",  "tam.httt@edu.vn",    httt, "TK004", "PGS",              "0904567890");
        taoTruongKhoaUser("tk.khmt", passHash, "GS.TS. Dương Quốc Tuấn","tuan.khmt@edu.vn",   khmt, "TK005", "GS",               "0905678901");
        taoTruongKhoaUser("tk.kttc", passHash, "TS. Đoàn Thanh Tùng",   "tung.kttc@edu.vn",   kttc, "TK006", "GIANG_VIEN_CHINH", "0906789012");

        taoGiangVienUser("gv.an",    passHash, "ThS. Lê Văn An",             "le.an@edu.vn",       cntt, "GV001", "GIANG_VIEN",       "0901111111");
        taoGiangVienUser("gv.binh",  passHash, "TS. Phạm Thị Bình",          "pham.binh@edu.vn",   cntt, "GV002", "GIANG_VIEN_CHINH", "0902222222");
        taoGiangVienUser("gv.cuong", passHash, "PGS.TS. Hoàng Văn Cường",    "hoang.cuong@edu.vn", cntt, "GV003", "PGS",              "0903333333");
        taoGiangVienUser("gv.em",    passHash, "ThS. Trần Văn Em",           "tran.em@edu.vn",     cntt, "GV005", "GIANG_VIEN",       "0905555555");
        taoGiangVienUser("gv.huong", passHash, "TS. Vũ Thu Hương",           "vu.huong@edu.vn",    cntt, "GV006", "GIANG_VIEN_CHINH", "0906666666");
        taoGiangVienUser("gv.khoa",  passHash, "ThS. Đặng Đăng Khoa",        "dang.khoa@edu.vn",   cntt, "GV007", "GIANG_VIEN",       "0907777777");
        taoGiangVienUser("gv.dung",  passHash, "ThS. Nguyễn Thị Dung",       "nguyen.dung@edu.vn", dtvt, "GV004", "GIANG_VIEN",       "0904444444");
        taoGiangVienUser("gv.hieu",  passHash, "ThS. Lưu Trọng Hiếu",        "hieu.dtvt@edu.vn",   dtvt, "GV008", "GIANG_VIEN",       "0908888881");
        taoGiangVienUser("gv.quang", passHash, "TS. Trịnh Xuân Quang",        "quang.dtvt@edu.vn",  dtvt, "GV009", "GIANG_VIEN_CHINH", "0908888882");
        taoGiangVienUser("gv.linh",  passHash, "ThS. Bùi Thùy Linh",         "linh.dtvt@edu.vn",   dtvt, "GV010", "GIANG_VIEN",       "0908888883");
        taoGiangVienUser("gv.minh",  passHash, "ThS. Nguyễn Văn Minh",       "minh.ktpm@edu.vn",   ktpm, "GV011", "GIANG_VIEN",       "0908888884");
        taoGiangVienUser("gv.thanh", passHash, "TS. Lê Thị Thanh",           "thanh.ktpm@edu.vn",  ktpm, "GV012", "GIANG_VIEN_CHINH", "0908888885");
        taoGiangVienUser("gv.tuan",  passHash, "ThS. Đỗ Anh Tuấn",           "tuan.ktpm@edu.vn",   ktpm, "GV013", "GIANG_VIEN",       "0908888886");
        taoGiangVienUser("gv.giang", passHash, "ThS. Vũ Hương Giang",         "giang.ktpm@edu.vn",  ktpm, "GV014", "GIANG_VIEN",       "0908888887");
        taoGiangVienUser("gv.phuong",passHash, "TS. Trần Thu Phương",         "phuong.httt@edu.vn", httt, "GV015", "GIANG_VIEN_CHINH", "0908888888");
        taoGiangVienUser("gv.long",  passHash, "ThS. Vũ Hoàng Long",          "long.httt@edu.vn",   httt, "GV016", "GIANG_VIEN",       "0908888889");
        taoGiangVienUser("gv.hien",  passHash, "ThS. Nguyễn Diệu Hiền",       "hien.httt@edu.vn",   httt, "GV017", "GIANG_VIEN",       "0908888890");
        taoGiangVienUser("gv.duc",   passHash, "ThS. Trương Minh Đức",         "duc.httt@edu.vn",    httt, "GV018", "GIANG_VIEN",       "0908888891");
        taoGiangVienUser("gv.viet",  passHash, "TS. Hoàng Quốc Việt",         "viet.khmt@edu.vn",   khmt, "GV019", "GIANG_VIEN_CHINH", "0908888892");
        taoGiangVienUser("gv.nga",   passHash, "TS. Phạm Thiên Nga",           "nga.khmt@edu.vn",    khmt, "GV020", "GIANG_VIEN",       "0908888893");
        taoGiangVienUser("gv.son",   passHash, "ThS. Đinh Hồng Sơn",           "son.khmt@edu.vn",    khmt, "GV021", "GIANG_VIEN",       "0908888894");
        taoGiangVienUser("gv.mai",   passHash, "ThS. Tạ Tuyết Mai",            "mai.khmt@edu.vn",    khmt, "GV022", "GIANG_VIEN",       "0908888895");
        taoGiangVienUser("gv.lan",   passHash, "ThS. Mai Thị Lan",             "lan.kttc@edu.vn",    kttc, "GV023", "GIANG_VIEN",       "0908888896");
        taoGiangVienUser("gv.trang", passHash, "TS. Nguyễn Quỳnh Trang",       "trang.kttc@edu.vn",  kttc, "GV024", "GIANG_VIEN_CHINH", "0908888897");
        taoGiangVienUser("gv.dat",   passHash, "ThS. Phan Quốc Đạt",           "dat.kttc@edu.vn",    kttc, "GV025", "GIANG_VIEN",       "0908888898");
        taoGiangVienUser("gv.thao",  passHash, "ThS. Nguyễn Phương Thảo",      "thao.kttc@edu.vn",   kttc, "GV026", "GIANG_VIEN",       "0908888899");

        if (nguoiDungRepository.findByUsername("user").isEmpty()) {
            NguoiDung demoUser = nguoiDungRepository.save(NguoiDung.builder()
                    .username("user").password(passHash).hoTen("Người dùng Demo")
                    .email("user@edu.vn").vaiTro("GIANG_VIEN").khoa(cntt).enabled(true).build());
            taoGiangVienNeuChuaCo(demoUser, "GV999", "GIANG_VIEN", "0909999999");
        }
    }

    private Khoa findKhoa(String ma) {
        return khoaRepository.findAll().stream().filter(k -> ma.equals(k.getMaKhoa())).findFirst().orElse(null);
    }

    private void taoTruongKhoaUser(String username, String passHash, String hoTen, String email,
                                   Khoa khoa, String maNv, String chucDanh, String sdt) {
        if (khoa == null) return;
        NguoiDung u = nguoiDungRepository.findByUsername(username).orElse(null);
        if (u == null) {
            u = nguoiDungRepository.save(NguoiDung.builder()
                    .username(username).password(passHash).hoTen(hoTen)
                    .email(email).vaiTro("TRUONG_KHOA").khoa(khoa).enabled(true).build());
        } else {
            u.setHoTen(hoTen); u.setEmail(email); u.setKhoa(khoa);
            u = nguoiDungRepository.save(u);
        }
        taoGiangVienNeuChuaCo(u, maNv, chucDanh, sdt);
    }

    private void taoGiangVienUser(String username, String passHash, String hoTen, String email,
                                  Khoa khoa, String maNv, String chucDanh, String sdt) {
        if (khoa == null) return;
        NguoiDung u = nguoiDungRepository.findByUsername(username).orElseGet(() ->
            nguoiDungRepository.save(NguoiDung.builder()
                    .username(username).password(passHash).hoTen(hoTen)
                    .email(email).vaiTro("GIANG_VIEN").khoa(khoa).enabled(true).build())
        );
        taoGiangVienNeuChuaCo(u, maNv, chucDanh, sdt);
    }

    private GiangVien taoGiangVienNeuChuaCo(NguoiDung nd, String maNv, String chucDanh, String sdt) {
        GiangVien gv = giangVienRepository.findByNguoiDung_Id(nd.getId()).orElse(null);
        if (gv == null) {
            double nckhThucTe = 200.0; // Đảm bảo luôn đạt NCKH để chỉ xét dựa trên giờ chuẩn
            return giangVienRepository.save(GiangVien.builder()
                    .nguoiDung(nd).maNhanVien(maNv).chucDanh(chucDanh).soDienThoai(sdt)
                    .gioNckhThucTe(nckhThucTe).build());
        } else {
            if (gv.getGioNckhThucTe() == null || gv.getGioNckhThucTe() == 0.0) {
                gv.setGioNckhThucTe(200.0);
                giangVienRepository.save(gv);
            }
            return gv;
        }
    }

    private void ensureMonHoc() {
        Khoa cntt = findKhoa("CNTT");
        Khoa dtvt = findKhoa("DTVT");
        Khoa ktpm = findKhoa("KTPM");
        Khoa httt = findKhoa("HTTT");
        Khoa khmt = findKhoa("KHMT");
        Khoa kttc = findKhoa("KTTC");

        // Khoa CNTT
        taoMonHocNeuChuaCo("LTJ", "Lập trình Java", 45, 3, cntt);
        taoMonHocNeuChuaCo("CSDL", "Cơ sở dữ liệu", 45, 3, cntt);
        taoMonHocNeuChuaCo("CTDL", "Cấu trúc dữ liệu & Giải thuật", 45, 3, cntt);
        taoMonHocNeuChuaCo("PTTKHT", "Phân tích và thiết kế hệ thống", 30, 2, cntt);
        taoMonHocNeuChuaCo("ATTT", "An toàn và bảo mật thông tin", 45, 3, cntt);
        taoMonHocNeuChuaCo("TTNT", "Trí tuệ nhân tạo cơ bản", 45, 3, cntt);
        taoMonHocNeuChuaCo("LTW", "Lập trình ứng dụng Web", 45, 3, cntt);
        taoMonHocNeuChuaCo("DTTDM", "Điện toán đám mây", 30, 2, cntt);

        // Khoa DTVT
        taoMonHocNeuChuaCo("MMT", "Mạng máy tính & Truyền thông", 45, 3, dtvt);
        taoMonHocNeuChuaCo("IOT", "Internet kết nối vạn vật (IoT)", 45, 3, dtvt);
        taoMonHocNeuChuaCo("XLTHS", "Xử lý tín hiệu số", 45, 3, dtvt);
        taoMonHocNeuChuaCo("HTN", "Hệ thống nhúng", 45, 3, dtvt);

        // Khoa KTPM
        taoMonHocNeuChuaCo("KTHD", "Kiểm thử và đảm bảo chất lượng PM", 45, 3, ktpm);
        taoMonHocNeuChuaCo("KTPM01", "Kiến trúc và thiết kế phần mềm", 45, 3, ktpm);
        taoMonHocNeuChuaCo("QAPM", "Quản lý dự án phần mềm", 45, 3, ktpm);
        taoMonHocNeuChuaCo("TKGD", "Thiết kế giao diện người dùng (UI/UX)", 30, 2, ktpm);

        // Khoa HTTT
        taoMonHocNeuChuaCo("ERP", "Hệ thống thông tin doanh nghiệp ERP", 45, 3, httt);
        taoMonHocNeuChuaCo("TMDT", "Thương mại điện tử & Thanh toán số", 45, 3, httt);
        taoMonHocNeuChuaCo("QTDL", "Quản trị cơ sở dữ liệu lớn", 45, 3, httt);
        taoMonHocNeuChuaCo("BI", "Hệ thống hỗ trợ ra quyết định & BI", 45, 3, httt);

        // Khoa KHMT
        taoMonHocNeuChuaCo("HOCMAY", "Học máy ứng dụng (Machine Learning)", 45, 3, khmt);
        taoMonHocNeuChuaCo("XLA", "Xử lý ảnh & Thị giác máy tính", 45, 3, khmt);
        taoMonHocNeuChuaCo("NLP", "Xử lý ngôn ngữ tự nhiên", 45, 3, khmt);
        taoMonHocNeuChuaCo("DL", "Học sâu & Mạng nơ-ron (Deep Learning)", 45, 3, khmt);

        // Khoa KTTC
        taoMonHocNeuChuaCo("KTDC", "Kinh tế học đại cương", 45, 3, kttc);
        taoMonHocNeuChuaCo("QTKD", "Quản trị kinh doanh số", 45, 3, kttc);
        taoMonHocNeuChuaCo("KETOAN", "Nguyên lý kế toán & Tài chính", 45, 3, kttc);
        taoMonHocNeuChuaCo("MKT", "Marketing số & Truyền thông", 45, 3, kttc);
    }

    private MonHoc taoMonHocNeuChuaCo(String maMon, String tenMon, Integer soTiet, Integer soTinChi, Khoa khoa) {
        if (khoa == null) return null;
        return monHocRepository.findByMaMon(maMon).orElseGet(() ->
            monHocRepository.save(MonHoc.builder()
                    .maMon(maMon).tenMon(tenMon).soTiet(soTiet).soTinChi(soTinChi).khoa(khoa).build())
        );
    }

    private void ensureLopHocPhan() {
        HocKy hk2_25 = hocKyRepository.findAll().stream()
                .filter(h -> "Học kỳ 2".equalsIgnoreCase(h.getTenHocKy()) && "2025-2026".equals(h.getNamHoc()))
                .findFirst().orElse(null);
        HocKy hk1_25 = hocKyRepository.findAll().stream()
                .filter(h -> "Học kỳ 1".equalsIgnoreCase(h.getTenHocKy()) && "2025-2026".equals(h.getNamHoc()))
                .findFirst().orElse(null);
        HocKy hk2_24 = hocKyRepository.findAll().stream()
                .filter(h -> "Học kỳ 2".equalsIgnoreCase(h.getTenHocKy()) && "2024-2025".equals(h.getNamHoc()))
                .findFirst().orElse(null);

        // Môn CNTT
        MonHoc ltj = monHocRepository.findByMaMon("LTJ").orElse(null);
        MonHoc csdl = monHocRepository.findByMaMon("CSDL").orElse(null);
        MonHoc ctdl = monHocRepository.findByMaMon("CTDL").orElse(null);
        MonHoc pttkht = monHocRepository.findByMaMon("PTTKHT").orElse(null);
        MonHoc attt = monHocRepository.findByMaMon("ATTT").orElse(null);
        MonHoc ttnt = monHocRepository.findByMaMon("TTNT").orElse(null);
        MonHoc ltw = monHocRepository.findByMaMon("LTW").orElse(null);
        MonHoc dttdm = monHocRepository.findByMaMon("DTTDM").orElse(null);

        // Môn DTVT
        MonHoc mmt = monHocRepository.findByMaMon("MMT").orElse(null);
        MonHoc iot = monHocRepository.findByMaMon("IOT").orElse(null);
        MonHoc xlths = monHocRepository.findByMaMon("XLTHS").orElse(null);
        MonHoc htn = monHocRepository.findByMaMon("HTN").orElse(null);

        // Môn KTPM
        MonHoc kthd = monHocRepository.findByMaMon("KTHD").orElse(null);
        MonHoc ktpm01 = monHocRepository.findByMaMon("KTPM01").orElse(null);
        MonHoc qapm = monHocRepository.findByMaMon("QAPM").orElse(null);
        MonHoc tkgd = monHocRepository.findByMaMon("TKGD").orElse(null);

        // Môn HTTT
        MonHoc erp = monHocRepository.findByMaMon("ERP").orElse(null);
        MonHoc tmdt = monHocRepository.findByMaMon("TMDT").orElse(null);
        MonHoc qtdl = monHocRepository.findByMaMon("QTDL").orElse(null);
        MonHoc bi = monHocRepository.findByMaMon("BI").orElse(null);

        // Môn KHMT
        MonHoc hocmay = monHocRepository.findByMaMon("HOCMAY").orElse(null);
        MonHoc xla = monHocRepository.findByMaMon("XLA").orElse(null);
        MonHoc nlp = monHocRepository.findByMaMon("NLP").orElse(null);
        MonHoc dl = monHocRepository.findByMaMon("DL").orElse(null);

        // Môn KTTC
        MonHoc ktdc = monHocRepository.findByMaMon("KTDC").orElse(null);
        MonHoc qtkd = monHocRepository.findByMaMon("QTKD").orElse(null);
        MonHoc ketoan = monHocRepository.findByMaMon("KETOAN").orElse(null);
        MonHoc mkt = monHocRepository.findByMaMon("MKT").orElse(null);

        // ==============================================================
        // 1. HỌC KỲ 2 - 2025-2026 (HỌC KỲ HIỆN TẠI ĐANG MỞ)
        // ==============================================================
        if (hk2_25 != null) {
            // Khoa CNTT (16 lớp)
            taoPhanLopNeuChuaCo("LTJ-252-01", "Lập trình Java - Nhóm 01", ltj, hk2_25, 45, "A201", 2, 1, 3);
            taoPhanLopNeuChuaCo("LTJ-252-02", "Lập trình Java - Nhóm 02", ltj, hk2_25, 35, "A202", 4, 1, 3);
            taoPhanLopNeuChuaCo("LTJ-252-03", "Lập trình Java - Nhóm 03", ltj, hk2_25, 75, "Hội trường 1", 6, 1, 3);
            taoPhanLopNeuChuaCo("LTJ-252-04", "Lập trình Java - Nhóm 04", ltj, hk2_25, 42, "A201", 3, 7, 9);
            taoPhanLopNeuChuaCo("CSDL-252-01", "Cơ sở dữ liệu - Nhóm 01", csdl, hk2_25, 52, "B101", 2, 4, 6);
            taoPhanLopNeuChuaCo("CSDL-252-02", "Cơ sở dữ liệu - Nhóm 02", csdl, hk2_25, 48, "B102", 4, 4, 6);
            taoPhanLopNeuChuaCo("CSDL-252-03", "Cơ sở dữ liệu - Nhóm 03", csdl, hk2_25, 35, "B101", 5, 7, 9);
            taoPhanLopNeuChuaCo("CTDL-252-01", "Cấu trúc DL & GT - Nhóm 01", ctdl, hk2_25, 55, "B201", 5, 1, 3);
            taoPhanLopNeuChuaCo("CTDL-252-02", "Cấu trúc DL & GT - Nhóm 02", ctdl, hk2_25, 62, "B202", 5, 4, 6);
            taoPhanLopNeuChuaCo("PTTKHT-252-01", "Phân tích TKHT - Nhóm 01", pttkht, hk2_25, 45, "A301", 3, 4, 5);
            taoPhanLopNeuChuaCo("PTTKHT-252-02", "Phân tích TKHT - Nhóm 02", pttkht, hk2_25, 30, "A302", 6, 4, 5);
            taoPhanLopNeuChuaCo("ATTT-252-01", "An toàn thông tin - Nhóm 01", attt, hk2_25, 58, "C201", 4, 7, 9);
            taoPhanLopNeuChuaCo("TTNT-252-01", "Trí tuệ nhân tạo - Nhóm 01", ttnt, hk2_25, 40, "C301", 3, 1, 3);
            taoPhanLopNeuChuaCo("LTW-252-01", "Lập trình Web - Nhóm 01", ltw, hk2_25, 50, "Lab 401", 2, 7, 9);
            taoPhanLopNeuChuaCo("LTW-252-02", "Lập trình Web - Nhóm 02", ltw, hk2_25, 44, "Lab 402", 4, 7, 9);
            taoPhanLopNeuChuaCo("DTTDM-252-01", "Điện toán đám mây - Nhóm 01", dttdm, hk2_25, 32, "C102", 6, 1, 2);

            // Khoa DTVT (12 lớp)
            taoPhanLopNeuChuaCo("MMT-252-01", "Mạng máy tính - Nhóm 01", mmt, hk2_25, 45, "D101", 2, 1, 3);
            taoPhanLopNeuChuaCo("MMT-252-02", "Mạng máy tính - Nhóm 02", mmt, hk2_25, 40, "D102", 4, 1, 3);
            taoPhanLopNeuChuaCo("MMT-252-03", "Mạng máy tính - Nhóm 03", mmt, hk2_25, 52, "D101", 2, 7, 9);
            taoPhanLopNeuChuaCo("MMT-252-04", "Mạng máy tính - Nhóm 04", mmt, hk2_25, 32, "D102", 6, 1, 3);
            taoPhanLopNeuChuaCo("IOT-252-01", "Internet of Things - Nhóm 01", iot, hk2_25, 48, "D103", 3, 1, 3);
            taoPhanLopNeuChuaCo("IOT-252-02", "Internet of Things - Nhóm 02", iot, hk2_25, 50, "D103", 5, 1, 3);
            taoPhanLopNeuChuaCo("IOT-252-03", "Internet of Things - Nhóm 03", iot, hk2_25, 35, "D104", 4, 7, 9);
            taoPhanLopNeuChuaCo("XLTHS-252-01", "Xử lý tín hiệu số - Nhóm 01", xlths, hk2_25, 44, "D104", 6, 4, 6);
            taoPhanLopNeuChuaCo("XLTHS-252-02", "Xử lý tín hiệu số - Nhóm 02", xlths, hk2_25, 46, "D101", 3, 4, 6);
            taoPhanLopNeuChuaCo("HTN-252-01", "Hệ thống nhúng - Nhóm 01", htn, hk2_25, 52, "Lab D1", 4, 4, 6);
            taoPhanLopNeuChuaCo("HTN-252-02", "Hệ thống nhúng - Nhóm 02", htn, hk2_25, 65, "Lab D1", 6, 7, 9);
            taoPhanLopNeuChuaCo("HTN-252-03", "Hệ thống nhúng - Nhóm 03", htn, hk2_25, 42, "Lab D2", 5, 4, 6);

            // Khoa KTPM (12 lớp)
            taoPhanLopNeuChuaCo("KTHD-252-01", "Kiểm thử PM - Nhóm 01", kthd, hk2_25, 42, "A401", 2, 1, 3);
            taoPhanLopNeuChuaCo("KTHD-252-02", "Kiểm thử PM - Nhóm 02", kthd, hk2_25, 40, "A402", 4, 1, 3);
            taoPhanLopNeuChuaCo("KTHD-252-03", "Kiểm thử PM - Nhóm 03", kthd, hk2_25, 55, "A401", 2, 7, 9);
            taoPhanLopNeuChuaCo("KTHD-252-04", "Kiểm thử PM - Nhóm 04", kthd, hk2_25, 30, "A402", 6, 1, 3);
            taoPhanLopNeuChuaCo("KTPM-252-01", "Kiến trúc PM - Nhóm 01", ktpm01, hk2_25, 46, "A403", 3, 1, 3);
            taoPhanLopNeuChuaCo("KTPM-252-02", "Kiến trúc PM - Nhóm 02", ktpm01, hk2_25, 50, "A403", 5, 1, 3);
            taoPhanLopNeuChuaCo("KTPM-252-03", "Kiến trúc PM - Nhóm 03", ktpm01, hk2_25, 35, "A401", 4, 7, 9);
            taoPhanLopNeuChuaCo("QAPM-252-01", "Quản lý DA phần mềm - Nhóm 01", qapm, hk2_25, 54, "Lab PM1", 4, 4, 6);
            taoPhanLopNeuChuaCo("QAPM-252-02", "Quản lý DA phần mềm - Nhóm 02", qapm, hk2_25, 68, "Lab PM1", 6, 7, 9);
            taoPhanLopNeuChuaCo("QAPM-252-03", "Quản lý DA phần mềm - Nhóm 03", qapm, hk2_25, 42, "Lab PM2", 3, 4, 6);
            taoPhanLopNeuChuaCo("TKGD-252-01", "Thiết kế UI/UX - Nhóm 01", tkgd, hk2_25, 45, "Lab PM2", 5, 7, 8);
            taoPhanLopNeuChuaCo("TKGD-252-02", "Thiết kế UI/UX - Nhóm 02", tkgd, hk2_25, 40, "Lab PM2", 6, 4, 5);

            // Khoa HTTT (12 lớp)
            taoPhanLopNeuChuaCo("ERP-252-01", "HTTT ERP - Nhóm 01", erp, hk2_25, 45, "B301", 2, 1, 3);
            taoPhanLopNeuChuaCo("ERP-252-02", "HTTT ERP - Nhóm 02", erp, hk2_25, 42, "B302", 4, 1, 3);
            taoPhanLopNeuChuaCo("ERP-252-03", "HTTT ERP - Nhóm 03", erp, hk2_25, 52, "B301", 2, 7, 9);
            taoPhanLopNeuChuaCo("ERP-252-04", "HTTT ERP - Nhóm 04", erp, hk2_25, 32, "B302", 6, 1, 3);
            taoPhanLopNeuChuaCo("TMDT-252-01", "Thương mại điện tử - Nhóm 01", tmdt, hk2_25, 48, "B303", 3, 1, 3);
            taoPhanLopNeuChuaCo("TMDT-252-02", "Thương mại điện tử - Nhóm 02", tmdt, hk2_25, 54, "B303", 5, 1, 3);
            taoPhanLopNeuChuaCo("TMDT-252-03", "Thương mại điện tử - Nhóm 03", tmdt, hk2_25, 35, "B301", 4, 7, 9);
            taoPhanLopNeuChuaCo("QTDL-252-01", "Quản trị DL lớn - Nhóm 01", qtdl, hk2_25, 55, "Lab HTTT1", 4, 4, 6);
            taoPhanLopNeuChuaCo("QTDL-252-02", "Quản trị DL lớn - Nhóm 02", qtdl, hk2_25, 66, "Lab HTTT1", 6, 7, 9);
            taoPhanLopNeuChuaCo("QTDL-252-03", "Quản trị DL lớn - Nhóm 03", qtdl, hk2_25, 45, "Lab HTTT2", 3, 4, 6);
            taoPhanLopNeuChuaCo("BI-252-01", "Hệ thống BI - Nhóm 01", bi, hk2_25, 44, "Lab HTTT2", 5, 7, 9);
            taoPhanLopNeuChuaCo("BI-252-02", "Hệ thống BI - Nhóm 02", bi, hk2_25, 46, "Lab HTTT2", 6, 4, 6);

            // Khoa KHMT (12 lớp)
            taoPhanLopNeuChuaCo("ML-252-01", "Học máy ứng dụng - Nhóm 01", hocmay, hk2_25, 50, "C401", 2, 1, 3);
            taoPhanLopNeuChuaCo("ML-252-02", "Học máy ứng dụng - Nhóm 02", hocmay, hk2_25, 45, "C402", 4, 1, 3);
            taoPhanLopNeuChuaCo("ML-252-03", "Học máy ứng dụng - Nhóm 03", hocmay, hk2_25, 56, "C401", 2, 7, 9);
            taoPhanLopNeuChuaCo("ML-252-04", "Học máy ứng dụng - Nhóm 04", hocmay, hk2_25, 30, "C402", 6, 1, 3);
            taoPhanLopNeuChuaCo("XLA-252-01", "Xử lý ảnh số - Nhóm 01", xla, hk2_25, 48, "C403", 3, 1, 3);
            taoPhanLopNeuChuaCo("XLA-252-02", "Xử lý ảnh số - Nhóm 02", xla, hk2_25, 52, "C403", 5, 1, 3);
            taoPhanLopNeuChuaCo("XLA-252-03", "Xử lý ảnh số - Nhóm 03", xla, hk2_25, 35, "C401", 4, 7, 9);
            taoPhanLopNeuChuaCo("NLP-252-01", "Xử lý ngôn ngữ TN - Nhóm 01", nlp, hk2_25, 44, "Lab AI 1", 5, 4, 6);
            taoPhanLopNeuChuaCo("NLP-252-02", "Xử lý ngôn ngữ TN - Nhóm 02", nlp, hk2_25, 46, "Lab AI 1", 3, 4, 6);
            taoPhanLopNeuChuaCo("DL-252-01", "Học sâu Deep Learning - Nhóm 01", dl, hk2_25, 54, "Lab AI 2", 4, 4, 6);
            taoPhanLopNeuChuaCo("DL-252-02", "Học sâu Deep Learning - Nhóm 02", dl, hk2_25, 68, "Lab AI 2", 6, 7, 9);
            taoPhanLopNeuChuaCo("DL-252-03", "Học sâu Deep Learning - Nhóm 03", dl, hk2_25, 42, "Lab AI 2", 6, 4, 6);

            // Khoa KTTC (12 lớp)
            taoPhanLopNeuChuaCo("KTDC-252-01", "Kinh tế đại cương - Nhóm 01", ktdc, hk2_25, 60, "D201", 2, 1, 3);
            taoPhanLopNeuChuaCo("KTDC-252-02", "Kinh tế đại cương - Nhóm 02", ktdc, hk2_25, 55, "D202", 4, 1, 3);
            taoPhanLopNeuChuaCo("KTDC-252-03", "Kinh tế đại cương - Nhóm 03", ktdc, hk2_25, 58, "D201", 2, 7, 9);
            taoPhanLopNeuChuaCo("KTDC-252-04", "Kinh tế đại cương - Nhóm 04", ktdc, hk2_25, 32, "D202", 6, 1, 3);
            taoPhanLopNeuChuaCo("QTKD-252-01", "Quản trị KD số - Nhóm 01", qtkd, hk2_25, 48, "D203", 3, 1, 3);
            taoPhanLopNeuChuaCo("QTKD-252-02", "Quản trị KD số - Nhóm 02", qtkd, hk2_25, 52, "D203", 5, 1, 3);
            taoPhanLopNeuChuaCo("QTKD-252-03", "Quản trị KD số - Nhóm 03", qtkd, hk2_25, 35, "D201", 4, 7, 9);
            taoPhanLopNeuChuaCo("KETOAN-252-01", "Nguyên lý kế toán - Nhóm 01", ketoan, hk2_25, 45, "D204", 5, 4, 6);
            taoPhanLopNeuChuaCo("KETOAN-252-02", "Nguyên lý kế toán - Nhóm 02", ketoan, hk2_25, 46, "D204", 3, 4, 6);
            taoPhanLopNeuChuaCo("MKT-252-01", "Marketing số - Nhóm 01", mkt, hk2_25, 54, "D205", 4, 4, 6);
            taoPhanLopNeuChuaCo("MKT-252-02", "Marketing số - Nhóm 02", mkt, hk2_25, 68, "D205", 6, 7, 9);
            taoPhanLopNeuChuaCo("MKT-252-03", "Marketing số - Nhóm 03", mkt, hk2_25, 42, "D205", 6, 4, 6);
        }

        // ==============================================================
        // 2. HỌC KỲ 1 - 2025-2026 (LỊCH SỬ KỲ TRƯỚC)
        // ==============================================================
        if (hk1_25 != null) {
            // CNTT
            taoPhanLopNeuChuaCo("LTJ-251-01", "Lập trình Java - HK1 Nhóm 1", ltj, hk1_25, 45, "A201", 2, 1, 3);
            taoPhanLopNeuChuaCo("CSDL-251-01", "Cơ sở dữ liệu - HK1 Nhóm 1", csdl, hk1_25, 50, "B101", 3, 1, 3);
            taoPhanLopNeuChuaCo("PTTKHT-251-01", "PTTKHT - HK1 Nhóm 1", pttkht, hk1_25, 35, "A301", 4, 4, 5);
            taoPhanLopNeuChuaCo("ATTT-251-01", "An toàn TT - HK1 Nhóm 1", attt, hk1_25, 40, "C201", 5, 1, 3);
            taoPhanLopNeuChuaCo("TTNT-251-01", "Trí tuệ nhân tạo - HK1 Nhóm 1", ttnt, hk1_25, 30, "C301", 6, 1, 3);
            // DTVT
            taoPhanLopNeuChuaCo("MMT-251-01", "Mạng máy tính - HK1 Nhóm 1", mmt, hk1_25, 45, "D101", 2, 4, 6);
            taoPhanLopNeuChuaCo("IOT-251-01", "IoT - HK1 Nhóm 1", iot, hk1_25, 40, "D103", 4, 1, 3);
            // KTPM
            taoPhanLopNeuChuaCo("KTHD-251-01", "Kiểm thử PM - HK1 Nhóm 1", kthd, hk1_25, 48, "A401", 3, 1, 3);
            taoPhanLopNeuChuaCo("KTPM-251-01", "Kiến trúc PM - HK1 Nhóm 1", ktpm01, hk1_25, 42, "A403", 5, 1, 3);
            // HTTT
            taoPhanLopNeuChuaCo("ERP-251-01", "HTTT ERP - HK1 Nhóm 1", erp, hk1_25, 50, "B301", 2, 7, 9);
            taoPhanLopNeuChuaCo("TMDT-251-01", "TMĐT - HK1 Nhóm 1", tmdt, hk1_25, 45, "B303", 4, 7, 9);
            // KHMT
            taoPhanLopNeuChuaCo("ML-251-01", "Học máy - HK1 Nhóm 1", hocmay, hk1_25, 52, "C401", 3, 7, 9);
            taoPhanLopNeuChuaCo("XLA-251-01", "Xử lý ảnh - HK1 Nhóm 1", xla, hk1_25, 40, "C403", 5, 4, 6);
            // KTTC
            taoPhanLopNeuChuaCo("KTDC-251-01", "Kinh tế ĐC - HK1 Nhóm 1", ktdc, hk1_25, 55, "D201", 2, 4, 6);
            taoPhanLopNeuChuaCo("QTKD-251-01", "Quản trị KD - HK1 Nhóm 1", qtkd, hk1_25, 46, "D203", 4, 4, 6);
        }

        // ==============================================================
        // 3. HỌC KỲ 2 - 2024-2025 (LỊCH SỬ NĂM TRƯỚC)
        // ==============================================================
        if (hk2_24 != null) {
            // CNTT
            taoPhanLopNeuChuaCo("LTJ-01", "Lập trình Java - Nhóm 1", ltj, hk2_24, 40, "A201", 2, 1, 3);
            taoPhanLopNeuChuaCo("LTJ-02", "Lập trình Java - Nhóm 2", ltj, hk2_24, 35, "A202", 4, 1, 3);
            taoPhanLopNeuChuaCo("CSDL-01", "Cơ sở dữ liệu - Nhóm 1", csdl, hk2_24, 50, "B101", 2, 4, 6);
            taoPhanLopNeuChuaCo("CSDL-02", "Cơ sở dữ liệu - Nhóm 2", csdl, hk2_24, 38, "B102", 3, 1, 3);
            taoPhanLopNeuChuaCo("PTTKHT-01", "PTTKHT - Nhóm 1", pttkht, hk2_24, 45, "A301", 5, 1, 2);
            taoPhanLopNeuChuaCo("PTTKHT-02", "PTTKHT - Nhóm 2", pttkht, hk2_24, 32, "A302", 6, 3, 4);
            taoPhanLopNeuChuaCo("ATTT-01", "An toàn TT - Nhóm 1", attt, hk2_24, 55, "C201", 3, 4, 6);
            taoPhanLopNeuChuaCo("TTNT-01", "Trí tuệ nhân tạo - Nhóm 1", ttnt, hk2_24, 30, "C301", 4, 4, 6);
            // DTVT
            taoPhanLopNeuChuaCo("MMT-242-01", "Mạng máy tính - HK2 Nhóm 1", mmt, hk2_24, 42, "D101", 2, 1, 3);
            taoPhanLopNeuChuaCo("IOT-242-01", "IoT - HK2 Nhóm 1", iot, hk2_24, 38, "D103", 4, 1, 3);
            // KTPM
            taoPhanLopNeuChuaCo("KTHD-242-01", "Kiểm thử PM - HK2 Nhóm 1", kthd, hk2_24, 45, "A401", 3, 1, 3);
            taoPhanLopNeuChuaCo("KTPM-242-01", "Kiến trúc PM - HK2 Nhóm 1", ktpm01, hk2_24, 40, "A403", 5, 1, 3);
            // HTTT
            taoPhanLopNeuChuaCo("ERP-242-01", "HTTT ERP - HK2 Nhóm 1", erp, hk2_24, 48, "B301", 2, 7, 9);
            taoPhanLopNeuChuaCo("TMDT-242-01", "TMĐT - HK2 Nhóm 1", tmdt, hk2_24, 42, "B303", 4, 7, 9);
            // KHMT
            taoPhanLopNeuChuaCo("ML-242-01", "Học máy - HK2 Nhóm 1", hocmay, hk2_24, 50, "C401", 3, 4, 6);
            taoPhanLopNeuChuaCo("XLA-242-01", "Xử lý ảnh - HK2 Nhóm 1", xla, hk2_24, 38, "C403", 6, 4, 6);
            // KTTC
            taoPhanLopNeuChuaCo("KTDC-242-01", "Kinh tế ĐC - HK2 Nhóm 1", ktdc, hk2_24, 55, "D201", 2, 1, 3);
            taoPhanLopNeuChuaCo("QTKD-242-01", "Quản trị KD - HK2 Nhóm 1", qtkd, hk2_24, 44, "D203", 5, 4, 6);
        }
    }

    private LopHocPhan taoPhanLopNeuChuaCo(String maLop, String tenLop, MonHoc monHoc, HocKy hocKy,
                                           int siSo, String phong, int thu, int tietBd, int tietKt) {
        if (monHoc == null || hocKy == null) return null;
        return lopHocPhanRepository.findByMaLop(maLop).orElseGet(() ->
            lopHocPhanRepository.save(LopHocPhan.builder()
                    .maLop(maLop).tenLop(tenLop).monHoc(monHoc).hocKy(hocKy)
                    .siSo(siSo).phong(phong).thu(thu).tietBatDau(tietBd).tietKetThuc(tietKt).build())
        );
    }

    /**
     * Tạo lớp học phần mẫu đại diện cho các học kỳ tương lai (2026-2027 → 2028-2029).
     * Mỗi năm có HK1 + HK2, mỗi khoa có ~4-6 lớp đại diện.
     * Trưởng khoa sẽ thêm lớp thực tế thông qua UI khi đến kỳ.
     */
    private void ensureLopHocPhanTuongLai() {
        String[][] namHocHocKys = {
            {"2026-2027", "Học kỳ 1"}, {"2026-2027", "Học kỳ 2"},
            {"2027-2028", "Học kỳ 1"}, {"2027-2028", "Học kỳ 2"},
            {"2028-2029", "Học kỳ 1"}, {"2028-2029", "Học kỳ 2"},
        };

        // Mã môn đại diện mỗi khoa (1-2 môn/khoa)
        String[][] monHocDaiDien = {
            // {maMon, tenRut}
            {"LTJ",    "Java"},   {"CSDL",  "CSDL"},  // CNTT
            {"MMT",    "MMT"},    {"IOT",   "IoT"},    // DTVT
            {"KTHD",   "KiemThu"},{"QAPM",  "QAPM"},  // KTPM
            {"ERP",    "ERP"},    {"TMDT",  "TMDT"},  // HTTT
            {"HOCMAY", "ML"},     {"DL",    "DL"},    // KHMT
            {"KTDC",   "KTDC"},   {"MKT",   "MKT"},   // KTTC
        };

        for (String[] ky : namHocHocKys) {
            String namHoc = ky[0];
            String tenHocKy = ky[1];
            // Mã ngắn: 262, 271, 272, 281, 282
            String suffix = namHoc.replace("20", "").replace("-20", "") // "26-27" -> "2627"
                    .replace("-", "")  // "2627"
                    .substring(0, 2)   // "26"
                    + (tenHocKy.contains("1") ? "1" : "2"); // "261"

            HocKy hk = hocKyRepository.findAll().stream()
                    .filter(h -> tenHocKy.equalsIgnoreCase(h.getTenHocKy()) && namHoc.equals(h.getNamHoc()))
                    .findFirst().orElse(null);
            if (hk == null) continue;

            int nhom = 1;
            int[] thuArray   = {2, 3, 4, 5, 6, 2, 3, 4, 5, 6, 2, 3};
            int[] tietBdArr  = {1, 1, 1, 1, 1, 4, 4, 4, 7, 7, 7, 7};
            int[] tietKtArr  = {3, 3, 3, 3, 3, 6, 6, 6, 9, 9, 9, 9};
            String[] phongArr= {"A201","B101","D101","A401","B301","C401","D201","A302","B202","C301","D103","A403"};
            int[] siSoArr    = {45, 50, 42, 38, 52, 48, 55, 35, 60, 44, 58, 40};

            for (int i = 0; i < monHocDaiDien.length; i++) {
                String maMon  = monHocDaiDien[i][0];
                String tenRut = monHocDaiDien[i][1];
                MonHoc mon = monHocRepository.findByMaMon(maMon).orElse(null);
                if (mon == null) continue;

                String maLop  = tenRut + "-" + suffix + "-0" + nhom;
                String tenLop = mon.getTenMon() + " - HK" + (tenHocKy.contains("1") ? "1" : "2")
                        + " " + namHoc + " Nhóm " + nhom;

                taoPhanLopNeuChuaCo(maLop, tenLop, mon, hk,
                        siSoArr[i % siSoArr.length],
                        phongArr[i % phongArr.length],
                        thuArray[i % thuArray.length],
                        tietBdArr[i % tietBdArr.length],
                        tietKtArr[i % tietKtArr.length]);
                nhom++;
            }
            log.info("Đã tạo {} lớp học phần mẫu cho {} - {}", monHocDaiDien.length, tenHocKy, namHoc);
        }
    }

    private void ensurePhanCong() {
        NguoiDung tkCntt = nguoiDungRepository.findByUsername("tk.cntt").orElse(null);
        NguoiDung tkDtvt = nguoiDungRepository.findByUsername("tk.dtvt").orElse(null);
        NguoiDung tkKtpm = nguoiDungRepository.findByUsername("tk.ktpm").orElse(null);
        NguoiDung tkHttt = nguoiDungRepository.findByUsername("tk.httt").orElse(null);
        NguoiDung tkKhmt = nguoiDungRepository.findByUsername("tk.khmt").orElse(null);
        NguoiDung tkKttc = nguoiDungRepository.findByUsername("tk.kttc").orElse(null);

        // ==============================================================
        // 1. PHÂN CÔNG HỌC KỲ 2 - 2025-2026 (KỲ ĐANG MỞ)
        // ==============================================================
        // --- Khoa CNTT ---
        GiangVien gvAn = timGiangVienTheoUsername("gv.an");
        GiangVien gvBinh = timGiangVienTheoUsername("gv.binh");
        GiangVien gvCuong = timGiangVienTheoUsername("gv.cuong");
        GiangVien gvEm = timGiangVienTheoUsername("gv.em");
        GiangVien gvHuong = timGiangVienTheoUsername("gv.huong");
        GiangVien gvKhoa = timGiangVienTheoUsername("gv.khoa");

        // gv.an (ĐẠT: 3 lớp ~ 153h)
        taoPhanCongChoLop("LTJ-252-01", gvAn, "DA_DUYET", tkCntt, "Phân công chính thức kỳ 2");
        taoPhanCongChoLop("LTJ-252-02", gvAn, "DA_DUYET", tkCntt, "Phân công lớp nhóm 2");
        taoPhanCongChoLop("LTW-252-01", gvAn, "DA_DUYET", tkCntt, "Phân công thực hành web");

        // gv.binh (ĐẠT: 3 lớp ~ 144h)
        taoPhanCongChoLop("CSDL-252-01", gvBinh, "DA_DUYET", tkCntt, "Phân công cơ sở dữ liệu");
        taoPhanCongChoLop("CSDL-252-02", gvBinh, "DA_DUYET", tkCntt, "Phân công CSDL nhóm 2");
        taoPhanCongChoLop("PTTKHT-252-01", gvBinh, "DA_DUYET", tkCntt, "Phân công PTTKHT");

        // gv.cuong (VƯỢT: 4 lớp ~ 226h vượt định mức PGS 220h)
        taoPhanCongChoLop("CTDL-252-01", gvCuong, "DA_DUYET", tkCntt, "Phân công CTDL");
        taoPhanCongChoLop("CTDL-252-02", gvCuong, "DA_DUYET", tkCntt, "Phân công CTDL nhóm 2");
        taoPhanCongChoLop("TTNT-252-01", gvCuong, "DA_DUYET", tkCntt, "Phân công môn trí tuệ nhân tạo");
        taoPhanCongChoLop("LTJ-252-03", gvCuong, "DA_DUYET", tkCntt, "Lớp đông hội trường");

        // gv.em (THIẾU: 1 lớp 30h < 120h)
        taoPhanCongChoLop("PTTKHT-252-02", gvEm, "DA_DUYET", tkCntt, "Phân công chuẩn");

        // gv.huong (THIẾU: 2 lớp ~ 84h < 120h)
        taoPhanCongChoLop("ATTT-252-01", gvHuong, "DA_DUYET", tkCntt, "Phân công chuyên môn ATTT");
        taoPhanCongChoLop("DTTDM-252-01", gvHuong, "DA_DUYET", tkCntt, "Phân công điện toán đám mây");

        // gv.khoa (ĐẠT: 3 lớp ~ 153h)
        taoPhanCongChoLop("LTJ-252-04", gvKhoa, "DA_DUYET", tkCntt, "Phân công lớp Java nhóm 4");
        taoPhanCongChoLop("CSDL-252-03", gvKhoa, "DA_DUYET", tkCntt, "Phân công lớp CSDL nhóm 3");
        taoPhanCongChoLop("LTW-252-02", gvKhoa, "DA_DUYET", tkCntt, "Phân công thực hành web nhóm 2");

        // --- Khoa DTVT ---
        GiangVien gvDung = timGiangVienTheoUsername("gv.dung");
        GiangVien gvHieu = timGiangVienTheoUsername("gv.hieu");
        GiangVien gvQuang = timGiangVienTheoUsername("gv.quang");
        GiangVien gvLinh = timGiangVienTheoUsername("gv.linh");

        // gv.dung (ĐẠT: 3 lớp ~ 162h)
        taoPhanCongChoLop("MMT-252-01", gvDung, "DA_DUYET", tkDtvt, "Phân công chính thức kỳ 2");
        taoPhanCongChoLop("MMT-252-02", gvDung, "DA_DUYET", tkDtvt, "Phân công mạng MT nhóm 2");
        taoPhanCongChoLop("XLTHS-252-01", gvDung, "DA_DUYET", tkDtvt, "Phân công xử lý tín hiệu");

        // gv.hieu (VƯỢT: 5 lớp ~ 283h > 280h)
        taoPhanCongChoLop("MMT-252-03", gvHieu, "DA_DUYET", tkDtvt, "Phân công nhóm 3");
        taoPhanCongChoLop("IOT-252-01", gvHieu, "DA_DUYET", tkDtvt, "Phân công chuyên đề IoT 1");
        taoPhanCongChoLop("IOT-252-02", gvHieu, "DA_DUYET", tkDtvt, "Phân công chuyên đề IoT 2");
        taoPhanCongChoLop("HTN-252-01", gvHieu, "DA_DUYET", tkDtvt, "Phân công hệ thống nhúng 1");
        taoPhanCongChoLop("HTN-252-02", gvHieu, "DA_DUYET", tkDtvt, "Phân công hệ thống nhúng lớp đông");

        // gv.quang (ĐẠT: 3 lớp ~ 153h)
        taoPhanCongChoLop("IOT-252-03", gvQuang, "DA_DUYET", tkDtvt, "Phân công IoT nhóm 3");
        taoPhanCongChoLop("XLTHS-252-02", gvQuang, "DA_DUYET", tkDtvt, "Phân công XLTHS nhóm 2");
        taoPhanCongChoLop("HTN-252-03", gvQuang, "DA_DUYET", tkDtvt, "Phân công HTN nhóm 3");

        // gv.linh (THIẾU: 1 lớp ~ 45h < 120h)
        taoPhanCongChoLop("MMT-252-04", gvLinh, "DA_DUYET", tkDtvt, "Phân công MMT nhóm 4");

        // --- Khoa KTPM ---
        GiangVien gvMinh = timGiangVienTheoUsername("gv.minh");
        GiangVien gvThanh = timGiangVienTheoUsername("gv.thanh");
        GiangVien gvTuan = timGiangVienTheoUsername("gv.tuan");
        GiangVien gvGiang = timGiangVienTheoUsername("gv.giang");

        // gv.minh (ĐẠT: 3 lớp ~ 144h)
        taoPhanCongChoLop("KTHD-252-01", gvMinh, "DA_DUYET", tkKtpm, "Phân công kiểm thử PM 1");
        taoPhanCongChoLop("KTHD-252-02", gvMinh, "DA_DUYET", tkKtpm, "Phân công kiểm thử PM 2");
        taoPhanCongChoLop("TKGD-252-01", gvMinh, "DA_DUYET", tkKtpm, "Phân công thiết kế UI/UX 1");

        // gv.thanh (VƯỢT: 5 lớp ~ 283h > 260h)
        taoPhanCongChoLop("KTHD-252-03", gvThanh, "DA_DUYET", tkKtpm, "Phân công kiểm thử nhóm 3");
        taoPhanCongChoLop("KTPM-252-01", gvThanh, "DA_DUYET", tkKtpm, "Phân công kiến trúc PM 1");
        taoPhanCongChoLop("KTPM-252-02", gvThanh, "DA_DUYET", tkKtpm, "Phân công kiến trúc PM 2");
        taoPhanCongChoLop("QAPM-252-01", gvThanh, "DA_DUYET", tkKtpm, "Phân công quản lý DA 1");
        taoPhanCongChoLop("QAPM-252-02", gvThanh, "DA_DUYET", tkKtpm, "Phân công quản lý DA lớp đông");

        // gv.tuan (ĐẠT: 3 lớp ~ 135h)
        taoPhanCongChoLop("KTPM-252-03", gvTuan, "DA_DUYET", tkKtpm, "Phân công kiến trúc PM 3");
        taoPhanCongChoLop("QAPM-252-03", gvTuan, "DA_DUYET", tkKtpm, "Phân công quản lý dự án 3");
        taoPhanCongChoLop("TKGD-252-02", gvTuan, "DA_DUYET", tkKtpm, "Phân công UI/UX nhóm 2");

        // gv.giang (THIẾU: 1 lớp ~ 45h < 120h)
        taoPhanCongChoLop("KTHD-252-04", gvGiang, "DA_DUYET", tkKtpm, "Phân công kiểm thử PM nhóm 4");

        // --- Khoa HTTT ---
        GiangVien gvPhuong = timGiangVienTheoUsername("gv.phuong");
        GiangVien gvLong = timGiangVienTheoUsername("gv.long");
        GiangVien gvHien = timGiangVienTheoUsername("gv.hien");
        GiangVien gvDuc = timGiangVienTheoUsername("gv.duc");

        // gv.phuong (ĐẠT: 3 lớp ~ 162h)
        taoPhanCongChoLop("ERP-252-01", gvPhuong, "DA_DUYET", tkHttt, "Phân công hệ thống ERP 1");
        taoPhanCongChoLop("ERP-252-02", gvPhuong, "DA_DUYET", tkHttt, "Phân công hệ thống ERP 2");
        taoPhanCongChoLop("BI-252-01", gvPhuong, "DA_DUYET", tkHttt, "Phân công BI 1");

        // gv.long (VƯỢT: 5 lớp ~ 288h > 280h)
        taoPhanCongChoLop("ERP-252-03", gvLong, "DA_DUYET", tkHttt, "Phân công ERP nhóm 3");
        taoPhanCongChoLop("TMDT-252-01", gvLong, "DA_DUYET", tkHttt, "Phân công TMĐT 1");
        taoPhanCongChoLop("TMDT-252-02", gvLong, "DA_DUYET", tkHttt, "Phân công TMĐT 2");
        taoPhanCongChoLop("QTDL-252-01", gvLong, "DA_DUYET", tkHttt, "Phân công quản trị CSDL lớn 1");
        taoPhanCongChoLop("QTDL-252-02", gvLong, "DA_DUYET", tkHttt, "Phân công quản trị CSDL lớn 2");

        // gv.hien (ĐẠT: 3 lớp ~ 153h)
        taoPhanCongChoLop("TMDT-252-03", gvHien, "DA_DUYET", tkHttt, "Phân công TMĐT nhóm 3");
        taoPhanCongChoLop("QTDL-252-03", gvHien, "DA_DUYET", tkHttt, "Phân công QTDL nhóm 3");
        taoPhanCongChoLop("BI-252-02", gvHien, "DA_DUYET", tkHttt, "Phân công BI nhóm 2");

        // gv.duc (THIẾU: 1 lớp ~ 45h < 120h)
        taoPhanCongChoLop("ERP-252-04", gvDuc, "DA_DUYET", tkHttt, "Phân công ERP nhóm 4");

        // --- Khoa KHMT ---
        GiangVien gvViet = timGiangVienTheoUsername("gv.viet");
        GiangVien gvNga = timGiangVienTheoUsername("gv.nga");
        GiangVien gvSon = timGiangVienTheoUsername("gv.son");
        GiangVien gvMai = timGiangVienTheoUsername("gv.mai");

        // gv.viet (ĐẠT: 3 lớp ~ 162h)
        taoPhanCongChoLop("ML-252-01", gvViet, "DA_DUYET", tkKhmt, "Phân công học máy ứng dụng 1");
        taoPhanCongChoLop("ML-252-02", gvViet, "DA_DUYET", tkKhmt, "Phân công học máy ứng dụng 2");
        taoPhanCongChoLop("NLP-252-01", gvViet, "DA_DUYET", tkKhmt, "Phân công NLP 1");

        // gv.nga (VƯỢT: 5 lớp ~ 288h > 280h)
        taoPhanCongChoLop("ML-252-03", gvNga, "DA_DUYET", tkKhmt, "Phân công học máy nhóm 3");
        taoPhanCongChoLop("XLA-252-01", gvNga, "DA_DUYET", tkKhmt, "Phân công xử lý ảnh 1");
        taoPhanCongChoLop("XLA-252-02", gvNga, "DA_DUYET", tkKhmt, "Phân công xử lý ảnh 2");
        taoPhanCongChoLop("DL-252-01", gvNga, "DA_DUYET", tkKhmt, "Phân công học sâu 1");
        taoPhanCongChoLop("DL-252-02", gvNga, "DA_DUYET", tkKhmt, "Phân công học sâu 2");

        // gv.son (ĐẠT: 3 lớp ~ 153h)
        taoPhanCongChoLop("XLA-252-03", gvSon, "DA_DUYET", tkKhmt, "Phân công xử lý ảnh 3");
        taoPhanCongChoLop("NLP-252-02", gvSon, "DA_DUYET", tkKhmt, "Phân công NLP nhóm 2");
        taoPhanCongChoLop("DL-252-03", gvSon, "DA_DUYET", tkKhmt, "Phân công học sâu nhóm 3");

        // gv.mai (THIẾU: 1 lớp ~ 45h < 120h)
        taoPhanCongChoLop("ML-252-04", gvMai, "DA_DUYET", tkKhmt, "Phân công học máy nhóm 4");

        // --- Khoa KTTC ---
        GiangVien gvLan = timGiangVienTheoUsername("gv.lan");
        GiangVien gvTrang = timGiangVienTheoUsername("gv.trang");
        GiangVien gvDat = timGiangVienTheoUsername("gv.dat");
        GiangVien gvThao = timGiangVienTheoUsername("gv.thao");

        // gv.lan (ĐẠT: 3 lớp ~ 162h)
        taoPhanCongChoLop("KTDC-252-01", gvLan, "DA_DUYET", tkKttc, "Phân công kinh tế đại cương 1");
        taoPhanCongChoLop("KTDC-252-02", gvLan, "DA_DUYET", tkKttc, "Phân công kinh tế đại cương 2");
        taoPhanCongChoLop("KETOAN-252-01", gvLan, "DA_DUYET", tkKttc, "Phân công kế toán 1");

        // gv.trang (VƯỢT: 5 lớp ~ 288h > 260h)
        taoPhanCongChoLop("KTDC-252-03", gvTrang, "DA_DUYET", tkKttc, "Phân công kinh tế nhóm 3");
        taoPhanCongChoLop("QTKD-252-01", gvTrang, "DA_DUYET", tkKttc, "Phân công quản trị KD 1");
        taoPhanCongChoLop("QTKD-252-02", gvTrang, "DA_DUYET", tkKttc, "Phân công quản trị KD 2");
        taoPhanCongChoLop("MKT-252-01", gvTrang, "DA_DUYET", tkKttc, "Phân công marketing số 1");
        taoPhanCongChoLop("MKT-252-02", gvTrang, "DA_DUYET", tkKttc, "Phân công marketing số 2");

        // gv.dat (ĐẠT: 3 lớp ~ 153h)
        taoPhanCongChoLop("QTKD-252-03", gvDat, "DA_DUYET", tkKttc, "Phân công quản trị KD 3");
        taoPhanCongChoLop("KETOAN-252-02", gvDat, "DA_DUYET", tkKttc, "Phân công kế toán 2");
        taoPhanCongChoLop("MKT-252-03", gvDat, "DA_DUYET", tkKttc, "Phân công marketing số 3");

        // gv.thao (THIẾU: 1 lớp ~ 45h < 120h)
        taoPhanCongChoLop("KTDC-252-04", gvThao, "DA_DUYET", tkKttc, "Phân công kinh tế đại cương 4");

        // ==============================================================
        // 2. PHÂN CÔNG HỌC KỲ 1 - 2025-2026
        // ==============================================================
        taoPhanCongChoLop("LTJ-251-01", gvAn, "DA_DUYET", tkCntt, "Kỳ 1 năm học 2025-2026");
        taoPhanCongChoLop("CSDL-251-01", gvBinh, "DA_DUYET", tkCntt, "Kỳ 1 năm học 2025-2026");
        taoPhanCongChoLop("PTTKHT-251-01", gvEm, "DA_DUYET", tkCntt, "Kỳ 1 năm học 2025-2026");
        taoPhanCongChoLop("ATTT-251-01", gvHuong, "DA_DUYET", tkCntt, "Kỳ 1 năm học 2025-2026");
        taoPhanCongChoLop("TTNT-251-01", gvCuong, "DA_DUYET", tkCntt, "Kỳ 1 năm học 2025-2026");

        taoPhanCongChoLop("MMT-251-01", gvDung, "DA_DUYET", tkDtvt, "Kỳ 1 năm học 2025-2026");
        taoPhanCongChoLop("IOT-251-01", gvHieu, "DA_DUYET", tkDtvt, "Kỳ 1 năm học 2025-2026");

        taoPhanCongChoLop("KTHD-251-01", gvMinh, "DA_DUYET", tkKtpm, "Kỳ 1 năm học 2025-2026");
        taoPhanCongChoLop("KTPM-251-01", gvThanh, "DA_DUYET", tkKtpm, "Kỳ 1 năm học 2025-2026");

        taoPhanCongChoLop("ERP-251-01", gvPhuong, "DA_DUYET", tkHttt, "Kỳ 1 năm học 2025-2026");
        taoPhanCongChoLop("TMDT-251-01", gvLong, "DA_DUYET", tkHttt, "Kỳ 1 năm học 2025-2026");

        taoPhanCongChoLop("ML-251-01", gvViet, "DA_DUYET", tkKhmt, "Kỳ 1 năm học 2025-2026");
        taoPhanCongChoLop("XLA-251-01", gvNga, "DA_DUYET", tkKhmt, "Kỳ 1 năm học 2025-2026");

        taoPhanCongChoLop("KTDC-251-01", gvLan, "DA_DUYET", tkKttc, "Kỳ 1 năm học 2025-2026");
        taoPhanCongChoLop("QTKD-251-01", gvTrang, "DA_DUYET", tkKttc, "Kỳ 1 năm học 2025-2026");

        // ==============================================================
        // 3. PHÂN CÔNG HỌC KỲ 2 - 2024-2025
        // ==============================================================
        taoPhanCongChoLop("LTJ-01", gvAn, "DA_DUYET", tkCntt, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("LTJ-02", gvAn, "DA_DUYET", tkCntt, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("CSDL-01", gvBinh, "DA_DUYET", tkCntt, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("CSDL-02", gvBinh, "DA_DUYET", tkCntt, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("PTTKHT-01", gvEm, "DA_DUYET", tkCntt, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("ATTT-01", gvHuong, "DA_DUYET", tkCntt, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("TTNT-01", gvCuong, "DA_DUYET", tkCntt, "Học kỳ 2 2024-2025");

        taoPhanCongChoLop("MMT-242-01", gvDung, "DA_DUYET", tkDtvt, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("IOT-242-01", gvHieu, "DA_DUYET", tkDtvt, "Học kỳ 2 2024-2025");

        taoPhanCongChoLop("KTHD-242-01", gvMinh, "DA_DUYET", tkKtpm, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("KTPM-242-01", gvThanh, "DA_DUYET", tkKtpm, "Học kỳ 2 2024-2025");

        taoPhanCongChoLop("ERP-242-01", gvPhuong, "DA_DUYET", tkHttt, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("TMDT-242-01", gvLong, "DA_DUYET", tkHttt, "Học kỳ 2 2024-2025");

        taoPhanCongChoLop("ML-242-01", gvViet, "DA_DUYET", tkKhmt, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("XLA-242-01", gvNga, "DA_DUYET", tkKhmt, "Học kỳ 2 2024-2025");

        taoPhanCongChoLop("KTDC-242-01", gvLan, "DA_DUYET", tkKttc, "Học kỳ 2 2024-2025");
        taoPhanCongChoLop("QTKD-242-01", gvTrang, "DA_DUYET", tkKttc, "Học kỳ 2 2024-2025");
    }

    private GiangVien timGiangVienTheoUsername(String username) {
        return nguoiDungRepository.findByUsername(username)
                .flatMap(u -> giangVienRepository.findByNguoiDung_Id(u.getId()))
                .orElse(null);
    }

    private void taoPhanCongChoLop(String maLop, GiangVien gv, String trangThai, NguoiDung nguoiDuyet, String ghiChu) {
        if (gv == null) return;
        LopHocPhan lop = lopHocPhanRepository.findByMaLop(maLop).orElse(null);
        if (lop == null) return;

        // Kiểm tra xem lớp đã có phân công chưa
        if (phanCongRepository.findByLopHocPhan_Id(lop.getId()).isPresent()) return;

        String namHoc = lop.getHocKy().getNamHoc();
        // Dùng công thức TT20: soTiet × K_loaiMon × K_siSo
        double[] snap = khoiLuongService.tinhGioChuanVaHeSo(lop, namHoc);
        double gioChuan = snap[0];
        double heSo     = snap[1];

        PhanCong pc = PhanCong.builder()
                .giangVien(gv)
                .lopHocPhan(lop)
                .hocKy(lop.getHocKy())
                .ngayPhanCong(LocalDateTime.now())
                .heSoSnapshot(heSo)
                .gioChuanSnapshot(gioChuan)
                .trangThai(trangThai)
                .ghiChu(ghiChu)
                .nguoiDuyet("DA_DUYET".equals(trangThai) ? nguoiDuyet : null)
                .ngayDuyet("DA_DUYET".equals(trangThai) ? LocalDateTime.now() : null)
                .build();

        phanCongRepository.save(pc);
    }
}
