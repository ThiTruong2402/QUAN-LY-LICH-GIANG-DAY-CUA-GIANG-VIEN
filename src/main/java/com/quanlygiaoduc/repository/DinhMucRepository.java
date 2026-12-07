package com.quanlygiaoduc.repository;

import com.quanlygiaoduc.entity.DinhMuc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface DinhMucRepository extends JpaRepository<DinhMuc, Long> {
    Optional<DinhMuc> findByChucDanhAndNamHoc(String chucDanh, String namHoc);
    java.util.List<DinhMuc> findByNamHoc(String namHoc);
}
