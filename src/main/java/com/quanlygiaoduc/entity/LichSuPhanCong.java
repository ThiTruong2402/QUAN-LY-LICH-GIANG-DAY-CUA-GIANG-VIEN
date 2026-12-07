package com.quanlygiaoduc.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "lich_su_phan_cong")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LichSuPhanCong {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "phan_cong_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private PhanCong phanCong;

    /**
     * TAO_MOI | DUYET | HUY | SUA
     */
    @Column(name = "hanh_dong", nullable = false, length = 50)
    private String hanhDong;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nguoi_thuc_hien_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private NguoiDung nguoiThucHien;

    @Column(name = "thoi_gian")
    private LocalDateTime thoiGian;

    @Column(name = "ghi_chu", columnDefinition = "TEXT")
    private String ghiChu;

    @PrePersist
    protected void onCreate() {
        if (thoiGian == null) thoiGian = LocalDateTime.now();
    }
}
