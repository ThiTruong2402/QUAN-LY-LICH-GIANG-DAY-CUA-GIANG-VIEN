package com.quanlygiaoduc.controller;

import com.quanlygiaoduc.dto.KiemTraResult;
import com.quanlygiaoduc.service.KhoiLuongService;
import com.quanlygiaoduc.service.PhanCongService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST API Controller cho AJAX calls từ Thymeleaf
 * - Kiểm tra ràng buộc real-time
 * - Tính khối lượng trước khi phân công
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    private final PhanCongService phanCongService;
    private final KhoiLuongService khoiLuongService;
    private final com.quanlygiaoduc.repository.GiangVienRepository giangVienRepository;

    /**
     * AJAX: Kiểm tra ràng buộc cứng/mềm trước khi phân công
     * Trả về KiemTraResult để UI hiển thị cảnh báo real-time
     */
    @GetMapping("/phancong/kiem-tra")
    @PreAuthorize("hasAnyRole('ADMIN', 'TRUONG_KHOA')")
    public ResponseEntity<KiemTraResult> kiemTraPhanCong(
            @RequestParam Long giangVienId,
            @RequestParam Long lopHocPhanId,
            @RequestParam Long hocKyId) {
        try {
            KiemTraResult result = phanCongService.kiemTraPhanCong(giangVienId, lopHocPhanId, hocKyId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                KiemTraResult.builder()
                    .trungLich(true)
                    .thongBaoTrungLich("Lỗi kiểm tra: " + e.getMessage())
                    .build());
        }
    }

    /**
     * AJAX: Lấy tổng giờ chuẩn hiện tại của giảng viên trong học kỳ.
     * @param nguoiDungId ID của bảng nguoi_dung (không phải giang_vien.id)
     * @param hocKyId     ID học kỳ
     */
    @GetMapping("/khoiluong/tong-gio")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Map<String, Object>> getTongGioChuan(
            @RequestParam Long nguoiDungId,
            @RequestParam Long hocKyId) {
        // BUG-14: Làm rõ contract: param là NguoiDung.id, không fallback sang GiangVien.id
        com.quanlygiaoduc.entity.GiangVien gv =
                giangVienRepository.findByNguoiDung_Id(nguoiDungId).orElse(null);
        double tongGio = 0.0;
        if (gv != null) {
            tongGio = khoiLuongService.tinhTongGioChuan(gv.getId(), hocKyId);
        }
        return ResponseEntity.ok(Map.of(
            "nguoiDungId", nguoiDungId,
            "hocKyId", hocKyId,
            "tongGioChuan", tongGio
        ));
    }
}
