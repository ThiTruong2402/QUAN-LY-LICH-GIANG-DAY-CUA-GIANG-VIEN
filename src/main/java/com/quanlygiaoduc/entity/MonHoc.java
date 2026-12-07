package com.quanlygiaoduc.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "mon_hoc")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MonHoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_mon", nullable = false, unique = true, length = 20)
    private String maMon;

    @Column(name = "ten_mon", nullable = false, length = 200)
    private String tenMon;

    @Column(name = "so_tiet", nullable = false)
    private Integer soTiet;

    @Column(name = "so_tin_chi", nullable = false)
    private Integer soTinChi;

    /**
     * Loại môn học – ảnh hưởng đến hệ số quy đổi giờ chuẩn (Thông tư 20):
     *   LY_THUYET : 1 tiết = 1,0 giờ chuẩn
     *   THUC_HANH : 1 tiết = 0,65 giờ chuẩn
     *   DO_AN     : tính theo khoán sinh viên
     */
    @Column(name = "loai_mon", nullable = false, length = 20)
    @Builder.Default
    private String loaiMon = "LY_THUYET";

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "khoa_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Khoa khoa;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "monHoc", fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<LopHocPhan> lopHocPhanList;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
