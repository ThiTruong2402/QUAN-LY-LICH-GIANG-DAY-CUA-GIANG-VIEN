package com.quanlygiaoduc.service;

import com.quanlygiaoduc.dto.KhoiLuongDto;
import com.quanlygiaoduc.entity.DinhMuc;
import com.quanlygiaoduc.entity.GiangVien;
import com.quanlygiaoduc.entity.HeSoQuyDoi;
import com.quanlygiaoduc.entity.LopHocPhan;
import com.quanlygiaoduc.entity.MonHoc;
import com.quanlygiaoduc.entity.NguoiDung;
import com.quanlygiaoduc.repository.DinhMucRepository;
import com.quanlygiaoduc.repository.GiangVienRepository;
import com.quanlygiaoduc.repository.HeSoQuyDoiRepository;
import com.quanlygiaoduc.repository.PhanCongRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KhoiLuongServiceTest {

    @Mock
    private PhanCongRepository phanCongRepository;

    @Mock
    private GiangVienRepository giangVienRepository;

    @Mock
    private HeSoQuyDoiRepository heSoQuyDoiRepository;

    @Mock
    private DinhMucRepository dinhMucRepository;

    @InjectMocks
    private KhoiLuongService khoiLuongService;

    private LopHocPhan lopHocPhan;
    private GiangVien giangVien;
    private MonHoc monHoc;

    @BeforeEach
    void setUp() {
        monHoc = MonHoc.builder()
                .id(1L)
                .maMon("LTJ")
                .tenMon("Lập trình Java")
                .soTiet(45)
                .soTinChi(3)
                .build();

        lopHocPhan = LopHocPhan.builder()
                .id(1L)
                .maLop("LTJ-01")
                .monHoc(monHoc)
                .siSo(40)
                .build();

        NguoiDung nguoiDung = NguoiDung.builder()
                .id(10L)
                .hoTen("TS. Nguyễn Văn A")
                .build();

        giangVien = GiangVien.builder()
                .id(1L)
                .nguoiDung(nguoiDung)
                .maNhanVien("GV001")
                .chucDanh("GIANG_VIEN")
                .build();
    }

    @Test
    @DisplayName("Kiểm tra tính giờ chuẩn: soTiet * heSoQuyDoi")
    void testTinhGioChuan() {
        HeSoQuyDoi heSo = HeSoQuyDoi.builder()
                .siSoTu(36)
                .siSoDen(60)
                .heSo(1.2)
                .namHoc("2024-2025")
                .build();

        when(heSoQuyDoiRepository.findHeSoPhuhop(40, "2024-2025"))
                .thenReturn(Optional.of(heSo));

        double gioChuan = khoiLuongService.tinhGioChuan(lopHocPhan, "2024-2025");

        // 45 tiết * 1.2 = 54.0 giờ
        assertEquals(54.0, gioChuan, 0.001);
        verify(heSoQuyDoiRepository).findHeSoPhuhop(40, "2024-2025");
    }

    @Test
    @DisplayName("Kiểm tra fallback hệ số mặc định 1.0 khi không tìm thấy cấu hình")
    void testTimHeSoQuyDoi_FallbackDefault() {
        when(heSoQuyDoiRepository.findHeSoPhuhop(anyInt(), anyString()))
                .thenReturn(Optional.empty());

        double heSo = khoiLuongService.timHeSoQuyDoi(50, "2024-2025");
        assertEquals(1.2, heSo);
    }

    @Test
    @DisplayName("Kiểm tra tính khối lượng DTO với giờ vượt định mức")
    void testTinhKhoiLuong_VuotDinhMuc() {
        DinhMuc dinhMuc = DinhMuc.builder()
                .chucDanh("GIANG_VIEN")
                .namHoc("2024-2025")
                .gioChuanMin(200.0)
                .gioChuanMax(500.0)
                .build();

        when(phanCongRepository.tinhTongGioChuan(1L, 2L)).thenReturn(550.0);
        when(dinhMucRepository.findByChucDanhAndNamHoc("GIANG_VIEN", "2024-2025"))
                .thenReturn(Optional.of(dinhMuc));
        when(phanCongRepository.findPhanCongCuaGiangVien(1L, 2L))
                .thenReturn(Collections.emptyList());

        KhoiLuongDto dto = khoiLuongService.tinhKhoiLuong(giangVien, 2L, "2024-2025");

        assertNotNull(dto);
        assertEquals(550.0, dto.getTongGioChuan());
        assertEquals(500.0, dto.getDinhMucMax());
        assertEquals(50.0, dto.getGioVuot()); // 550 - 500 = 50 giờ vượt
        assertEquals(0.0, dto.getGioThieu());
    }

    @Test
    @DisplayName("Kiểm tra tính khối lượng DTO khi còn thiếu giờ định mức")
    void testTinhKhoiLuong_ThieuGio() {
        DinhMuc dinhMuc = DinhMuc.builder()
                .chucDanh("GIANG_VIEN")
                .namHoc("2024-2025")
                .gioChuanMin(200.0)
                .gioChuanMax(500.0)
                .build();

        when(phanCongRepository.tinhTongGioChuan(1L, 2L)).thenReturn(120.0);
        when(dinhMucRepository.findByChucDanhAndNamHoc("GIANG_VIEN", "2024-2025"))
                .thenReturn(Optional.of(dinhMuc));
        when(phanCongRepository.findPhanCongCuaGiangVien(1L, 2L))
                .thenReturn(Collections.emptyList());

        KhoiLuongDto dto = khoiLuongService.tinhKhoiLuong(giangVien, 2L, "2024-2025");

        assertNotNull(dto);
        assertEquals(120.0, dto.getTongGioChuan());
        assertEquals(200.0, dto.getDinhMucMin());
        assertEquals(0.0, dto.getGioVuot());
        assertEquals(80.0, dto.getGioThieu()); // 200 - 120 = 80 giờ thiếu
    }
}
