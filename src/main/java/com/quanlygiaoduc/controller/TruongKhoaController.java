package com.quanlygiaoduc.controller;

import com.quanlygiaoduc.dto.KhoiLuongDto;
import com.quanlygiaoduc.dto.PhanCongDto;
import com.quanlygiaoduc.entity.*;
import com.quanlygiaoduc.repository.*;
import com.quanlygiaoduc.service.BaoCaoService;
import com.quanlygiaoduc.service.KhoiLuongService;
import com.quanlygiaoduc.service.PhanCongService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Trưởng khoa Controller
 * - Dashboard thống kê khối lượng
 * - Bảng ma trận phân công (AJAX-based)
 * - Duyệt / hủy phân công
 * - Xuất báo cáo Excel
 */
@Controller
@RequestMapping("/truongkhoa")
@PreAuthorize("hasAnyRole('TRUONG_KHOA', 'ADMIN')")
@RequiredArgsConstructor
@org.springframework.transaction.annotation.Transactional(readOnly = true)
public class TruongKhoaController {

    private final PhanCongService phanCongService;
    private final KhoiLuongService khoiLuongService;
    private final BaoCaoService baoCaoService;
    private final HocKyRepository hocKyRepository;
    private final LopHocPhanRepository lopHocPhanRepository;
    private final NguoiDungRepository nguoiDungRepository;
    private final GiangVienRepository giangVienRepository;
    private final MonHocRepository monHocRepository;
    private final PhanCongRepository phanCongRepository;

    private NguoiDung getCurrentUser(Authentication auth) {
        return nguoiDungRepository.findByUsername(auth.getName()).orElseThrow();
    }

