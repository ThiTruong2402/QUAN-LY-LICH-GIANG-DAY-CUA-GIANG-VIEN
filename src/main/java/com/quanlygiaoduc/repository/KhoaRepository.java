package com.quanlygiaoduc.repository;

import com.quanlygiaoduc.entity.Khoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface KhoaRepository extends JpaRepository<Khoa, Long> {
    Optional<Khoa> findByMaKhoa(String maKhoa);
    boolean existsByMaKhoa(String maKhoa);
}
