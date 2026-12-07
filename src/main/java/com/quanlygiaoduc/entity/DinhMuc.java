package com.quanlygiaoduc.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "dinh_muc",
    uniqueConstraints = @UniqueConstraint(columnNames = {"chuc_danh", "nam_hoc"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DinhMuc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * GIANG_VIEN | GIANG_VIEN_CHINH | PGS | GS
     */
    @Column(name = "chuc_danh", nullable = false, length = 30)
    private String chucDanh;

    @Column(name = "nam_hoc", nullable = false, length = 20)
    private String namHoc;

    @Column(name = "gio_chuan_min", nullable = false)
    private Double gioChuanMin;

    @Column(name = "gio_chuan_max", nullable = false)
    private Double gioChuanMax;

    @Column(name = "gio_nckh_min")
    @Builder.Default
    private Double gioNckhMin = 0.0;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
