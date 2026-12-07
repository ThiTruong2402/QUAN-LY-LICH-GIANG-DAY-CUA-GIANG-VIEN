package com.quanlygiaoduc.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO cho khối lượng giảng dạy của một giảng viên trong một học kỳ
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KhoiLuongDto {
    private Long giangVienId;
    private String hoTen;
    private String maNhanVien;
    private String chucDanh;
    private String tenChucDanh;

    // Khối lượng
    private double tongGioChuan;
    private double dinhMucMin;
    private double dinhMucMax;
    private double gioVuot;    // > 0 nếu vượt định mức
    private double gioThieu;   // > 0 nếu chưa đủ định mức

    // NCKH
    private double gioNckhMin;
    private double gioNckhThucTe;

    // Số lớp đang dạy
    private int soLopDang;

    /**
     * Trạng thái khối lượng (theo Tiêu chí TT20 + NCKH):
     *   VUOT  : tongGio > dinhMucMax (ưu tiên kiểm tra trước)
     *   THIEU : tongGio < dinhMucMin HOẶC gioNckhThucTe < gioNckhMin
     *   DAT   : còn lại (min ≤ tongGio ≤ max VÀ NCKH đạt)
     *
     * Lưu ý: khi vừa VUOT vừa thiếu NCKH → ưu tiên hiển thị VUOT vì đó
     * là vấn đề chính cần xử lý về phân công, thiếu NCKH hiển thị riêng.
     */
    public String getTrangThaiKhoiLuong() {
        if (tongGioChuan > dinhMucMax) return "VUOT";
        if (tongGioChuan < dinhMucMin || gioNckhThucTe < gioNckhMin) return "THIEU";
        return "DAT";
    }

    /** Nhãn hiển thị thân thiện */
    public String getTenTrangThai() {
        return switch (getTrangThaiKhoiLuong()) {
            case "VUOT"  -> "↑ Thừa giờ" + (gioNckhThucTe < gioNckhMin ? " + Thiếu NCKH" : "");
            case "THIEU" -> (gioNckhThucTe < gioNckhMin && tongGioChuan >= dinhMucMin)
                              ? "↓ Thiếu NCKH"
                              : (gioNckhThucTe < gioNckhMin ? "↓ Thiếu giờ + NCKH" : "↓ Thiếu giờ dạy");
            default      -> "✓ Đủ giờ";
        };
    }

    public String getBadgeClass() {
        return switch (getTrangThaiKhoiLuong()) {
            case "VUOT"  -> "badge-danger";
            case "THIEU" -> "badge-warning";
            default      -> "badge-success";
        };
    }

    /** % hoàn thành so với định mức tối thiểu */
    public double getPhanTramHoanThanh() {
        if (dinhMucMin <= 0) return 0.0;
        return (tongGioChuan / dinhMucMin) * 100.0;
    }

    /** % hiển thị thanh tiến độ (cố giới 0–100%) */
    public double getPhanTramTienDoBar() {
        double pt = getPhanTramHoanThanh();
        return Math.min(100.0, Math.max(0.0, pt));
    }

    /** Đạt chuẩn: true nếu tongGio ≥ dinhMucMin và NCKH đạt */
    public boolean isDatChuan() {
        return tongGioChuan >= dinhMucMin && gioNckhThucTe >= gioNckhMin;
    }
}
