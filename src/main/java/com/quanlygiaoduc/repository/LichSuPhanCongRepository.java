package com.quanlygiaoduc.repository;

import com.quanlygiaoduc.entity.LichSuPhanCong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LichSuPhanCongRepository extends JpaRepository<LichSuPhanCong, Long> {
    List<LichSuPhanCong> findByPhanCongIdOrderByThoiGianDesc(Long phanCongId);
}
