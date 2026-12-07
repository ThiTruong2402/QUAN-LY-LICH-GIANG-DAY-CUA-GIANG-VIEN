package com.quanlygiaoduc.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "giang_vien")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GiangVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "nguoi_dung_id", nullable = false, unique = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private NguoiDung nguoiDung;

    @Column(name = "ma_nhan_vien", unique = true, length = 20)
    private String maNhanVien;

    /**
     * GIANG_VIEN | GIANG_VIEN_CHINH | PGS | GS
     */
    @Column(name = "chuc_danh", nullable = false, length = 30)
    @Builder.Default
    private String chucDanh = "GIANG_VIEN";

    @Column(name = "so_dien_thoai", length = 15)
    private String soDienThoai;

    @Column(name = "gio_nckh_thuc_te")
    @Builder.Default
    private Double gioNckhThucTe = 0.0;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "giangVien", fetch = FetchType.LAZY)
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

    // Convenience methods
    public String getHoTen() {
        return nguoiDung != null ? nguoiDung.getHoTen() : "";
    }

    public Long getNguoiDungId() {
        return nguoiDung != null ? nguoiDung.getId() : null;
    }

    public String getEmail() {
        return nguoiDung != null ? nguoiDung.getEmail() : "";
    }

    public String getTenChucDanh() {
        return switch (chucDanh) {
            case "GIANG_VIEN" -> "Giảng viên";
            case "GIANG_VIEN_CHINH" -> "Giảng viên chính";
            case "PGS" -> "Phó giáo sư";
            case "GS" -> "Giáo sư";
            default -> chucDanh;
        };
    }
}
