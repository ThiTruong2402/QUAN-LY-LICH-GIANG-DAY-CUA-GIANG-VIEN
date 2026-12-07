package com.quanlygiaoduc.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "lop_hoc_phan")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LopHocPhan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_lop", nullable = false, unique = true, length = 30)
    private String maLop;

    @Column(name = "ten_lop", nullable = false, length = 200)
    private String tenLop;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mon_hoc_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private MonHoc monHoc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hoc_ky_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private HocKy hocKy;

    @Column(name = "si_so", nullable = false)
    @Builder.Default
    private Integer siSo = 30;

    // =====================================================
    // THÔNG TIN LỊCH HỌC (để kiểm tra trùng lịch)
    // =====================================================
    @Column(name = "phong", length = 30)
    private String phong;

    /**
     * 2=Thứ 2, 3=Thứ 3, ..., 7=Thứ 7, 8=Chủ nhật
     */
    @Column(name = "thu")
    private Integer thu;

    @Column(name = "tiet_bat_dau")
    private Integer tietBatDau;

    @Column(name = "tiet_ket_thuc")
    private Integer tietKetThuc;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "lopHocPhan", fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<PhanCong> phanCongList;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    /**
     * Trả về tên thứ (không kèm ngày, để tránh thay đổi mỗi ngày).
     * Dùng trong báo cáo, log, so sánh.
     */
    public String getTenThu() {
        if (thu == null) return "Chưa xếp";
        return switch (thu) {
            case 2 -> "Thứ 2";
            case 3 -> "Thứ 3";
            case 4 -> "Thứ 4";
            case 5 -> "Thứ 5";
            case 6 -> "Thứ 6";
            case 7 -> "Thứ 7";
            case 8 -> "Chủ nhật";
            default -> "Không xác định";
        };
    }

    /**
     * Trả về tên thứ kèm ngày thực tế của tuần hiện tại.
     * CHỈ dùng cho hiển thị UI, KHÔNG dùng trong báo cáo hay log.
     */
    public String getTenThuVoiNgay() {
        String baseThu = getTenThu();
        if (thu == null || thu < 2 || thu > 8) return baseThu;

        java.time.LocalDate today = java.time.LocalDate.now();
        int currentDayOfWeek = today.getDayOfWeek().getValue(); // 1=T2, 7=CN
        int mappedCurrentDay = (currentDayOfWeek == 7) ? 8 : currentDayOfWeek + 1; // Map về 2-8
        int daysDiff = thu - mappedCurrentDay;
        java.time.LocalDate targetDate = today.plusDays(daysDiff);
        String dateString = targetDate.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        return baseThu + " (" + dateString + ")";
    }

    public String getLichHocString() {
        if (thu == null) return "Chưa xếp lịch";
        return getTenThu() + " - Tiết " + tietBatDau + "-" + tietKetThuc
            + (phong != null ? " - Phòng " + phong : "");
    }
}
