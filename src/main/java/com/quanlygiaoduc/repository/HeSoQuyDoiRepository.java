package com.quanlygiaoduc.repository;

import com.quanlygiaoduc.entity.HeSoQuyDoi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface HeSoQuyDoiRepository extends JpaRepository<HeSoQuyDoi, Long> {

    java.util.List<HeSoQuyDoi> findByNamHoc(String namHoc);

    /**
     * Tìm hệ số quy đổi phù hợp với sĩ số và năm học
     */
    @Query("SELECT h FROM HeSoQuyDoi h WHERE h.namHoc = :namHoc " +
           "AND h.siSoTu <= :siSo " +
           "AND (h.siSoDen IS NULL OR h.siSoDen >= :siSo) " +
           "ORDER BY h.siSoTu DESC")
    Optional<HeSoQuyDoi> findHeSoPhuhop(@Param("siSo") int siSo, @Param("namHoc") String namHoc);
}
