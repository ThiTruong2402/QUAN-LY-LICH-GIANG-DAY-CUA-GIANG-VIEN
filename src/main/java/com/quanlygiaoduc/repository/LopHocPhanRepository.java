package com.quanlygiaoduc.repository;

import com.quanlygiaoduc.entity.LopHocPhan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface LopHocPhanRepository extends JpaRepository<LopHocPhan, Long> {
    List<LopHocPhan> findByHocKyId(Long hocKyId);
    Optional<LopHocPhan> findByMaLop(String maLop);

    @Query("SELECT l FROM LopHocPhan l JOIN l.monHoc m WHERE m.khoa.id = :khoaId AND l.hocKy.id = :hocKyId ORDER BY l.thu ASC, l.tietBatDau ASC, m.tenMon ASC, l.maLop ASC")
    List<LopHocPhan> findByKhoaAndHocKy(@Param("khoaId") Long khoaId, @Param("hocKyId") Long hocKyId);

    /**
     * Tìm các lớp có cùng lịch học (trùng thứ và tiết) với giảng viên đã được phân công
     * - Dùng để kiểm tra trùng lịch
     */
    @Query("SELECT l FROM LopHocPhan l JOIN l.phanCongList pc " +
           "WHERE pc.giangVien.id = :giangVienId " +
           "AND l.hocKy.id = :hocKyId " +
           "AND l.thu = :thu " +
           "AND pc.trangThai != 'DA_HUY' " +
           "AND NOT (l.tietKetThuc < :tietBatDau OR l.tietBatDau > :tietKetThuc)")
    List<LopHocPhan> findLopTrungLich(@Param("giangVienId") Long giangVienId,
                                       @Param("hocKyId") Long hocKyId,
                                       @Param("thu") Integer thu,
                                       @Param("tietBatDau") Integer tietBatDau,
                                       @Param("tietKetThuc") Integer tietKetThuc);
}
