package com.quanlygiaoduc.repository;

import com.quanlygiaoduc.entity.MonHoc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MonHocRepository extends JpaRepository<MonHoc, Long> {
    List<MonHoc> findByKhoaId(Long khoaId);
    Optional<MonHoc> findByMaMon(String maMon);
    boolean existsByMaMon(String maMon);
}
