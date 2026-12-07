package com.quanlygiaoduc.repository;

import com.quanlygiaoduc.entity.HocKy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface HocKyRepository extends JpaRepository<HocKy, Long> {
    List<HocKy> findAllByOrderByNamHocDescTenHocKyAsc();
    List<HocKy> findAllByOrderByNamHocAscTenHocKyAsc();
    List<HocKy> findByTrangThai(String trangThai);
    Optional<HocKy> findFirstByTrangThaiOrderByIdDesc(String trangThai);
}
