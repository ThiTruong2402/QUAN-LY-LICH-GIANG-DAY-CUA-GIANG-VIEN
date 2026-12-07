package com.quanlygiaoduc.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO tạo/cập nhật phân công
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhanCongDto {

    @NotNull(message = "Vui lòng chọn giảng viên")
    private Long giangVienId;

    @NotNull(message = "Vui lòng chọn lớp học phần")
    private Long lopHocPhanId;

    @NotNull(message = "Vui lòng chọn học kỳ")
    private Long hocKyId;

    private String ghiChu;

    /**
     * true = Trưởng khoa xác nhận phân công dù vượt định mức
     */
    @Builder.Default
    private boolean xacNhanVuotDinhMuc = false;
}
