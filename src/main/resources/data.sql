-- ============================================================
-- DATA MẪU: Quản lý phân công và khối lượng giảng dạy
-- ============================================================
USE quanlygiaoduc;

-- ============================================================
-- KHOA
-- ============================================================
INSERT INTO khoa (ma_khoa, ten_khoa, mo_ta) VALUES
('CNTT', 'Công nghệ thông tin', 'Khoa Công nghệ thông tin'),
('DTVT', 'Điện tử viễn thông', 'Khoa Điện tử - Viễn thông'),
('KTPM', 'Kỹ thuật phần mềm', 'Khoa Kỹ thuật phần mềm');

-- ============================================================
-- MÔN HỌC
-- ============================================================
INSERT INTO mon_hoc (ma_mon, ten_mon, so_tiet, so_tin_chi, khoa_id) VALUES
('LTJ', 'Lập trình Java', 45, 3, 1),
('CSDL', 'Cơ sở dữ liệu', 45, 3, 1),
('PTTKHT', 'Phân tích thiết kế hệ thống', 30, 2, 1),
('MMT', 'Mạng máy tính', 45, 3, 2),
('KTDK', 'Kỹ thuật điều khiển', 30, 2, 2),
('KTHD', 'Kiểm thử phần mềm', 30, 2, 3),
('ATTT', 'An toàn thông tin', 45, 3, 1),
('TTNT', 'Trí tuệ nhân tạo', 45, 3, 1);

-- ============================================================
-- HỌC KỲ
-- ============================================================
INSERT INTO hoc_ky (ten_hoc_ky, nam_hoc, ngay_bat_dau, ngay_ket_thuc, trang_thai) VALUES
('Học kỳ 1', '2024-2025', '2024-09-02', '2024-12-27', 'DA_DONG'),
('Học kỳ 2', '2024-2025', '2025-02-03', '2025-06-06', 'DA_DONG'),
('Học kỳ 1', '2025-2026', '2025-09-01', '2025-12-26', 'DA_DONG'),
('Học kỳ 2', '2025-2026', '2026-02-02', '2026-06-12', 'DANG_MO');

-- ============================================================
-- HỆ SỐ QUY ĐỔI (theo sĩ số lớp, năm học 2024-2025)
-- ============================================================
INSERT INTO he_so_quy_doi (si_so_tu, si_so_den, he_so, nam_hoc) VALUES
(0, 35, 1.0, '2024-2025'),
(36, 60, 1.2, '2024-2025'),
(61, 90, 1.4, '2024-2025'),
(91, NULL, 1.6, '2024-2025'),
(0, 35, 1.0, '2025-2026'),
(36, 60, 1.2, '2025-2026'),
(61, 90, 1.4, '2025-2026'),
(91, NULL, 1.6, '2025-2026');

-- ============================================================
-- ĐỊNH MỨC GIỜ CHUẨN (theo chức danh và năm học)
-- ============================================================
INSERT INTO dinh_muc (chuc_danh, nam_hoc, gio_chuan_min, gio_chuan_max) VALUES
('GIANG_VIEN', '2024-2025', 200, 600),
('GIANG_VIEN_CHINH', '2024-2025', 200, 550),
('PGS', '2024-2025', 150, 450),
('GS', '2024-2025', 100, 350),
('GIANG_VIEN', '2025-2026', 200, 600),
('GIANG_VIEN_CHINH', '2025-2026', 200, 550),
('PGS', '2025-2026', 150, 450),
('GS', '2025-2026', 100, 350);

-- ============================================================
-- NGƯỜI DÙNG (password: 123456 → BCrypt)
-- $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy
-- ============================================================
INSERT INTO nguoi_dung (username, password, ho_ten, email, vai_tro, khoa_id, enabled) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Quản trị viên', 'admin@edu.vn', 'ADMIN', NULL, 1),
('tk.cntt', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Bùi Văn Trường', 'truong.cntt@edu.vn', 'TRUONG_KHOA', 1, 1),
('tk.dtvt', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Trần Thị Hoa', 'truong.dtvt@edu.vn', 'TRUONG_KHOA', 2, 1),
('gv.an', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Lê Văn An', 'le.an@edu.vn', 'GIANG_VIEN', 1, 1),
('gv.binh', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Phạm Thị Bình', 'pham.binh@edu.vn', 'GIANG_VIEN', 1, 1),
('gv.cuong', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Hoàng Văn Cường', 'hoang.cuong@edu.vn', 'GIANG_VIEN', 1, 1),
('gv.dung', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Nguyễn Thị Dung', 'nguyen.dung@edu.vn', 'GIANG_VIEN', 2, 1),
('gv.em', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Trần Văn Em', 'tran.em@edu.vn', 'GIANG_VIEN', 1, 1);

-- ============================================================
-- GIẢNG VIÊN (mở rộng từ NguoiDung)
-- ============================================================
INSERT INTO giang_vien (nguoi_dung_id, ma_nhan_vien, chuc_danh, so_dien_thoai) VALUES
(4, 'GV001', 'GIANG_VIEN', '0901111111'),
(5, 'GV002', 'GIANG_VIEN_CHINH', '0902222222'),
(6, 'GV003', 'PGS', '0903333333'),
(7, 'GV004', 'GIANG_VIEN', '0904444444'),
(8, 'GV005', 'GIANG_VIEN', '0905555555');

-- ============================================================
-- LỚP HỌC PHẦN (HK2 2024-2025, có thứ/tiết/phòng)
-- ============================================================
INSERT INTO lop_hoc_phan (ma_lop, ten_lop, mon_hoc_id, hoc_ky_id, si_so, phong, thu, tiet_bat_dau, tiet_ket_thuc) VALUES
('LTJ-01', 'Lập trình Java - Nhóm 1', 1, 2, 40, 'A201', 2, 1, 3),
('LTJ-02', 'Lập trình Java - Nhóm 2', 1, 2, 35, 'A202', 4, 1, 3),
('CSDL-01', 'Cơ sở dữ liệu - Nhóm 1', 2, 2, 50, 'B101', 2, 4, 6),
('CSDL-02', 'Cơ sở dữ liệu - Nhóm 2', 2, 2, 38, 'B102', 3, 1, 3),
('PTTKHT-01', 'PTTKHT - Nhóm 1', 3, 2, 45, 'A301', 5, 1, 2),
('PTTKHT-02', 'PTTKHT - Nhóm 2', 3, 2, 32, 'A302', 6, 3, 4),
('ATTT-01', 'An toàn TT - Nhóm 1', 7, 2, 55, 'C201', 3, 4, 6),
('TTNT-01', 'Trí tuệ nhân tạo - Nhóm 1', 8, 2, 30, 'C301', 4, 4, 6);
