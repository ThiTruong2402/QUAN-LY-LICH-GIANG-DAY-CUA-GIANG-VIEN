package com.quanlygiaoduc.controller;

import com.quanlygiaoduc.entity.*;
import com.quanlygiaoduc.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.quanlygiaoduc.dto.KhoiLuongDto;
import com.quanlygiaoduc.service.KhoiLuongService;
import com.quanlygiaoduc.service.PhanCongService;
import java.util.List;

/**
 * Admin Controller: quản lý toàn bộ danh mục hệ thống
 * - Khoa, Môn học, Học kỳ, Hệ số quy đổi, Định mức, Tài khoản
 */
@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
@org.springframework.transaction.annotation.Transactional(readOnly = true)
public class AdminController {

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
    private final PhanCongService phanCongService;

    // ============================================================
    // DASHBOARD
    // ============================================================
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("tongKhoa", khoaRepository.count());
        model.addAttribute("tongMonHoc", monHocRepository.count());
        model.addAttribute("tongNguoiDung", nguoiDungRepository.count());
        model.addAttribute("tongGiangVien", giangVienRepository.count());
        model.addAttribute("tongLopHocPhan", lopHocPhanRepository.count());
        model.addAttribute("tongPhanCong", phanCongRepository.count());
        model.addAttribute("hocKyList", hocKyRepository.findByTrangThai("DANG_MO"));
        model.addAttribute("allHocKyList", hocKyRepository.findAllByOrderByNamHocDescTenHocKyAsc());
        return "admin/dashboard";
    }

    // ============================================================
    // QUẢN LÝ KHOA
    // ============================================================
    @GetMapping("/khoa")
    public String danhSachKhoa(Model model) {
        model.addAttribute("khoaList", khoaRepository.findAll());
        model.addAttribute("khoa", new Khoa());
        return "admin/khoa/list";
    }

    @PostMapping("/khoa/luu")
    @org.springframework.transaction.annotation.Transactional
    public String luuKhoa(@ModelAttribute Khoa khoa, RedirectAttributes ra) {
        try {
            khoaRepository.save(khoa);
            ra.addFlashAttribute("success", "Lưu khoa thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/khoa";
    }

    @GetMapping("/khoa/xoa/{id}")
    @org.springframework.transaction.annotation.Transactional
    public String xoaKhoa(@PathVariable Long id, RedirectAttributes ra) {
        try {
            khoaRepository.deleteById(id);
            ra.addFlashAttribute("success", "Xóa khoa thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Không thể xóa khoa có dữ liệu liên quan!");
        }
        return "redirect:/admin/khoa";
    }

    // ============================================================
    // QUẢN LÝ MÔN HỌC
    // ============================================================
    @GetMapping("/monhoc")
    public String danhSachMonHoc(Model model) {
        model.addAttribute("monHocList", monHocRepository.findAll());
        model.addAttribute("monHoc", new MonHoc());
        model.addAttribute("khoaList", khoaRepository.findAll());
        return "admin/monhoc/list";
    }

    @PostMapping("/monhoc/luu")
    @org.springframework.transaction.annotation.Transactional
    public String luuMonHoc(@ModelAttribute MonHoc monHoc,
                             @RequestParam Long khoaId,
                             RedirectAttributes ra) {
        try {
            Khoa khoa = khoaRepository.findById(khoaId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khoa"));
            monHoc.setKhoa(khoa);
            MonHoc saved = monHocRepository.save(monHoc);

            // Đồng bộ lại snapshot giờ chuẩn cho toàn bộ phân công đang active
            // thuộc môn này (khi số tiết hoặc loại môn thay đổi)
            if (saved.getId() != null) {
                phanCongService.capNhatSnapshotTheoMon(saved.getId());
            }
            ra.addFlashAttribute("success", "Lưu môn học thành công! Giờ chuẩn đã được cập nhật.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/monhoc";
    }

    @GetMapping("/monhoc/xoa/{id}")
    @org.springframework.transaction.annotation.Transactional
    public String xoaMonHoc(@PathVariable Long id, RedirectAttributes ra) {
        try {
            monHocRepository.deleteById(id);
            ra.addFlashAttribute("success", "Xóa môn học thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Không thể xóa môn học có dữ liệu liên quan!");
        }
        return "redirect:/admin/monhoc";
    }

    // ============================================================
    // QUẢN LÝ HỌC KỲ
    // ============================================================
    @GetMapping("/hocky")
    public String danhSachHocKy(Model model) {
        model.addAttribute("hocKyList", hocKyRepository.findAllByOrderByNamHocDescTenHocKyAsc());
        model.addAttribute("hocKy", new HocKy());
        return "admin/hocky/list";
    }

    @PostMapping("/hocky/luu")
    @org.springframework.transaction.annotation.Transactional
    public String luuHocKy(@ModelAttribute HocKy hocKy, RedirectAttributes ra) {
        try {
            hocKyRepository.save(hocKy);
            ra.addFlashAttribute("success", "Lưu học kỳ thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/hocky";
    }

    @GetMapping("/hocky/kichhoat/{id}")
    @org.springframework.transaction.annotation.Transactional
    public String kichHoatHocKy(@PathVariable Long id, RedirectAttributes ra) {
        try {
            java.util.List<HocKy> all = hocKyRepository.findAll();
            for (HocKy hk : all) {
                if (hk.getId().equals(id)) {
                    hk.setTrangThai("DANG_MO");
                } else if ("DANG_MO".equals(hk.getTrangThai())) {
                    hk.setTrangThai("DA_DONG");
                }
            }
            hocKyRepository.saveAll(all);
            ra.addFlashAttribute("success", "Đã kích hoạt học kỳ thành Đang mở!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/hocky";
    }

    @GetMapping("/hocky/xoa/{id}")
    @org.springframework.transaction.annotation.Transactional
    public String xoaHocKy(@PathVariable Long id, RedirectAttributes ra) {
        try {
            hocKyRepository.deleteById(id);
            ra.addFlashAttribute("success", "Xóa học kỳ thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Không thể xóa học kỳ có dữ liệu liên quan!");
        }
        return "redirect:/admin/hocky";
    }

    // ============================================================
    // QUẢN LÝ HỆ SỐ QUY ĐỔI
    // ============================================================
    @GetMapping("/hesoquydoi")
    public String danhSachHeSoQuyDoi(Model model) {
        model.addAttribute("heSoList", heSoQuyDoiRepository.findAll());
        model.addAttribute("heSo", new HeSoQuyDoi());
        return "admin/hesoquydoi/list";
    }

    @PostMapping("/hesoquydoi/luu")
    @org.springframework.transaction.annotation.Transactional
    public String luuHeSoQuyDoi(@ModelAttribute HeSoQuyDoi heSo, RedirectAttributes ra) {
        try {
            heSoQuyDoiRepository.save(heSo);
            ra.addFlashAttribute("success", "Lưu hệ số quy đổi thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/hesoquydoi";
    }

    @GetMapping("/hesoquydoi/xoa/{id}")
    @org.springframework.transaction.annotation.Transactional
    public String xoaHeSo(@PathVariable Long id, RedirectAttributes ra) {
        try {
            heSoQuyDoiRepository.deleteById(id);
            ra.addFlashAttribute("success", "Xóa hệ số thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi xóa: " + e.getMessage());
        }
        return "redirect:/admin/hesoquydoi";
    }

    // ============================================================
    // QUẢN LÝ ĐỊNH MỨC
    // ============================================================
    @GetMapping("/dinhmuc")
    public String danhSachDinhMuc(Model model) {
        model.addAttribute("dinhMucList", dinhMucRepository.findAll());
        model.addAttribute("dinhMuc", new DinhMuc());
        return "admin/dinhmuc/list";
    }

    @PostMapping("/dinhmuc/luu")
    @org.springframework.transaction.annotation.Transactional
    public String luuDinhMuc(@ModelAttribute DinhMuc dinhMuc, RedirectAttributes ra) {
        try {
            dinhMucRepository.save(dinhMuc);
            ra.addFlashAttribute("success", "Lưu định mức thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/dinhmuc";
    }

    @GetMapping("/dinhmuc/xoa/{id}")
    @org.springframework.transaction.annotation.Transactional
    public String xoaDinhMuc(@PathVariable Long id, RedirectAttributes ra) {
        try {
            dinhMucRepository.deleteById(id);
            ra.addFlashAttribute("success", "Xóa định mức thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi xóa: " + e.getMessage());
        }
        return "redirect:/admin/dinhmuc";
    }

    // ============================================================
    // QUẢN LÝ TÀI KHOẢN
    // ============================================================
    @GetMapping("/nguoidung")
    public String danhSachNguoiDung(Model model) {
        model.addAttribute("nguoiDungList", nguoiDungRepository.findAll());
        model.addAttribute("khoaList", khoaRepository.findAll());
        return "admin/nguoidung/list";
    }

    @GetMapping("/nguoidung/them")
    public String formThemNguoiDung(Model model) {
        model.addAttribute("nguoiDung", new NguoiDung());
        model.addAttribute("khoaList", khoaRepository.findAll());
        return "admin/nguoidung/form";
    }

    @PostMapping("/nguoidung/luu")
    @org.springframework.transaction.annotation.Transactional
    public String luuNguoiDung(@ModelAttribute NguoiDung nguoiDung,
                                @RequestParam(required = false) Long khoaId,
                                @RequestParam(required = false) String maNhanVien,
                                @RequestParam(required = false) String chucDanh,
                                @RequestParam(required = false) String soDienThoai,
                                RedirectAttributes ra) {
        try {
            if (khoaId != null) {
                nguoiDung.setKhoa(khoaRepository.findById(khoaId).orElse(null));
            }

            boolean isTaoMoi = (nguoiDung.getId() == null);
            if (isTaoMoi) {
                // Tạo mới: yêu cầu password, hash trước khi lưu
                String rawPassword = nguoiDung.getPassword();
                if (rawPassword == null || rawPassword.isBlank()) {
                    ra.addFlashAttribute("error", "Mật khẩu không được để trống khi tạo tài khoản mới!");
                    return "redirect:/admin/nguoidung";
                }
                nguoiDung.setPassword(passwordEncoder.encode(rawPassword));
            } else {
                // Cập nhật: chỉ hash password nếu admin có điền mật khẩu mới
                // BUG-09: Trước đây luôn hash dù password rỗng, gây mất mật khẩu
                String rawPassword = nguoiDung.getPassword();
                if (rawPassword != null && !rawPassword.isBlank()) {
                    nguoiDung.setPassword(passwordEncoder.encode(rawPassword));
                } else {
                    // Giữ nguyên password cũ trong DB
                    NguoiDung existing = nguoiDungRepository.findById(nguoiDung.getId())
                            .orElseThrow(() -> new RuntimeException("Không tìm thấy tài khoản"));
                    nguoiDung.setPassword(existing.getPassword());
                }
            }

            NguoiDung saved = nguoiDungRepository.save(nguoiDung);

            // Nếu là giảng viên và là tạo mới, tạo thêm GiangVien record
            if (isTaoMoi && "GIANG_VIEN".equals(nguoiDung.getVaiTro())) {
                // Kiểm tra chưa tồn tại GiangVien record
                if (!giangVienRepository.findByNguoiDung_Id(saved.getId()).isPresent()) {
                    GiangVien gv = GiangVien.builder()
                            .nguoiDung(saved)
                            .maNhanVien(maNhanVien)
                            .chucDanh(chucDanh != null ? chucDanh : "GIANG_VIEN")
                            .soDienThoai(soDienThoai)
                            .build();
                    giangVienRepository.save(gv);
                }
            }

            // BUG-10: Không hiển thị mật khẩu gốc trong flash message
            ra.addFlashAttribute("success",
                    (isTaoMoi ? "Tạo" : "Cập nhật") + " tài khoản thành công! (Username: "
                            + nguoiDung.getUsername() + ")");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/nguoidung";
    }

    @GetMapping("/nguoidung/toggle/{id}")
    @org.springframework.transaction.annotation.Transactional
    public String toggleNguoiDung(@PathVariable Long id, RedirectAttributes ra) {
        try {
            NguoiDung nd = nguoiDungRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy"));
            nd.setEnabled(!nd.getEnabled());
            nguoiDungRepository.save(nd);
            ra.addFlashAttribute("success", (nd.getEnabled() ? "Kích hoạt" : "Vô hiệu hóa") + " tài khoản thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/nguoidung";
    }

    @PostMapping("/nguoidung/reset-matkhau")
    @org.springframework.transaction.annotation.Transactional
    public String resetMatKhau(@RequestParam Long id,
                               @RequestParam String newPassword,
                               RedirectAttributes ra) {
        try {
            if (newPassword == null || newPassword.isBlank()) {
                ra.addFlashAttribute("error", "Mật khẩu mới không được để trống!");
                return "redirect:/admin/nguoidung";
            }
            NguoiDung nd = nguoiDungRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy tài khoản"));
            nd.setPassword(passwordEncoder.encode(newPassword));
            nguoiDungRepository.save(nd);
            // BUG-11: Không hiển thị mật khẩu mới trong flash message
            ra.addFlashAttribute("success", "Đặt lại mật khẩu cho " + nd.getUsername() + " thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi đặt lại mật khẩu: " + e.getMessage());
        }
        return "redirect:/admin/nguoidung";
    }

    // ============================================================
    // THỐNG KÊ TOÀN TRƯỜNG & TỪNG KHOA
    // ============================================================
    @GetMapping("/thongke")
    public String thongKe(@RequestParam(required = false) Long hocKyId,
                           @RequestParam(required = false) Long khoaId,
                           Model model) {
        List<HocKy> hocKyList = hocKyRepository.findAllByOrderByNamHocDescTenHocKyAsc();
        List<Khoa> khoaList = khoaRepository.findAll();

        HocKy hocKySelected = null;
        if (hocKyId != null) {
            hocKySelected = hocKyRepository.findById(hocKyId).orElse(null);
        } else {
            hocKySelected = hocKyRepository.findByTrangThai("DANG_MO").stream().findFirst()
                    .orElse(hocKyList.isEmpty() ? null : hocKyList.get(0));
        }

        Khoa khoaSelected = null;
        if (khoaId != null) {
            khoaSelected = khoaRepository.findById(khoaId).orElse(null);
        }

        List<Khoa> targetKhoaList = (khoaSelected != null) ? List.of(khoaSelected) : khoaList;
        List<java.util.Map<String, Object>> khoaStats = new java.util.ArrayList<>();

        double tongGioToanTruong = 0.0;
        int tongGvToanTruong = 0;
        int tongLopToanTruong = 0;
        long soGvVuotToanTruong = 0;
        long soGvDatToanTruong = 0;
        long soGvThieuToanTruong = 0;

        for (Khoa k : targetKhoaList) {
            List<GiangVien> gvList = giangVienRepository.findByKhoaId(k.getId());
            List<LopHocPhan> lopList = (hocKySelected != null) ?
                    lopHocPhanRepository.findByKhoaAndHocKy(k.getId(), hocKySelected.getId()) :
                    List.of();

            List<KhoiLuongDto> klList = (hocKySelected != null) ?
                    khoiLuongService.tinhKhoiLuongKhoa(k.getId(), hocKySelected.getId(), hocKySelected.getNamHoc()) :
                    List.of();

            double tongGioKhoa = klList.stream().mapToDouble(KhoiLuongDto::getTongGioChuan).sum();
            long vuot = klList.stream().filter(kl -> "VUOT".equals(kl.getTrangThaiKhoiLuong())).count();
            long dat = klList.stream().filter(kl -> "DAT".equals(kl.getTrangThaiKhoiLuong())).count();
            long thieu = klList.stream().filter(kl -> "THIEU".equals(kl.getTrangThaiKhoiLuong())).count();

            java.util.Map<String, Object> map = new java.util.HashMap<>();
            map.put("khoa", k);
            map.put("soGiangVien", gvList.size());
            map.put("soLop", lopList.size());
            map.put("tongGio", tongGioKhoa);
            map.put("gioTrungBinh", gvList.isEmpty() ? 0.0 : tongGioKhoa / gvList.size());
            map.put("soVuot", vuot);
            map.put("soDat", dat);
            map.put("soThieu", thieu);
            khoaStats.add(map);

            tongGioToanTruong += tongGioKhoa;
            tongGvToanTruong += gvList.size();
            tongLopToanTruong += lopList.size();
            soGvVuotToanTruong += vuot;
            soGvDatToanTruong += dat;
            soGvThieuToanTruong += thieu;
        }

        model.addAttribute("hocKyList", hocKyList);
        model.addAttribute("khoaList", khoaList);
        model.addAttribute("hocKySelected", hocKySelected);
        model.addAttribute("khoaSelected", khoaSelected);
        model.addAttribute("khoaStats", khoaStats);
        model.addAttribute("tongGioToanTruong", tongGioToanTruong);
        model.addAttribute("tongGvToanTruong", tongGvToanTruong);
        model.addAttribute("tongLopToanTruong", tongLopToanTruong);
        model.addAttribute("soGvVuotToanTruong", soGvVuotToanTruong);
        model.addAttribute("soGvDatToanTruong", soGvDatToanTruong);
        model.addAttribute("soGvThieuToanTruong", soGvThieuToanTruong);

        return "admin/thongke/index";
    }
}
