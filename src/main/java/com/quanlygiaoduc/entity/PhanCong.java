package com.quanlygiaoduc.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "phan_cong")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhanCong {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "giang_vien_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private GiangVien giangVien;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lop_hoc_phan_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private LopHocPhan lopHocPhan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hoc_ky_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private HocKy hocKy;

    @Column(name = "ngay_phan_cong")
    private LocalDateTime ngayPhanCong;

    // =====================================================
    // SNAPSHOT - Lưu giá trị tại thời điểm phân công
    // để tránh thay đổi hệ số làm sai số liệu cũ
    // =====================================================
    @Column(name = "gio_chuan_snapshot")
    private Double gioChuanSnapshot;

    @Column(name = "he_so_snapshot")
    private Double heSoSnapshot;

    /**
     * NHAP | DA_DUYET | DA_HUY
     */
    @Column(name = "trang_thai", nullable = false, length = 20)
    @Builder.Default
    private String trangThai = "NHAP";

    @Column(name = "ghi_chu", columnDefinition = "TEXT")
    private String ghiChu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nguoi_duyet_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private NguoiDung nguoiDuyet;

    @Column(name = "ngay_duyet")
    private LocalDateTime ngayDuyet;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "phanCong", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<LichSuPhanCong> lichSuList;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (ngayPhanCong == null) ngayPhanCong = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public String getTenTrangThai() {
        return switch (trangThai) {
            case "NHAP" -> "Nháp";
            case "DA_DUYET" -> "Đã duyệt";
            case "DA_HUY" -> "Đã hủy";
            default -> trangThai;
        };
    }

    public boolean isNhap() { return "NHAP".equals(trangThai); }
    public boolean isDaDuyet() { return "DA_DUYET".equals(trangThai); }
    public boolean isDaHuy() { return "DA_HUY".equals(trangThai); }
}
