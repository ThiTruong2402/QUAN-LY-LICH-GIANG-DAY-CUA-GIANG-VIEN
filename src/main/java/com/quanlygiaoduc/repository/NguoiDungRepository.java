package com.quanlygiaoduc.repository;

import com.quanlygiaoduc.entity.NguoiDung;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface NguoiDungRepository extends JpaRepository<NguoiDung, Long> {
    Optional<NguoiDung> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    List<NguoiDung> findByVaiTro(String vaiTro);
    List<NguoiDung> findByKhoaIdAndVaiTro(Long khoaId, String vaiTro);

    @Query("SELECT n FROM NguoiDung n WHERE n.vaiTro = 'GIANG_VIEN' AND n.khoa.id = :khoaId AND n.enabled = true ORDER BY n.hoTen")
    List<NguoiDung> findGiangVienByKhoa(@Param("khoaId") Long khoaId);
}
