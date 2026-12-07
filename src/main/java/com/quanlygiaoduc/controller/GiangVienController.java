package com.quanlygiaoduc.controller;

import com.quanlygiaoduc.dto.KhoiLuongDto;
import com.quanlygiaoduc.entity.*;
import com.quanlygiaoduc.repository.*;
import com.quanlygiaoduc.repository.GiangVienRepository;
import com.quanlygiaoduc.service.KhoiLuongService;
import com.quanlygiaoduc.service.PhanCongService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Giảng viên Controller
 * - Xem lịch dạy của bản thân
 * - Xem khối lượng giờ chuẩn từng kỳ
 */
@Controller
@RequestMapping("/giangvien")
@PreAuthorize("hasAnyRole('GIANG_VIEN', 'TRUONG_KHOA', 'ADMIN')")
@RequiredArgsConstructor
public class GiangVienController {

    private final PhanCongService phanCongService;
    private final KhoiLuongService khoiLuongService;
    private final NguoiDungRepository nguoiDungRepository;
    private final GiangVienRepository giangVienRepository;
    private final HocKyRepository hocKyRepository;

    private NguoiDung getCurrentUser(Authentication auth) {
        return nguoiDungRepository.findByUsername(auth.getName()).orElse(null);
    }

    @GetMapping("/dashboard")
    @org.springframework.transaction.annotation.Transactional
    public String dashboard(Model model, Authentication auth) {
        NguoiDung currentUser = getCurrentUser(auth);
        if (currentUser == null) return "redirect:/login";

        List<HocKy> hocKyList = hocKyRepository.findAllByOrderByNamHocDescTenHocKyAsc();
        model.addAttribute("hocKyList", hocKyList);

        // Học kỳ đang mở
        HocKy hkHienTai = hocKyRepository.findByTrangThai("DANG_MO").stream().findFirst()
                .orElse(hocKyList.isEmpty() ? null : hocKyList.get(0));

        if (hkHienTai != null) {
            model.addAttribute("hocKyHienTai", hkHienTai);
            GiangVien gv = giangVienRepository.findByNguoiDung_Id(currentUser.getId()).orElse(null);
            if (gv == null && "GIANG_VIEN".equals(currentUser.getVaiTro())) {
                // BUG-07: Chỉ tự tạo hồ sơ giảng viên cho tài khoản GIANG_VIEN,
                // không tạo cho TRUONG_KHOA hay ADMIN
                gv = giangVienRepository.save(GiangVien.builder()
                        .nguoiDung(currentUser)
                        .maNhanVien("GV" + String.format("%03d", currentUser.getId()))
                        .chucDanh("GIANG_VIEN")
                        .build());
            }
            if (gv != null) {
                List<PhanCong> phanCongList = phanCongService
                        .layPhanCongGiangVien(gv.getId(), hkHienTai.getId());
                model.addAttribute("phanCongList", phanCongList);
                KhoiLuongDto kl = khoiLuongService.tinhKhoiLuong(gv, hkHienTai.getId(), hkHienTai.getNamHoc());
                model.addAttribute("khoiLuong", kl);
                model.addAttribute("giangVien", gv);
            }
        }

        model.addAttribute("currentUser", currentUser);
        return "giangvien/dashboard";
    }

    @GetMapping("/khoiluong")
    @org.springframework.transaction.annotation.Transactional
    public String xemKhoiLuong(@RequestParam(required = false) Long hocKyId,
                                Model model, Authentication auth) {
        NguoiDung currentUser = getCurrentUser(auth);
        if (currentUser == null) return "redirect:/login";

        List<HocKy> hocKyList = hocKyRepository.findAllByOrderByNamHocDescTenHocKyAsc();
        model.addAttribute("hocKyList", hocKyList);

        HocKy hocKySelected = null;
        if (hocKyId != null) {
            hocKySelected = hocKyRepository.findById(hocKyId).orElse(null);
        } else {
            hocKySelected = hocKyRepository.findByTrangThai("DANG_MO").stream().findFirst()
                    .orElse(hocKyList.isEmpty() ? null : hocKyList.get(0));
        }

        if (hocKySelected != null) {
            model.addAttribute("hocKySelected", hocKySelected);
            GiangVien gv = giangVienRepository.findByNguoiDung_Id(currentUser.getId()).orElse(null);
            if (gv == null && "GIANG_VIEN".equals(currentUser.getVaiTro())) {
                // BUG-07: Chỉ tự tạo hồ sơ giảng viên cho tài khoản GIANG_VIEN
                gv = giangVienRepository.save(GiangVien.builder()
                        .nguoiDung(currentUser)
                        .maNhanVien("GV" + String.format("%03d", currentUser.getId()))
                        .chucDanh("GIANG_VIEN")
                        .build());
            }
            if (gv != null) {
                List<PhanCong> phanCongList = phanCongService
                        .layPhanCongGiangVien(gv.getId(), hocKySelected.getId());
                model.addAttribute("phanCongList", phanCongList);
                KhoiLuongDto kl = khoiLuongService.tinhKhoiLuong(
                    gv, hocKySelected.getId(), hocKySelected.getNamHoc());
                model.addAttribute("khoiLuong", kl);
                model.addAttribute("giangVien", gv);
            }
        }

        model.addAttribute("currentUser", currentUser);
        return "giangvien/khoiluong";
    }

