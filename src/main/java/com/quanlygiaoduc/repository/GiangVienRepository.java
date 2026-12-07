package com.quanlygiaoduc.repository;

import com.quanlygiaoduc.entity.GiangVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface GiangVienRepository extends JpaRepository<GiangVien, Long> {
    @Query("SELECT g FROM GiangVien g JOIN FETCH g.nguoiDung WHERE g.nguoiDung.id = :nguoiDungId")
    Optional<GiangVien> findByNguoiDung_Id(@Param("nguoiDungId") Long nguoiDungId);
    Optional<GiangVien> findByMaNhanVien(String maNhanVien);

    @Query("SELECT g FROM GiangVien g JOIN FETCH g.nguoiDung n WHERE n.khoa.id = :khoaId AND n.enabled = true ORDER BY n.hoTen")
    List<GiangVien> findByKhoaId(@Param("khoaId") Long khoaId);
}