    // ============================================================
    // DASHBOARD
    // ============================================================
    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication auth) {
        NguoiDung currentUser = getCurrentUser(auth);
        Long khoaId = currentUser.getKhoa() != null ? currentUser.getKhoa().getId() : null;

        // Học kỳ đang mở
        List<HocKy> hocKyDangMo = hocKyRepository.findByTrangThai("DANG_MO");
        model.addAttribute("hocKyDangMo", hocKyDangMo);

        if (!hocKyDangMo.isEmpty() && khoaId != null) {
            HocKy hocKy = hocKyDangMo.get(0);
            List<KhoiLuongDto> khoiLuongList = khoiLuongService.tinhKhoiLuongKhoa(
                khoaId, hocKy.getId(), hocKy.getNamHoc());
            model.addAttribute("khoiLuongList", khoiLuongList);
            model.addAttribute("hocKyHienTai", hocKy);

            long soGvVuot = khoiLuongList.stream().filter(k -> "VUOT".equals(k.getTrangThaiKhoiLuong())).count();
            long soGvThieu = khoiLuongList.stream().filter(k -> "THIEU".equals(k.getTrangThaiKhoiLuong())).count();
            long soGvDat = khoiLuongList.stream().filter(k -> "DAT".equals(k.getTrangThaiKhoiLuong())).count();
            double tongGioChuanKhoa = khoiLuongList.stream().mapToDouble(k -> k.getTongGioChuan()).sum();
            model.addAttribute("soGvVuot", soGvVuot);
            model.addAttribute("soGvThieu", soGvThieu);
            model.addAttribute("soGvDat", soGvDat);
            model.addAttribute("tongGioChuanKhoa", tongGioChuanKhoa);
        }

        model.addAttribute("currentUser", currentUser);
        return "truongkhoa/dashboard";
    }

    // ============================================================
    // DANH SÁCH PHÂN CÔNG
    // ============================================================
    @GetMapping("/phancong")
    public String danhSachPhanCong(@RequestParam(required = false) Long hocKyId,
                                    Model model, Authentication auth) {
        NguoiDung currentUser = getCurrentUser(auth);
        Long khoaId = currentUser.getKhoa() != null ? currentUser.getKhoa().getId() : null;

        List<HocKy> hocKyList = hocKyRepository.findAllByOrderByNamHocDescTenHocKyAsc();
        model.addAttribute("hocKyList", hocKyList);

        HocKy hocKySelected = null;
        if (hocKyId != null) {
            hocKySelected = hocKyRepository.findById(hocKyId).orElse(null);
        } else if (!hocKyList.isEmpty()) {
            hocKySelected = hocKyList.get(0);
        }

        if (hocKySelected != null && khoaId != null) {
            List<PhanCong> phanCongList = phanCongService.layDanhSachPhancong(hocKySelected.getId(), khoaId);
            model.addAttribute("phanCongList", phanCongList);
            model.addAttribute("hocKySelected", hocKySelected);
        }

        model.addAttribute("currentUser", currentUser);
        return "truongkhoa/phancong/list";
    }

    // ============================================================
    // BẢNG MA TRẬN PHÂN CÔNG (real-time AJAX)
    // ============================================================
    @GetMapping("/phancong/matrix")
    public String matrixPhanCong(@RequestParam(required = false) Long hocKyId,
                                  Model model, Authentication auth) {
        NguoiDung currentUser = getCurrentUser(auth);
        Long khoaId = currentUser.getKhoa() != null ? currentUser.getKhoa().getId() : null;

        List<HocKy> hocKyList = hocKyRepository.findAllByOrderByNamHocDescTenHocKyAsc();
        model.addAttribute("hocKyList", hocKyList);

        HocKy hocKySelected = null;
        if (hocKyId != null) {
            hocKySelected = hocKyRepository.findById(hocKyId).orElse(null);
        } else {
            hocKySelected = hocKyRepository.findByTrangThai("DANG_MO")
                    .stream().findFirst().orElse(hocKyList.isEmpty() ? null : hocKyList.get(0));
        }

        if (hocKySelected != null && khoaId != null) {
            List<LopHocPhan> lopList = lopHocPhanRepository.findByKhoaAndHocKy(khoaId, hocKySelected.getId());
            List<GiangVien> giangVienList = giangVienRepository.findByKhoaId(khoaId);
            List<PhanCong> phanCongList = phanCongRepository.findByHocKyAndKhoa(hocKySelected.getId(), khoaId);

            model.addAttribute("lopList", lopList);
            model.addAttribute("giangVienList", giangVienList);
            model.addAttribute("phanCongList", phanCongList);
            model.addAttribute("hocKySelected", hocKySelected);
            model.addAttribute("phanCongDto", new PhanCongDto());
        }

        model.addAttribute("currentUser", currentUser);
        return "truongkhoa/phancong/matrix";
    }

    // ============================================================
    // TẠO PHÂN CÔNG (submit từ bảng matrix)
    // ============================================================
    @PostMapping("/phancong/tao")
    @org.springframework.transaction.annotation.Transactional
    public String taoPhanCong(@ModelAttribute PhanCongDto dto,
                               Authentication auth,
                               RedirectAttributes ra) {
        NguoiDung currentUser = getCurrentUser(auth);
        try {
            phanCongService.taoPhanCong(dto, currentUser.getId());
            ra.addFlashAttribute("success", "Phân công thành công!");
        } catch (RuntimeException e) {
            String msg = e.getMessage();
            if (msg != null && msg.startsWith("VUOT_DINH_MUC:")) {
                // Vượt định mức → redirect với flag để UI hiển thị confirm dialog
                ra.addFlashAttribute("vuotDinhMuc", true);
                ra.addFlashAttribute("thongBaoVuot", msg.replace("VUOT_DINH_MUC: ", ""));
                ra.addFlashAttribute("pendingDto", dto);
            } else {
                ra.addFlashAttribute("error", msg != null ? msg.replace("TRUNG_LICH: ", "❌ ") : "Lỗi không xác định");
            }
        }
        return "redirect:/truongkhoa/phancong/matrix?hocKyId=" + dto.getHocKyId();
    }

    // ============================================================
    // DUYỆT PHÂN CÔNG
    // ============================================================
    @PostMapping("/phancong/{id}/duyet")
    @org.springframework.transaction.annotation.Transactional
    public String duyetPhanCong(@PathVariable Long id,
                                 @RequestParam(required = false) Long hocKyId,
                                 Authentication auth,
                                 RedirectAttributes ra) {
        NguoiDung currentUser = getCurrentUser(auth);
        try {
            phanCongService.duyetPhanCong(id, currentUser.getId());
            ra.addFlashAttribute("success", "Duyệt phân công thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi duyệt: " + e.getMessage());
        }
        return "redirect:/truongkhoa/phancong" + (hocKyId != null ? "?hocKyId=" + hocKyId : "");
    }

    // ============================================================
    // HỦY PHÂN CÔNG
    // ============================================================
    @PostMapping("/phancong/{id}/huy")
    @org.springframework.transaction.annotation.Transactional
    public String huyPhanCong(@PathVariable Long id,
                               @RequestParam(required = false) String lyDo,
                               @RequestParam(required = false) Long hocKyId,
                               Authentication auth,
                               RedirectAttributes ra) {
        NguoiDung currentUser = getCurrentUser(auth);
        try {
            phanCongService.huyPhanCong(id, currentUser.getId(), lyDo);
            ra.addFlashAttribute("success", "Hủy phân công thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi hủy: " + e.getMessage());
        }
        return "redirect:/truongkhoa/phancong" + (hocKyId != null ? "?hocKyId=" + hocKyId : "");
    }

    // ============================================================
    // QUẢN LÝ LỚP HỌC PHẦN
    // ============================================================
    @GetMapping("/lophocphan")
    public String danhSachLopHocPhan(@RequestParam(required = false) Long hocKyId,
                                      Model model, Authentication auth,
                                      RedirectAttributes ra) {
        NguoiDung currentUser = getCurrentUser(auth);
        Long khoaId = currentUser.getKhoa() != null ? currentUser.getKhoa().getId() : null;
        // BUG-13: Không dùng hardcode khoaId=1L nữa. Nếu chưa gán khoa → báo lỗi
        if (khoaId == null) {
            ra.addFlashAttribute("error", "Tài khoản của bạn chưa được gán khoa. Vui lòng liên hệ Admin!");
            return "redirect:/truongkhoa/dashboard";
        }

        List<HocKy> hocKyList = hocKyRepository.findAllByOrderByNamHocDescTenHocKyAsc();
        model.addAttribute("hocKyList", hocKyList);
        model.addAttribute("monHocList", monHocRepository.findByKhoaId(khoaId));

        HocKy hocKySelected = null;
        if (hocKyId != null) {
            hocKySelected = hocKyRepository.findById(hocKyId).orElse(null);
        } else {
            hocKySelected = hocKyRepository.findByTrangThai("DANG_MO")
                    .stream().findFirst().orElse(hocKyList.isEmpty() ? null : hocKyList.get(0));
        }

        if (hocKySelected != null) {
            model.addAttribute("lopList", lopHocPhanRepository.findByKhoaAndHocKy(khoaId, hocKySelected.getId()));
            model.addAttribute("hocKySelected", hocKySelected);
        }

        model.addAttribute("lop", new LopHocPhan());
        model.addAttribute("currentUser", currentUser);
        return "truongkhoa/lophocphan/list";
    }

    @PostMapping("/lophocphan/luu")
    @org.springframework.transaction.annotation.Transactional
    public String luuLopHocPhan(@ModelAttribute LopHocPhan lop,
                                 @RequestParam Long monHocId,
                                 @RequestParam Long hocKyId,
                                 RedirectAttributes ra) {
        try {
            MonHoc monHoc = monHocRepository.findById(monHocId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy môn học"));
            HocKy hocKy = hocKyRepository.findById(hocKyId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy học kỳ"));
            lop.setMonHoc(monHoc);
            lop.setHocKy(hocKy);
            LopHocPhan saved = lopHocPhanRepository.save(lop);

            // Đồng bộ lại snapshot giờ chuẩn cho giảng viên đang dạy lớp này
            // (khi sĩ số hoặc thông tin lớp thay đổi làm K_siSo thay đổi)
            if (saved.getId() != null) {
                phanCongService.capNhatSnapshotTheoLop(saved.getId());
            }
            ra.addFlashAttribute("success", "Lưu lớp học phần thành công! Giờ chuẩn đã được cập nhật.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/truongkhoa/lophocphan?hocKyId=" + hocKyId;
    }

    @GetMapping("/lophocphan/xoa/{id}")
    @org.springframework.transaction.annotation.Transactional
    public String xoaLopHocPhan(@PathVariable Long id,
                                 @RequestParam(required = false) Long hocKyId,
                                 RedirectAttributes ra) {
        try {
            lopHocPhanRepository.deleteById(id);
            ra.addFlashAttribute("success", "Xóa lớp học phần thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Không thể xóa lớp học phần đã có phân công!");
        }
        return "redirect:/truongkhoa/lophocphan" + (hocKyId != null ? "?hocKyId=" + hocKyId : "");
    }

    // ============================================================
    // XUẤT BÁO CÁO EXCEL & TRANG BÁO CÁO
    // ============================================================
    @GetMapping("/baocao/excel")
    public ResponseEntity<byte[]> xuatExcel(@RequestParam Long hocKyId,
                                              Authentication auth) {
        NguoiDung currentUser = getCurrentUser(auth);
        Long khoaId = currentUser.getKhoa() != null ? currentUser.getKhoa().getId() : null;
        // BUG-13: Không dùng hardcode khoaId=1L
        if (khoaId == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            byte[] data = baoCaoService.xuatExcelKhoiLuong(hocKyId, khoaId);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"bao-cao-khoi-luong.xlsx\"")
                    .contentType(MediaType.parseMediaType(
                            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                    .body(data);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/baocao")
    public String trangBaoCao(@RequestParam(required = false) Long hocKyId,
                              Model model, Authentication auth) {
        NguoiDung currentUser = getCurrentUser(auth);
        Long khoaId = currentUser.getKhoa() != null ? currentUser.getKhoa().getId() : null;
        // BUG-13: Không dùng hardcode khoaId=1L
        if (khoaId == null) {
            model.addAttribute("error", "Tài khoản của bạn chưa được gán khoa. Vui lòng liên hệ Admin!");
            model.addAttribute("currentUser", currentUser);
            model.addAttribute("hocKyList", hocKyRepository.findAllByOrderByNamHocDescTenHocKyAsc());
            return "truongkhoa/baocao/export";
        }

        List<HocKy> hocKyList = hocKyRepository.findAllByOrderByNamHocDescTenHocKyAsc();
        model.addAttribute("hocKyList", hocKyList);

        HocKy hocKySelected = null;
        if (hocKyId != null) {
            hocKySelected = hocKyRepository.findById(hocKyId).orElse(null);
        } else {
            hocKySelected = hocKyRepository.findByTrangThai("DANG_MO")
                    .stream().findFirst().orElse(hocKyList.isEmpty() ? null : hocKyList.get(0));
        }

        if (hocKySelected != null) {
            List<KhoiLuongDto> khoiLuongList = khoiLuongService.tinhKhoiLuongKhoa(
                    khoaId, hocKySelected.getId(), hocKySelected.getNamHoc());
            model.addAttribute("khoiLuongList", khoiLuongList);
            model.addAttribute("hocKySelected", hocKySelected);

            double tongGioKhoa = khoiLuongList.stream().mapToDouble(k -> k.getTongGioChuan()).sum();
            long soGvVuot = khoiLuongList.stream().filter(k -> "VUOT".equals(k.getTrangThaiKhoiLuong())).count();
            long soGvThieu = khoiLuongList.stream().filter(k -> "THIEU".equals(k.getTrangThaiKhoiLuong())).count();
            long soGvDat = khoiLuongList.stream().filter(k -> "DAT".equals(k.getTrangThaiKhoiLuong())).count();

            model.addAttribute("tongGioKhoa", tongGioKhoa);
            model.addAttribute("soGvVuot", soGvVuot);
            model.addAttribute("soGvThieu", soGvThieu);
            model.addAttribute("soGvDat", soGvDat);
            model.addAttribute("gioTrungBinh", khoiLuongList.isEmpty() ? 0.0 : tongGioKhoa / khoiLuongList.size());
        }

        model.addAttribute("currentUser", currentUser);
        return "truongkhoa/baocao/export";
    }
}
