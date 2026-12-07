package com.quanlygiaoduc.service;

import com.quanlygiaoduc.dto.KiemTraResult;
import com.quanlygiaoduc.dto.PhanCongDto;
import com.quanlygiaoduc.entity.*;
import com.quanlygiaoduc.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PhanCongServiceTest {

    @Mock
    private PhanCongRepository phanCongRepository;

    @Mock
    private LopHocPhanRepository lopHocPhanRepository;

    @Mock
    private NguoiDungRepository nguoiDungRepository;

    @Mock
    private HocKyRepository hocKyRepository;

    @Mock
    private GiangVienRepository giangVienRepository;

    @Mock
    private LichSuPhanCongRepository lichSuRepository;

    @Mock
    private KhoiLuongService khoiLuongService;

    @Mock
    private DinhMucRepository dinhMucRepository;

    @InjectMocks
    private PhanCongService phanCongService;

    private NguoiDung nguoiDung;
    private GiangVien giangVien;
    private HocKy hocKy;
    private MonHoc monHoc;
    private LopHocPhan lopHocPhan;

    @BeforeEach
    void setUp() {
        nguoiDung = NguoiDung.builder()
                .id(1L)
                .username("gv.an")
                .hoTen("Lê Văn An")
                .vaiTro("GIANG_VIEN")
                .build();

        giangVien = GiangVien.builder()
                .id(10L)
                .nguoiDung(nguoiDung)
                .maNhanVien("GV001")
                .chucDanh("GIANG_VIEN")
                .build();

        hocKy = HocKy.builder()
                .id(100L)
                .tenHocKy("Học kỳ 2")
                .namHoc("2025-2026")
                .trangThai("DANG_MO")
                .build();

        monHoc = MonHoc.builder()
                .id(50L)
                .maMon("LTJ")
                .tenMon("Lập trình Java")
                .soTiet(45)
                .soTinChi(3)
                .build();

        lopHocPhan = LopHocPhan.builder()
                .id(500L)
                .maLop("LTJ-252-01")
                .tenLop("Lập trình Java - Nhóm 01")
                .monHoc(monHoc)
                .hocKy(hocKy)
                .siSo(45)
                .phong("A201")
                .thu(2)
                .tietBatDau(1)
                .tietKetThuc(3)
                .build();
    }

    @Test
    @DisplayName("Kiểm tra phân công khi không trùng lịch và chưa vượt định mức -> Hợp lệ")
    void kiemTraPhanCong_KhiHopLe() {
        when(giangVienRepository.findByNguoiDung_Id(1L)).thenReturn(Optional.of(giangVien));
        when(lopHocPhanRepository.findById(500L)).thenReturn(Optional.of(lopHocPhan));
        when(hocKyRepository.findById(100L)).thenReturn(Optional.of(hocKy));
        when(phanCongRepository.existsByGiangVien_IdAndLopHocPhan_IdAndTrangThaiNot(10L, 500L, "DA_HUY")).thenReturn(false);
        when(lopHocPhanRepository.findLopTrungLich(10L, 100L, 2, 1, 3)).thenReturn(Collections.emptyList());
        when(khoiLuongService.tinhGioChuanVaHeSo(any(), eq("2025-2026"))).thenReturn(new double[]{54.0, 1.2});
        when(khoiLuongService.tinhTongGioChuan(10L, 100L)).thenReturn(100.0);

        DinhMuc dinhMuc = DinhMuc.builder()
                .chucDanh("GIANG_VIEN")
                .namHoc("2025-2026")
                .gioChuanMin(110.0)
                .gioChuanMax(250.0)
                .build();
        when(dinhMucRepository.findByChucDanhAndNamHoc("GIANG_VIEN", "2025-2026"))
                .thenReturn(Optional.of(dinhMuc));

        KiemTraResult result = phanCongService.kiemTraPhanCong(1L, 500L, 100L);

        assertNotNull(result);
        assertFalse(result.isTrungLich());
        assertFalse(result.isVuotDinhMuc());
        assertTrue(result.isHopLe());
        assertEquals(54.0, result.getGioChuanSeTinh());
        assertEquals(154.0, result.getTongSauKhiThem());
    }

    @Test
    @DisplayName("Ràng buộc cứng: Kiểm tra phát hiện trùng lịch giảng dạy")
    void kiemTraPhanCong_KhiTrungLich() {
        when(giangVienRepository.findByNguoiDung_Id(1L)).thenReturn(Optional.of(giangVien));
        when(lopHocPhanRepository.findById(500L)).thenReturn(Optional.of(lopHocPhan));
        when(hocKyRepository.findById(100L)).thenReturn(Optional.of(hocKy));
        when(phanCongRepository.existsByGiangVien_IdAndLopHocPhan_IdAndTrangThaiNot(10L, 500L, "DA_HUY")).thenReturn(false);

        LopHocPhan lopTrung = LopHocPhan.builder()
                .id(501L)
                .maLop("CSDL-252-01")
                .thu(2)
                .tietBatDau(1)
                .tietKetThuc(3)
                .phong("B101")
                .build();
        when(lopHocPhanRepository.findLopTrungLich(10L, 100L, 2, 1, 3))
                .thenReturn(List.of(lopTrung));

        KiemTraResult result = phanCongService.kiemTraPhanCong(1L, 500L, 100L);

        assertNotNull(result);
        assertTrue(result.isTrungLich());
        assertFalse(result.isHopLe());
        assertTrue(result.getThongBaoTrungLich().contains("Trùng lịch"));
    }

    @Test
    @DisplayName("Ràng buộc mềm: Cảnh báo khi phân công làm vượt định mức giờ chuẩn")
    void kiemTraPhanCong_KhiVuotDinhMuc() {
        when(giangVienRepository.findByNguoiDung_Id(1L)).thenReturn(Optional.of(giangVien));
        when(lopHocPhanRepository.findById(500L)).thenReturn(Optional.of(lopHocPhan));
        when(hocKyRepository.findById(100L)).thenReturn(Optional.of(hocKy));
        when(phanCongRepository.existsByGiangVien_IdAndLopHocPhan_IdAndTrangThaiNot(10L, 500L, "DA_HUY")).thenReturn(false);
        when(lopHocPhanRepository.findLopTrungLich(10L, 100L, 2, 1, 3)).thenReturn(Collections.emptyList());
        when(khoiLuongService.tinhGioChuanVaHeSo(any(), eq("2025-2026"))).thenReturn(new double[]{54.0, 1.2});
        when(khoiLuongService.tinhTongGioChuan(10L, 100L)).thenReturn(250.0);

        DinhMuc dinhMuc = DinhMuc.builder()
                .chucDanh("GIANG_VIEN")
                .namHoc("2025-2026")
                .gioChuanMin(110.0)
                .gioChuanMax(250.0)
                .build();
        when(dinhMucRepository.findByChucDanhAndNamHoc("GIANG_VIEN", "2025-2026"))
                .thenReturn(Optional.of(dinhMuc));

        KiemTraResult result = phanCongService.kiemTraPhanCong(1L, 500L, 100L);

        assertNotNull(result);
        assertFalse(result.isTrungLich());
        assertTrue(result.isVuotDinhMuc());
        // 250 + 54 = 304h > 280h
        assertTrue(result.getThongBaoVuotDinhMuc().toLowerCase().contains("vượt định mức"));
    }

    @Test
    @DisplayName("Tạo phân công thành công lưu trữ snapshot hệ số và giờ chuẩn")
    void taoPhanCong_ThanhCong() {
        PhanCongDto dto = PhanCongDto.builder()
                .giangVienId(1L)
                .lopHocPhanId(500L)
                .hocKyId(100L)
                .ghiChu("Phân công chính thức")
                .build();

        when(giangVienRepository.findByNguoiDung_Id(1L)).thenReturn(Optional.of(giangVien));
        when(lopHocPhanRepository.findById(500L)).thenReturn(Optional.of(lopHocPhan));
        when(hocKyRepository.findById(100L)).thenReturn(Optional.of(hocKy));
        when(nguoiDungRepository.findById(99L)).thenReturn(Optional.of(nguoiDung));
        when(phanCongRepository.existsByGiangVien_IdAndLopHocPhan_IdAndTrangThaiNot(10L, 500L, "DA_HUY")).thenReturn(false);
        when(lopHocPhanRepository.findLopTrungLich(10L, 100L, 2, 1, 3)).thenReturn(Collections.emptyList());
        when(khoiLuongService.tinhGioChuanVaHeSo(any(), eq("2025-2026"))).thenReturn(new double[]{54.0, 1.2});
        when(khoiLuongService.tinhTongGioChuan(10L, 100L)).thenReturn(50.0);

        DinhMuc dinhMuc = DinhMuc.builder()
                .chucDanh("GIANG_VIEN")
                .namHoc("2025-2026")
                .gioChuanMin(110.0)
                .gioChuanMax(250.0)
                .build();
        when(dinhMucRepository.findByChucDanhAndNamHoc("GIANG_VIEN", "2025-2026"))
                .thenReturn(Optional.of(dinhMuc));

        when(phanCongRepository.save(any(PhanCong.class))).thenAnswer(invocation -> {
            PhanCong saved = invocation.getArgument(0);
            saved.setId(999L);
            return saved;
        });

        PhanCong pc = phanCongService.taoPhanCong(dto, 99L);

        assertNotNull(pc);
        assertEquals(54.0, pc.getGioChuanSnapshot());
        assertEquals(1.2, pc.getHeSoSnapshot());
        assertEquals("NHAP", pc.getTrangThai());
        verify(phanCongRepository, times(1)).save(any(PhanCong.class));
        verify(lichSuRepository, times(1)).save(any(LichSuPhanCong.class));
    }
}
