package com.quanlygiaoduc.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "he_so_quy_doi")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HeSoQuyDoi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "si_so_tu", nullable = false)
    private Integer siSoTu;

    @Column(name = "si_so_den")
    private Integer siSoDen; // NULL = không giới hạn

    @Column(name = "he_so", nullable = false)
    @Builder.Default
    private Double heSo = 1.0;

    @Column(name = "nam_hoc", nullable = false, length = 20)
    private String namHoc;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
