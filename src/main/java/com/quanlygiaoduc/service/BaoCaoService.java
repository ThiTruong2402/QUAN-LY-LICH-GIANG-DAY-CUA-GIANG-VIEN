package com.quanlygiaoduc.service;

import com.quanlygiaoduc.entity.*;
import com.quanlygiaoduc.repository.*;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

/**
 * Service xuất báo cáo Excel/PDF khối lượng giảng dạy
 */
@Service
@RequiredArgsConstructor
public class BaoCaoService {

    private final PhanCongRepository phanCongRepository;
    private final HocKyRepository hocKyRepository;
    private final KhoaRepository khoaRepository;

    /**
     * Xuất báo cáo khối lượng giảng dạy theo học kỳ và khoa ra file Excel
     */
    @Transactional(readOnly = true)
    public byte[] xuatExcelKhoiLuong(Long hocKyId, Long khoaId) throws IOException {
        HocKy hocKy = hocKyRepository.findById(hocKyId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy học kỳ"));
        Khoa khoa = khoaRepository.findById(khoaId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khoa"));

        List<PhanCong> phanCongList = phanCongRepository.findByHocKyAndKhoa(hocKyId, khoaId);

        try (XSSFWorkbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Khối lượng giảng dạy");

            // === Styles ===
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 13);
            headerStyle.setFont(headerFont);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);

            CellStyle titleStyle = workbook.createCellStyle();
            Font titleFont = workbook.createFont();
            titleFont.setBold(true);
            titleFont.setFontHeightInPoints((short) 14);
            titleStyle.setFont(titleFont);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);

            CellStyle dataStyle = workbook.createCellStyle();
            dataStyle.setBorderBottom(BorderStyle.THIN);
            dataStyle.setBorderTop(BorderStyle.THIN);
            dataStyle.setBorderLeft(BorderStyle.THIN);
            dataStyle.setBorderRight(BorderStyle.THIN);

            CellStyle numberStyle = workbook.createCellStyle();
            numberStyle.cloneStyleFrom(dataStyle);
            numberStyle.setAlignment(HorizontalAlignment.CENTER);

            // === Tiêu đề ===
            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("BÁO CÁO KHỐI LƯỢNG GIẢNG DẠY");
            titleCell.setCellStyle(titleStyle);
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 8));

            Row subTitleRow = sheet.createRow(1);
            Cell subCell = subTitleRow.createCell(0);
            subCell.setCellValue("Khoa: " + khoa.getTenKhoa() + "   |   " + hocKy.getTenDayDu());
            sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 8));

            // === Header ===
            Row headerRow = sheet.createRow(3);
            String[] headers = {"STT", "Mã GV", "Họ và tên", "Chức danh",
                                 "Lớp học phần", "Môn học", "Sĩ số", "Hệ số", "Giờ chuẩn"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // === Dữ liệu ===
            int rowNum = 4;
            int stt = 1;
            for (PhanCong pc : phanCongList) {
                Row row = sheet.createRow(rowNum++);
                GiangVien gv = pc.getGiangVien();
                LopHocPhan lop = pc.getLopHocPhan();
                NguoiDung nd = gv != null ? gv.getNguoiDung() : null;

                createDataCell(row, 0, String.valueOf(stt++), dataStyle);
                createDataCell(row, 1, gv != null ? gv.getMaNhanVien() : "", dataStyle);
                createDataCell(row, 2, nd != null ? nd.getHoTen() : "", dataStyle);
                createDataCell(row, 3, gv != null ? gv.getTenChucDanh() : "", dataStyle);
                createDataCell(row, 4, lop.getMaLop(), dataStyle);
                createDataCell(row, 5, lop.getMonHoc().getTenMon(), dataStyle);
                createDataCell(row, 6, String.valueOf(lop.getSiSo()), numberStyle);
                createDataCell(row, 7, String.format("%.2f", pc.getHeSoSnapshot() != null ? pc.getHeSoSnapshot() : 1.0), numberStyle);
                createDataCell(row, 8, String.format("%.1f", pc.getGioChuanSnapshot() != null ? pc.getGioChuanSnapshot() : 0.0), numberStyle);
            }

            // Auto-size columns
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            workbook.write(out);
            return out.toByteArray();
        }
    }

    private void createDataCell(Row row, int col, String value, CellStyle style) {
        Cell cell = row.createCell(col);
        cell.setCellValue(value);
        cell.setCellStyle(style);
    }
}
