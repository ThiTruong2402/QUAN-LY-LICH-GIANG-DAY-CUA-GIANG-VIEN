-- ============================================================
-- SCHEMA: Quản lý phân công và khối lượng giảng dạy
-- ============================================================

CREATE DATABASE IF NOT EXISTS quanlygiaoduc CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE quanlygiaoduc;

-- ============================================================
-- NHÓM TỔ CHỨC
-- ============================================================

CREATE TABLE IF NOT EXISTS khoa (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_khoa VARCHAR(20) NOT NULL UNIQUE,
    ten_khoa VARCHAR(200) NOT NULL,
    mo_ta TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS mon_hoc (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_mon VARCHAR(20) NOT NULL UNIQUE,
    ten_mon VARCHAR(200) NOT NULL,
    so_tiet INT NOT NULL DEFAULT 30,
    so_tin_chi INT NOT NULL DEFAULT 2,
    khoa_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (khoa_id) REFERENCES khoa(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS hoc_ky (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ten_hoc_ky VARCHAR(100) NOT NULL,
    nam_hoc VARCHAR(20) NOT NULL,
    ngay_bat_dau DATE,
    ngay_ket_thuc DATE,
    trang_thai VARCHAR(20) NOT NULL DEFAULT 'DANG_MO' COMMENT 'DANG_MO, DA_DONG, CHUAN_BI',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================================
-- NHÓM CON NGƯỜI
-- ============================================================

CREATE TABLE IF NOT EXISTS nguoi_dung (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    ho_ten VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    vai_tro VARCHAR(20) NOT NULL COMMENT 'ADMIN, TRUONG_KHOA, GIANG_VIEN',
    khoa_id BIGINT,
    enabled TINYINT(1) NOT NULL DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (khoa_id) REFERENCES khoa(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS giang_vien (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nguoi_dung_id BIGINT NOT NULL UNIQUE,
    ma_nhan_vien VARCHAR(20) UNIQUE,
    chuc_danh VARCHAR(30) NOT NULL DEFAULT 'GIANG_VIEN' COMMENT 'GIANG_VIEN, GIANG_VIEN_CHINH, PGS, GS',
    so_dien_thoai VARCHAR(15),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (nguoi_dung_id) REFERENCES nguoi_dung(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Định mức giờ chuẩn theo chức danh và năm học
CREATE TABLE IF NOT EXISTS dinh_muc (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    chuc_danh VARCHAR(30) NOT NULL COMMENT 'GIANG_VIEN, GIANG_VIEN_CHINH, PGS, GS',
    nam_hoc VARCHAR(20) NOT NULL,
    gio_chuan_min DOUBLE NOT NULL DEFAULT 200,
    gio_chuan_max DOUBLE NOT NULL DEFAULT 600,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_dinh_muc (chuc_danh, nam_hoc)
) ENGINE=InnoDB;

-- ============================================================
-- NHÓM HỌC VỤ
-- ============================================================

-- Hệ số quy đổi (theo sĩ số lớp, theo năm)
CREATE TABLE IF NOT EXISTS he_so_quy_doi (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    si_so_tu INT NOT NULL COMMENT 'Sĩ số từ',
    si_so_den INT COMMENT 'Sĩ số đến (NULL = không giới hạn)',
    he_so DOUBLE NOT NULL DEFAULT 1.0,
    nam_hoc VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_hesoquydoi (si_so_tu, si_so_den, nam_hoc)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS lop_hoc_phan (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ma_lop VARCHAR(30) NOT NULL UNIQUE,
    ten_lop VARCHAR(200) NOT NULL,
    mon_hoc_id BIGINT NOT NULL,
    hoc_ky_id BIGINT NOT NULL,
    si_so INT NOT NULL DEFAULT 30,
    phong VARCHAR(30),
    thu INT COMMENT '2=Thứ 2, 3=Thứ 3, ..., 8=Thứ 8 (Chủ nhật)',
    tiet_bat_dau INT COMMENT 'Tiết bắt đầu (1-15)',
    tiet_ket_thuc INT COMMENT 'Tiết kết thúc (1-15)',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (mon_hoc_id) REFERENCES mon_hoc(id),
    FOREIGN KEY (hoc_ky_id) REFERENCES hoc_ky(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS phan_cong (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    giang_vien_id BIGINT NOT NULL,
    lop_hoc_phan_id BIGINT NOT NULL,
    hoc_ky_id BIGINT NOT NULL,
    ngay_phan_cong TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    gio_chuan_snapshot DOUBLE COMMENT 'Giờ chuẩn đã tính tại thời điểm phân công (snapshot)',
    he_so_snapshot DOUBLE COMMENT 'Hệ số quy đổi đã áp dụng (snapshot)',
    trang_thai VARCHAR(20) NOT NULL DEFAULT 'NHAP' COMMENT 'NHAP, DA_DUYET, DA_HUY',
    ghi_chu TEXT,
    nguoi_duyet_id BIGINT COMMENT 'Trưởng khoa duyệt',
    ngay_duyet TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_phan_cong (giang_vien_id, lop_hoc_phan_id),
    FOREIGN KEY (giang_vien_id) REFERENCES nguoi_dung(id),
    FOREIGN KEY (lop_hoc_phan_id) REFERENCES lop_hoc_phan(id),
    FOREIGN KEY (hoc_ky_id) REFERENCES hoc_ky(id),
    FOREIGN KEY (nguoi_duyet_id) REFERENCES nguoi_dung(id)
) ENGINE=InnoDB;

-- Lịch sử / audit log phân công
CREATE TABLE IF NOT EXISTS lich_su_phan_cong (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    phan_cong_id BIGINT NOT NULL,
    hanh_dong VARCHAR(50) NOT NULL COMMENT 'TAO_MOI, DUYET, HUY, SUA',
    nguoi_thuc_hien_id BIGINT NOT NULL,
    thoi_gian TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ghi_chu TEXT,
    FOREIGN KEY (phan_cong_id) REFERENCES phan_cong(id) ON DELETE CASCADE,
    FOREIGN KEY (nguoi_thuc_hien_id) REFERENCES nguoi_dung(id)
) ENGINE=InnoDB;

-- ============================================================
-- INDEXES
-- ============================================================
CREATE INDEX idx_phan_cong_hoc_ky ON phan_cong(hoc_ky_id);
CREATE INDEX idx_phan_cong_giang_vien ON phan_cong(giang_vien_id);
CREATE INDEX idx_phan_cong_trang_thai ON phan_cong(trang_thai);
CREATE INDEX idx_lhp_hoc_ky ON lop_hoc_phan(hoc_ky_id);
CREATE INDEX idx_lhp_mon_hoc ON lop_hoc_phan(mon_hoc_id);
