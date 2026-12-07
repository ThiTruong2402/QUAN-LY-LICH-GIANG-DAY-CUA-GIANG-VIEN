package com.quanlygiaoduc.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Kết quả kiểm tra ràng buộc khi phân công
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KiemTraResult {

    // =======================================
    // RÀNG BUỘC CỨNG: trùng lịch → phải chặn
    // =======================================
    @Builder.Default
    private boolean trungLich = false;
    private String thongBaoTrungLich;

    // =======================================
    // RÀNG BUỘC MỀM: vượt định mức → cảnh báo
    // =======================================
    @Builder.Default
    private boolean vuotDinhMuc = false;
    private double tongGioChuanHienTai;
    private double gioChuanSeThem;
    private double tongSauKhiThem;
    private double dinhMucMax;
    private double gioVuot;
    private String thongBaoVuotDinhMuc;

    // Giờ chuẩn sẽ được tính cho lớp này
    private double gioChuanSeTinh;
    private double heSoApDung;

    public boolean isHopLe() {
        return !trungLich; // Chỉ chặn khi trùng lịch
    }

    public boolean canConfirm() {
        return !trungLich; // Vượt định mức vẫn cho confirm
    }
}