    @GetMapping("/thongke")
    @org.springframework.transaction.annotation.Transactional
    public String thongKe(Model model, Authentication auth) {
        NguoiDung currentUser = getCurrentUser(auth);
        if (currentUser == null) return "redirect:/login";

        GiangVien gv = giangVienRepository.findByNguoiDung_Id(currentUser.getId()).orElse(null);
        if (gv == null && "GIANG_VIEN".equals(currentUser.getVaiTro())) {
            // BUG-07: Chỉ tự tạo hồ sơ giảng viên cho tài khoản GIANG_VIEN
            gv = giangVienRepository.save(GiangVien.builder()
                    .nguoiDung(currentUser)
                    .maNhanVien("GV" + String.format("%03d", currentUser.getId()))
                    .chucDanh("GIANG_VIEN")
                    .build());
        }
        if (gv == null) {
            // Không phải giảng viên → redirect dashboard chính
            return "redirect:/dashboard";
        }

        // Lấy tất cả các học kỳ sắp xếp theo thời gian tăng dần để vẽ biểu đồ diễn biến
        List<HocKy> allHocKy = hocKyRepository.findAllByOrderByNamHocAscTenHocKyAsc();
        List<java.util.Map<String, Object>> kyStats = new java.util.ArrayList<>();
        double tongGioAll = 0.0;
        int tongLopAll = 0;
        int soKyVuot = 0;
        int soKyDat = 0;
        int soKyThieu = 0;

        java.util.Map<String, Double> monHocHoursMap = new java.util.LinkedHashMap<>();
        java.util.Map<String, Integer> monHocClassesMap = new java.util.LinkedHashMap<>();

        for (HocKy hk : allHocKy) {
            KhoiLuongDto kl = khoiLuongService.tinhKhoiLuong(gv, hk.getId(), hk.getNamHoc());
            List<PhanCong> pcList = phanCongService.layPhanCongGiangVien(gv.getId(), hk.getId());

            java.util.Map<String, Object> item = new java.util.HashMap<>();
            item.put("hocKy", hk);
            item.put("khoiLuong", kl);
            item.put("soLop", pcList.size());
            kyStats.add(item);

            tongGioAll += kl.getTongGioChuan();
            tongLopAll += pcList.size();
            switch (kl.getTrangThaiKhoiLuong()) {
                case "VUOT" -> soKyVuot++;
                case "THIEU" -> soKyThieu++;
                default -> soKyDat++;
            }

            for (PhanCong pc : pcList) {
                String tenMon = pc.getLopHocPhan().getMonHoc().getTenMon();
                double gio = pc.getGioChuanSnapshot() != null ? pc.getGioChuanSnapshot() :
                        khoiLuongService.tinhGioChuan(pc.getLopHocPhan(), hk.getNamHoc());
                monHocHoursMap.put(tenMon, monHocHoursMap.getOrDefault(tenMon, 0.0) + gio);
                monHocClassesMap.put(tenMon, monHocClassesMap.getOrDefault(tenMon, 0) + 1);
            }
        }

        model.addAttribute("giangVien", gv);
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("kyStats", kyStats);
        model.addAttribute("tongGioAll", tongGioAll);
        model.addAttribute("tongLopAll", tongLopAll);
        model.addAttribute("soKyVuot", soKyVuot);
        model.addAttribute("soKyDat", soKyDat);
        model.addAttribute("soKyThieu", soKyThieu);
        model.addAttribute("monHocHoursMap", monHocHoursMap);
        model.addAttribute("monHocClassesMap", monHocClassesMap);

        return "giangvien/thongke";
    }
}
