package com.quanlygiaoduc.repository;

import com.quanlygiaoduc.entity.PhanCong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PhanCongRepository extends JpaRepository<PhanCong, Long> {

    List<PhanCong> findByHocKy_Id(Long hocKyId);
    List<PhanCong> findByGiangVien_IdAndHocKy_Id(Long giangVienId, Long hocKyId);
    Optional<PhanCong> findByGiangVien_IdAndLopHocPhan_Id(Long giangVienId, Long lopHocPhanId);
    List<PhanCong> findAllByLopHocPhan_Id(Long lopHocPhanId);
    Optional<PhanCong> findByLopHocPhan_Id(Long lopHocPhanId);
    boolean existsByLopHocPhan_Id(Long lopHocPhanId);

    @Query("SELECT pc FROM PhanCong pc " +
           "JOIN FETCH pc.lopHocPhan lhp " +
           "JOIN FETCH lhp.monHoc " +
           "WHERE lhp.id = :lopHocPhanId AND pc.trangThai != 'DA_HUY'")
    List<PhanCong> findActiveByLopHocPhan_Id(@Param("lopHocPhanId") Long lopHocPhanId);

    @Query("SELECT pc FROM PhanCong pc " +
           "JOIN FETCH pc.lopHocPhan lhp " +
           "JOIN FETCH lhp.monHoc mon " +
           "WHERE mon.id = :monHocId AND pc.trangThai != 'DA_HUY'")
    List<PhanCong> findActiveByMonHoc_Id(@Param("monHocId") Long monHocId);
    boolean existsByGiangVien_IdAndLopHocPhan_Id(Long giangVienId, Long lopHocPhanId);

    /**
     * Kiểm tra phân công đang active (bỏ qua trạng thái DA_HUY).
     * Dùng để tránh phân công lại sau khi đã hủy.
     */
    boolean existsByGiangVien_IdAndLopHocPhan_IdAndTrangThaiNot(
            Long giangVienId, Long lopHocPhanId, String trangThai);

    @Query("SELECT COALESCE(SUM(pc.gioChuanSnapshot), 0) FROM PhanCong pc " +
           "WHERE pc.giangVien.id = :giangVienId AND pc.hocKy.id = :hocKyId " +
           "AND pc.trangThai != 'DA_HUY'")
    Double tinhTongGioChuan(@Param("giangVienId") Long giangVienId,
                            @Param("hocKyId") Long hocKyId);

    @Query("SELECT pc FROM PhanCong pc " +
           "JOIN FETCH pc.giangVien gv " +
           "JOIN FETCH gv.nguoiDung nd " +
           "JOIN FETCH nd.khoa k " +
           "JOIN FETCH pc.lopHocPhan lhp " +
           "JOIN FETCH lhp.monHoc " +
           "WHERE lhp.hocKy.id = :hocKyId " +
           "AND k.id = :khoaId " +
           "ORDER BY nd.hoTen, lhp.maLop")
    List<PhanCong> findByHocKyAndKhoa(@Param("hocKyId") Long hocKyId,
                                       @Param("khoaId") Long khoaId);

    @Query("SELECT pc FROM PhanCong pc " +
           "JOIN FETCH pc.lopHocPhan lhp " +
           "JOIN FETCH lhp.monHoc " +
           "WHERE pc.giangVien.id = :giangVienId AND pc.hocKy.id = :hocKyId " +
           "AND pc.trangThai != 'DA_HUY' ORDER BY lhp.maLop")
    List<PhanCong> findPhanCongCuaGiangVien(@Param("giangVienId") Long giangVienId,
                                             @Param("hocKyId") Long hocKyId);
}
