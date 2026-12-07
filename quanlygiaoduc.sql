-- MySQL dump 10.13  Distrib 26.7.0, for Win64 (x86_64)
--
-- Host: localhost    Database: quanlygiaoduc
-- ------------------------------------------------------
-- Server version	26.7.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ '0e344d08-970e-11f1-b912-d8bbc1abbeb3:1-244';

--
-- Current Database: `quanlygiaoduc`
--

/*!40000 DROP DATABASE IF EXISTS `quanlygiaoduc`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `quanlygiaoduc` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `quanlygiaoduc`;

--
-- Table structure for table `dinh_muc`
--

DROP TABLE IF EXISTS `dinh_muc`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `dinh_muc` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `chuc_danh` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `gio_chuan_max` double NOT NULL,
  `gio_chuan_min` double NOT NULL,
  `nam_hoc` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKrsdym9c3udapx2kynvtu5xndp` (`chuc_danh`,`nam_hoc`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dinh_muc`
--

LOCK TABLES `dinh_muc` WRITE;
/*!40000 ALTER TABLE `dinh_muc` DISABLE KEYS */;
INSERT INTO `dinh_muc` VALUES (1,'GIANG_VIEN','2026-09-09 20:25:22.078313',250,110,'2024-2025'),(2,'GIANG_VIEN_CHINH','2026-09-09 20:25:22.080304',200,110,'2024-2025'),(3,'PGS','2026-09-09 20:25:22.081301',200,80,'2024-2025'),(4,'GS','2026-09-09 20:25:22.082299',160,50,'2024-2025'),(5,'GIANG_VIEN','2026-09-09 20:25:22.083296',250,110,'2025-2026'),(6,'GIANG_VIEN_CHINH','2026-09-09 20:25:22.083296',200,110,'2025-2026'),(7,'PGS','2026-09-09 20:25:22.084326',200,80,'2025-2026'),(8,'GS','2026-09-09 20:25:22.085314',160,50,'2025-2026'),(9,'GIANG_VIEN','2026-09-09 21:59:36.416350',250,110,'2026-2027'),(10,'GIANG_VIEN_CHINH','2026-09-09 21:59:36.416350',200,110,'2026-2027'),(11,'PGS','2026-09-09 21:59:36.417356',200,80,'2026-2027'),(12,'GS','2026-09-09 21:59:36.418344',160,50,'2026-2027');
/*!40000 ALTER TABLE `dinh_muc` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `giang_vien`
--

DROP TABLE IF EXISTS `giang_vien`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `giang_vien` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `chuc_danh` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `ma_nhan_vien` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `so_dien_thoai` varchar(15) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `nguoi_dung_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_dy5pmugnx7034voq5gh5lexkg` (`nguoi_dung_id`),
  UNIQUE KEY `UK_pjxqugxneaj62ihrx4xfu8cj0` (`ma_nhan_vien`),
  CONSTRAINT `FKoaq16e7a004at4r0n0tylvdlc` FOREIGN KEY (`nguoi_dung_id`) REFERENCES `nguoi_dung` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `giang_vien`
--

LOCK TABLES `giang_vien` WRITE;
/*!40000 ALTER TABLE `giang_vien` DISABLE KEYS */;
INSERT INTO `giang_vien` VALUES (1,'GIANG_VIEN','2026-09-09 20:25:22.187719','GV001','0901111111','2026-09-09 20:25:22.187719',4),(2,'GIANG_VIEN_CHINH','2026-09-09 20:25:22.198558','GV002','0902222222','2026-09-09 20:25:22.198558',5),(3,'PGS','2026-09-09 20:25:22.217355','GV003','0903333333','2026-09-09 20:25:22.217355',6),(4,'GIANG_VIEN','2026-09-09 20:25:22.226667','GV004','0904444444','2026-09-09 20:25:22.226667',7),(5,'GIANG_VIEN','2026-09-09 20:25:22.238127','GV005','0905555555','2026-09-09 20:25:22.238127',8),(6,'GIANG_VIEN','2026-09-09 20:33:59.204791','GV999','0909999999','2026-09-09 20:33:59.204791',9),(7,'PGS','2026-09-09 21:59:36.581889','TK001','0901234567','2026-09-09 21:59:36.581889',2),(8,'PGS','2026-09-09 21:59:36.759087','TK002','0907654321','2026-09-09 21:59:36.759087',3),(9,'GIANG_VIEN_CHINH','2026-09-09 21:59:36.868406','GV006','0906666666','2026-09-09 21:59:36.868406',10),(10,'GIANG_VIEN','2026-09-09 21:59:36.880566','GV007','0907777777','2026-09-09 21:59:36.880566',11),(11,'GIANG_VIEN_CHINH','2026-09-09 22:18:42.925050','TK003','0903456789','2026-09-09 22:18:42.925050',12),(12,'PGS','2026-09-09 22:18:42.930037','TK004','0904567890','2026-09-09 22:18:42.930037',13),(13,'GS','2026-09-09 22:18:42.934026','TK005','0905678901','2026-09-09 22:18:42.934026',14),(14,'GIANG_VIEN_CHINH','2026-09-09 22:18:42.939014','TK006','0906789012','2026-09-09 22:18:42.939014',15),(15,'GIANG_VIEN','2026-09-09 22:18:42.956967','GV008','0908888881','2026-09-09 22:18:42.956967',16),(16,'GIANG_VIEN_CHINH','2026-09-09 22:18:42.961954','GV009','0908888882','2026-09-09 22:18:42.961954',17),(17,'GIANG_VIEN','2026-09-09 22:18:42.964947','GV010','0908888883','2026-09-09 22:18:42.964947',18),(18,'GIANG_VIEN','2026-09-09 22:18:42.967945','GV011','0908888884','2026-09-09 22:18:42.967945',19),(19,'GIANG_VIEN_CHINH','2026-09-09 22:18:42.971928','GV012','0908888885','2026-09-09 22:18:42.971928',20),(20,'GIANG_VIEN','2026-09-09 22:18:42.975918','GV013','0908888886','2026-09-09 22:18:42.975918',21),(21,'GIANG_VIEN','2026-09-09 22:18:42.979907','GV014','0908888887','2026-09-09 22:18:42.979907',22),(22,'GIANG_VIEN_CHINH','2026-09-09 22:18:42.982876','GV015','0908888888','2026-09-09 22:18:42.982876',23),(23,'GIANG_VIEN','2026-09-09 22:18:42.986866','GV016','0908888889','2026-09-09 22:18:42.986866',24),(24,'GIANG_VIEN','2026-09-09 22:18:42.989858','GV017','0908888890','2026-09-09 22:18:42.989858',25),(25,'GIANG_VIEN','2026-09-09 22:18:42.994900','GV018','0908888891','2026-09-09 22:18:42.994900',26),(26,'GIANG_VIEN_CHINH','2026-09-09 22:18:42.997999','GV019','0908888892','2026-09-09 22:18:42.997999',27),(27,'GIANG_VIEN','2026-09-09 22:18:42.999994','GV020','0908888893','2026-09-09 22:18:42.999994',28),(28,'GIANG_VIEN','2026-09-09 22:18:43.004981','GV021','0908888894','2026-09-09 22:18:43.004981',29),(29,'GIANG_VIEN','2026-09-09 22:18:43.006976','GV022','0908888895','2026-09-09 22:18:43.006976',30),(30,'GIANG_VIEN','2026-09-09 22:18:43.009982','GV023','0908888896','2026-09-09 22:18:43.009982',31),(31,'GIANG_VIEN_CHINH','2026-09-09 22:18:43.013958','GV024','0908888897','2026-09-09 22:18:43.013958',32),(32,'GIANG_VIEN','2026-09-09 22:18:43.016950','GV025','0908888898','2026-09-09 22:18:43.016950',33),(33,'GIANG_VIEN','2026-09-09 22:18:43.020940','GV026','0908888899','2026-09-09 22:18:43.020940',34);
/*!40000 ALTER TABLE `giang_vien` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `he_so_quy_doi`
--

DROP TABLE IF EXISTS `he_so_quy_doi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `he_so_quy_doi` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `he_so` double NOT NULL,
  `nam_hoc` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `si_so_den` int DEFAULT NULL,
  `si_so_tu` int NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `he_so_quy_doi`
--

LOCK TABLES `he_so_quy_doi` WRITE;
/*!40000 ALTER TABLE `he_so_quy_doi` DISABLE KEYS */;
INSERT INTO `he_so_quy_doi` VALUES (1,'2026-09-09 20:25:22.065948',1,'2024-2025',35,0),(2,'2026-09-09 20:25:22.068554',1.2,'2024-2025',60,36),(3,'2026-09-09 20:25:22.069556',1.4,'2024-2025',90,61),(4,'2026-09-09 20:25:22.071548',1.6,'2024-2025',NULL,91),(5,'2026-09-09 20:25:22.072564',1,'2025-2026',35,0),(6,'2026-09-09 20:25:22.073187',1.2,'2025-2026',60,36),(7,'2026-09-09 20:25:22.073187',1.4,'2025-2026',90,61),(8,'2026-09-09 20:25:22.074901',1.6,'2025-2026',NULL,91),(9,'2026-09-09 21:59:36.194069',1,'2026-2027',35,0),(10,'2026-09-09 21:59:36.334401',1.2,'2026-2027',60,36),(11,'2026-09-09 21:59:36.412360',1.4,'2026-2027',90,61),(12,'2026-09-09 21:59:36.413356',1.6,'2026-2027',NULL,91);
/*!40000 ALTER TABLE `he_so_quy_doi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `hoc_ky`
--

DROP TABLE IF EXISTS `hoc_ky`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `hoc_ky` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `nam_hoc` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `ngay_bat_dau` date DEFAULT NULL,
  `ngay_ket_thuc` date DEFAULT NULL,
  `ten_hoc_ky` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `trang_thai` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=61 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hoc_ky`
--

LOCK TABLES `hoc_ky` WRITE;
/*!40000 ALTER TABLE `hoc_ky` DISABLE KEYS */;
INSERT INTO `hoc_ky` VALUES (1,'2026-09-09 20:25:22.051789','2024-2025','2024-09-02','2024-12-27','Học kỳ 1','DA_DONG','2026-09-09 20:25:22.051789'),(2,'2026-09-09 20:25:22.057970','2024-2025','2025-02-03','2025-06-06','Học kỳ 2','DA_DONG','2026-09-10 00:25:57.500559'),(3,'2026-09-09 20:25:22.062330','2025-2026','2025-09-01','2025-12-26','Học kỳ 1','DA_DONG','2026-09-10 00:25:57.514520'),(58,'2026-09-09 21:59:36.089039','2024-2025','2025-06-16','2025-08-15','Học kỳ Hè','DA_DONG','2026-09-09 21:59:36.089039'),(59,'2026-09-09 21:59:36.093029','2025-2026','2026-02-02','2026-06-12','Học kỳ 2','DANG_MO','2026-09-09 21:59:36.093029'),(60,'2026-09-09 21:59:36.097019','2026-2027','2026-09-07','2026-12-25','Học kỳ 1','CHUAN_BI','2026-09-09 21:59:36.097019');
/*!40000 ALTER TABLE `hoc_ky` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `khoa`
--

DROP TABLE IF EXISTS `khoa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `khoa` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `ma_khoa` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `mo_ta` text COLLATE utf8mb4_unicode_ci,
  `ten_khoa` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_io0jg1ob71djaf0de6wc7og6k` (`ma_khoa`)
) ENGINE=InnoDB AUTO_INCREMENT=61 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `khoa`
--

LOCK TABLES `khoa` WRITE;
/*!40000 ALTER TABLE `khoa` DISABLE KEYS */;
INSERT INTO `khoa` VALUES (1,'2026-09-09 20:25:21.971472','CNTT','Khoa Công nghệ thông tin','Công nghệ thông tin','2026-09-09 20:25:21.971472'),(2,'2026-09-09 20:25:22.007629','DTVT','Khoa Điện tử - Viễn thông','Điện tử viễn thông','2026-09-09 20:25:22.007629'),(3,'2026-09-09 20:25:22.012872','KTPM','Khoa Kỹ thuật phần mềm','Kỹ thuật phần mềm','2026-09-09 20:25:22.012872'),(58,'2026-09-09 21:59:36.042501','HTTT','Khoa Hệ thống thông tin quản lý & Thương mại điện tử','Hệ thống thông tin','2026-09-09 21:59:36.042501'),(59,'2026-09-09 21:59:36.070089','KHMT','Khoa Khoa học máy tính & Trí tuệ nhân tạo','Khoa học máy tính','2026-09-09 21:59:36.070089'),(60,'2026-09-09 21:59:36.081099','KTTC','Khoa Kinh tế và Quản lý số','Kinh tế & Quản lý','2026-09-09 21:59:36.081099');
/*!40000 ALTER TABLE `khoa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lich_su_phan_cong`
--

DROP TABLE IF EXISTS `lich_su_phan_cong`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `lich_su_phan_cong` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `ghi_chu` text COLLATE utf8mb4_unicode_ci,
  `hanh_dong` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `thoi_gian` datetime(6) DEFAULT NULL,
  `nguoi_thuc_hien_id` bigint NOT NULL,
  `phan_cong_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK6es17jnyyw3ijw69vfr16cg0v` (`nguoi_thuc_hien_id`),
  KEY `FK2g8ktgc7f9gx6k0hrqp6uai3x` (`phan_cong_id`),
  CONSTRAINT `FK2g8ktgc7f9gx6k0hrqp6uai3x` FOREIGN KEY (`phan_cong_id`) REFERENCES `phan_cong` (`id`),
  CONSTRAINT `FK6es17jnyyw3ijw69vfr16cg0v` FOREIGN KEY (`nguoi_thuc_hien_id`) REFERENCES `nguoi_dung` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lich_su_phan_cong`
--

LOCK TABLES `lich_su_phan_cong` WRITE;
/*!40000 ALTER TABLE `lich_su_phan_cong` DISABLE KEYS */;
/*!40000 ALTER TABLE `lich_su_phan_cong` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lop_hoc_phan`
--

DROP TABLE IF EXISTS `lop_hoc_phan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `lop_hoc_phan` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `ma_lop` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `phong` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `si_so` int NOT NULL,
  `ten_lop` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL,
  `thu` int DEFAULT NULL,
  `tiet_bat_dau` int DEFAULT NULL,
  `tiet_ket_thuc` int DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `hoc_ky_id` bigint NOT NULL,
  `mon_hoc_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_j0rhdgrta60j4i5ev81v8mdia` (`ma_lop`),
  KEY `FKem7t2v7qujpiydd8kt9kr7vrt` (`hoc_ky_id`),
  KEY `FKglqgt0l5ku6sb08pabqc7drbq` (`mon_hoc_id`),
  CONSTRAINT `FKem7t2v7qujpiydd8kt9kr7vrt` FOREIGN KEY (`hoc_ky_id`) REFERENCES `hoc_ky` (`id`),
  CONSTRAINT `FKglqgt0l5ku6sb08pabqc7drbq` FOREIGN KEY (`mon_hoc_id`) REFERENCES `mon_hoc` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=110 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lop_hoc_phan`
--

LOCK TABLES `lop_hoc_phan` WRITE;
/*!40000 ALTER TABLE `lop_hoc_phan` DISABLE KEYS */;
INSERT INTO `lop_hoc_phan` VALUES (1,'2026-09-09 20:25:22.242348','LTJ-01','A201',40,'Lập trình Java - Nhóm 1',2,1,3,'2026-09-09 20:25:22.242348',2,1),(2,'2026-09-09 20:25:22.245341','LTJ-02','A202',35,'Lập trình Java - Nhóm 2',4,1,3,'2026-09-09 20:25:22.245341',2,1),(3,'2026-09-09 20:25:22.246336','CSDL-01','B101',50,'Cơ sở dữ liệu - Nhóm 1',2,4,6,'2026-09-09 20:25:22.246336',2,2),(4,'2026-09-09 20:25:22.247332','CSDL-02','B102',38,'Cơ sở dữ liệu - Nhóm 2',3,1,3,'2026-09-09 20:25:22.247332',2,2),(5,'2026-09-09 20:25:22.248361','PTTKHT-01','A301',45,'PTTKHT - Nhóm 1',5,1,2,'2026-09-09 20:25:22.248361',2,3),(6,'2026-09-09 20:25:22.249326','PTTKHT-02','A302',32,'PTTKHT - Nhóm 2',6,3,4,'2026-09-09 20:25:22.249326',2,3),(7,'2026-09-09 20:25:22.250355','ATTT-01','C201',55,'An toàn TT - Nhóm 1',3,4,6,'2026-09-09 20:25:22.250355',2,7),(8,'2026-09-09 20:25:22.250355','TTNT-01','C301',30,'Trí tuệ nhân tạo - Nhóm 1',4,4,6,'2026-09-09 20:25:22.250355',2,8),(9,'2026-09-09 21:59:37.057733','LTJ-252-01','A201',42,'Lập trình Java - Nhóm 01',2,1,3,'2026-09-09 21:59:37.057733',59,1),(10,'2026-09-09 21:59:37.069671','LTJ-252-02','A202',35,'Lập trình Java - Nhóm 02',4,1,3,'2026-09-09 21:59:37.069671',59,1),(11,'2026-09-09 21:59:37.081642','LTJ-252-03','Hội trường 1',65,'Lập trình Java - Nhóm 03',6,1,3,'2026-09-09 21:59:37.081642',59,1),(12,'2026-09-09 21:59:37.084633','CSDL-252-01','B101',52,'Cơ sở dữ liệu - Nhóm 01',2,4,6,'2026-09-09 21:59:37.084633',59,2),(13,'2026-09-09 21:59:37.094606','CSDL-252-02','B102',38,'Cơ sở dữ liệu - Nhóm 02',3,1,3,'2026-09-09 21:59:37.094606',59,2),(14,'2026-09-09 21:59:37.099593','CTDL-252-01','B201',48,'Cấu trúc DL & GT - Nhóm 01',5,1,3,'2026-09-09 21:59:37.099593',59,9),(15,'2026-09-09 21:59:37.103731','CTDL-252-02','B202',40,'Cấu trúc DL & GT - Nhóm 02',5,4,6,'2026-09-09 21:59:37.103731',59,9),(16,'2026-09-09 21:59:37.106721','PTTKHT-252-01','A301',45,'Phân tích TKHT - Nhóm 01',3,4,5,'2026-09-09 21:59:37.106721',59,3),(17,'2026-09-09 21:59:37.109713','PTTKHT-252-02','A302',30,'Phân tích TKHT - Nhóm 02',6,3,4,'2026-09-09 21:59:37.109713',59,3),(18,'2026-09-09 21:59:37.113738','ATTT-252-01','C201',58,'An toàn thông tin - Nhóm 01',4,4,6,'2026-09-09 21:59:37.113738',59,7),(19,'2026-09-09 21:59:37.115708','TTNT-252-01','C301',35,'Trí tuệ nhân tạo - Nhóm 01',4,1,3,'2026-09-09 21:59:37.115708',59,8),(20,'2026-09-09 21:59:37.118723','LTW-252-01','Lab 401',50,'Lập trình Web - Nhóm 01',2,7,9,'2026-09-09 21:59:37.118723',59,10),(21,'2026-09-09 21:59:37.121716','LTW-252-02','Lab 402',44,'Lập trình Web - Nhóm 02',5,7,9,'2026-09-09 21:59:37.121716',59,10),(22,'2026-09-09 21:59:37.123678','DTTDM-252-01','C102',32,'Điện toán đám mây - Nhóm 01',6,1,2,'2026-09-09 21:59:37.123678',59,11),(23,'2026-09-09 21:59:37.178538','MMT-252-01','D101',45,'Mạng máy tính - Nhóm 01',3,7,9,'2026-09-09 21:59:37.178538',59,4),(24,'2026-09-09 21:59:37.182527','LTJ-251-01','A201',45,'Lập trình Java - HK1 Nhóm 1',2,1,3,'2026-09-09 21:59:37.182527',3,1),(25,'2026-09-09 21:59:37.185519','CSDL-251-01','B101',50,'Cơ sở dữ liệu - HK1 Nhóm 1',3,1,3,'2026-09-09 21:59:37.185519',3,2),(26,'2026-09-09 21:59:37.188512','PTTKHT-251-01','A301',35,'PTTKHT - HK1 Nhóm 1',4,4,5,'2026-09-09 21:59:37.188512',3,3),(27,'2026-09-09 21:59:37.192501','ATTT-251-01','C201',40,'An toàn TT - HK1 Nhóm 1',5,1,3,'2026-09-09 21:59:37.192501',3,7),(28,'2026-09-09 21:59:37.196491','TTNT-251-01','C301',30,'Trí tuệ nhân tạo - HK1 Nhóm 1',6,1,3,'2026-09-09 21:59:37.196491',3,8),(29,'2026-09-09 22:19:17.414663','IOT-252-01','D102',36,'Internet of Things - Nhóm 01',4,1,3,'2026-09-09 22:19:17.414663',59,13),(30,'2026-09-09 22:19:17.448310','KTHD-252-01','A401',40,'Kiểm thử PM - Nhóm 01',3,1,3,'2026-09-09 22:19:17.448310',59,6),(31,'2026-09-09 22:19:17.450319','KTPM-252-01','A402',38,'Kiến trúc PM - Nhóm 01',5,1,3,'2026-09-09 22:19:17.450319',59,14),(32,'2026-09-09 22:19:17.456287','ERP-252-01','B301',45,'HTTT ERP - Nhóm 01',2,7,9,'2026-09-09 22:19:17.456287',59,17),(33,'2026-09-09 22:19:17.459281','TMDT-252-01','B302',55,'Thương mại điện tử - Nhóm 01',4,7,9,'2026-09-09 22:19:17.459281',59,18),(34,'2026-09-09 22:19:17.465304','ML-252-01','C401',48,'Học máy ứng dụng - Nhóm 01',3,4,6,'2026-09-09 22:19:17.465304',59,21),(35,'2026-09-09 22:19:17.467259','XLA-252-01','C402',35,'Xử lý ảnh số - Nhóm 01',6,4,6,'2026-09-09 22:19:17.467259',59,22),(36,'2026-09-09 22:19:17.472246','KTDC-252-01','D201',60,'Kinh tế đại cương - Nhóm 01',2,1,3,'2026-09-09 22:19:17.472246',59,25),(37,'2026-09-09 22:19:17.474285','QTKD-252-01','D202',42,'Quản trị KD số - Nhóm 01',5,4,6,'2026-09-09 22:19:17.474285',59,26),(38,'2026-09-10 00:20:07.638108','LTJ-252-04','A201',42,'Lập trình Java - Nhóm 04',3,7,9,'2026-09-10 00:20:07.638108',59,1),(39,'2026-09-10 00:20:07.653069','CSDL-252-03','B101',35,'Cơ sở dữ liệu - Nhóm 03',5,7,9,'2026-09-10 00:20:07.653069',59,2),(40,'2026-09-10 00:20:07.686978','MMT-252-02','D102',40,'Mạng máy tính - Nhóm 02',4,1,3,'2026-09-10 00:20:07.686978',59,4),(41,'2026-09-10 00:20:07.689970','MMT-252-03','D101',52,'Mạng máy tính - Nhóm 03',2,7,9,'2026-09-10 00:20:07.689970',59,4),(42,'2026-09-10 00:20:07.694956','MMT-252-04','D102',32,'Mạng máy tính - Nhóm 04',6,1,3,'2026-09-10 00:20:07.694956',59,4),(43,'2026-09-10 00:20:07.702935','IOT-252-02','D103',50,'Internet of Things - Nhóm 02',5,1,3,'2026-09-10 00:20:07.702935',59,13),(44,'2026-09-10 00:20:07.708921','IOT-252-03','D104',35,'Internet of Things - Nhóm 03',4,7,9,'2026-09-10 00:20:07.708921',59,13),(45,'2026-09-10 00:20:07.725876','XLTHS-252-01','D104',44,'Xử lý tín hiệu số - Nhóm 01',6,4,6,'2026-09-10 00:20:07.725876',59,29),(46,'2026-09-10 00:20:07.741834','XLTHS-252-02','D101',46,'Xử lý tín hiệu số - Nhóm 02',3,4,6,'2026-09-10 00:20:07.741834',59,29),(47,'2026-09-10 00:20:07.746819','HTN-252-01','Lab D1',52,'Hệ thống nhúng - Nhóm 01',4,4,6,'2026-09-10 00:20:07.746819',59,30),(48,'2026-09-10 00:20:07.752802','HTN-252-02','Lab D1',65,'Hệ thống nhúng - Nhóm 02',6,7,9,'2026-09-10 00:20:07.753799',59,30),(49,'2026-09-10 00:20:07.758789','HTN-252-03','Lab D2',42,'Hệ thống nhúng - Nhóm 03',5,4,6,'2026-09-10 00:20:07.758789',59,30),(50,'2026-09-10 00:20:07.768761','KTHD-252-02','A402',40,'Kiểm thử PM - Nhóm 02',4,1,3,'2026-09-10 00:20:07.769757',59,6),(51,'2026-09-10 00:20:07.771751','KTHD-252-03','A401',55,'Kiểm thử PM - Nhóm 03',2,7,9,'2026-09-10 00:20:07.771751',59,6),(52,'2026-09-10 00:20:07.776740','KTHD-252-04','A402',30,'Kiểm thử PM - Nhóm 04',6,1,3,'2026-09-10 00:20:07.776740',59,6),(53,'2026-09-10 00:20:07.786762','KTPM-252-02','A403',50,'Kiến trúc PM - Nhóm 02',5,1,3,'2026-09-10 00:20:07.786762',59,14),(54,'2026-09-10 00:20:07.794740','KTPM-252-03','A401',35,'Kiến trúc PM - Nhóm 03',4,7,9,'2026-09-10 00:20:07.794740',59,14),(55,'2026-09-10 00:20:07.802719','QAPM-252-01','Lab PM1',54,'Quản lý DA phần mềm - Nhóm 01',4,4,6,'2026-09-10 00:20:07.802719',59,31),(56,'2026-09-10 00:20:07.808706','QAPM-252-02','Lab PM1',68,'Quản lý DA phần mềm - Nhóm 02',6,7,9,'2026-09-10 00:20:07.808706',59,31),(57,'2026-09-10 00:20:07.817680','QAPM-252-03','Lab PM2',42,'Quản lý DA phần mềm - Nhóm 03',3,4,6,'2026-09-10 00:20:07.817680',59,31),(58,'2026-09-10 00:20:07.821695','TKGD-252-01','Lab PM2',45,'Thiết kế UI/UX - Nhóm 01',5,7,8,'2026-09-10 00:20:07.821695',59,32),(59,'2026-09-10 00:20:07.827652','TKGD-252-02','Lab PM2',40,'Thiết kế UI/UX - Nhóm 02',6,4,5,'2026-09-10 00:20:07.827652',59,32),(60,'2026-09-10 00:20:07.835632','ERP-252-02','B302',42,'HTTT ERP - Nhóm 02',4,1,3,'2026-09-10 00:20:07.835632',59,17),(61,'2026-09-10 00:20:07.838622','ERP-252-03','B301',52,'HTTT ERP - Nhóm 03',2,7,9,'2026-09-10 00:20:07.838622',59,17),(62,'2026-09-10 00:20:07.843657','ERP-252-04','B302',32,'HTTT ERP - Nhóm 04',6,1,3,'2026-09-10 00:20:07.843657',59,17),(63,'2026-09-10 00:20:07.850616','TMDT-252-02','B303',54,'Thương mại điện tử - Nhóm 02',5,1,3,'2026-09-10 00:20:07.850616',59,18),(64,'2026-09-10 00:20:07.854607','TMDT-252-03','B301',35,'Thương mại điện tử - Nhóm 03',4,7,9,'2026-09-10 00:20:07.854607',59,18),(65,'2026-09-10 00:20:07.860564','QTDL-252-01','Lab HTTT1',55,'Quản trị DL lớn - Nhóm 01',4,4,6,'2026-09-10 00:20:07.860564',59,33),(66,'2026-09-10 00:20:07.863584','QTDL-252-02','Lab HTTT1',66,'Quản trị DL lớn - Nhóm 02',6,7,9,'2026-09-10 00:20:07.863584',59,33),(67,'2026-09-10 00:20:07.869540','QTDL-252-03','Lab HTTT2',45,'Quản trị DL lớn - Nhóm 03',3,4,6,'2026-09-10 00:20:07.869540',59,33),(68,'2026-09-10 00:20:07.871563','BI-252-01','Lab HTTT2',44,'Hệ thống BI - Nhóm 01',5,7,9,'2026-09-10 00:20:07.871563',59,34),(69,'2026-09-10 00:20:07.877519','BI-252-02','Lab HTTT2',46,'Hệ thống BI - Nhóm 02',6,4,6,'2026-09-10 00:20:07.877519',59,34),(70,'2026-09-10 00:20:07.884529','ML-252-02','C402',45,'Học máy ứng dụng - Nhóm 02',4,1,3,'2026-09-10 00:20:07.884529',59,21),(71,'2026-09-10 00:20:07.889515','ML-252-03','C401',56,'Học máy ứng dụng - Nhóm 03',2,7,9,'2026-09-10 00:20:07.889515',59,21),(72,'2026-09-10 00:20:07.895471','ML-252-04','C402',30,'Học máy ứng dụng - Nhóm 04',6,1,3,'2026-09-10 00:20:07.895471',59,21),(73,'2026-09-10 00:20:07.904446','XLA-252-02','C403',52,'Xử lý ảnh số - Nhóm 02',5,1,3,'2026-09-10 00:20:07.904446',59,22),(74,'2026-09-10 00:20:07.910466','XLA-252-03','C401',35,'Xử lý ảnh số - Nhóm 03',4,7,9,'2026-09-10 00:20:07.910466',59,22),(75,'2026-09-10 00:20:07.914421','NLP-252-01','Lab AI 1',44,'Xử lý ngôn ngữ TN - Nhóm 01',5,4,6,'2026-09-10 00:20:07.914421',59,35),(76,'2026-09-10 00:20:07.920404','NLP-252-02','Lab AI 1',46,'Xử lý ngôn ngữ TN - Nhóm 02',3,4,6,'2026-09-10 00:20:07.920404',59,35),(77,'2026-09-10 00:20:07.923397','DL-252-01','Lab AI 2',54,'Học sâu Deep Learning - Nhóm 01',4,4,6,'2026-09-10 00:20:07.923397',59,36),(78,'2026-09-10 00:20:07.929413','DL-252-02','Lab AI 2',68,'Học sâu Deep Learning - Nhóm 02',6,7,9,'2026-09-10 00:20:07.929413',59,36),(79,'2026-09-10 00:20:07.933371','DL-252-03','Lab AI 2',42,'Học sâu Deep Learning - Nhóm 03',6,4,6,'2026-09-10 00:20:07.933371',59,36),(80,'2026-09-10 00:20:07.942347','KTDC-252-02','D202',55,'Kinh tế đại cương - Nhóm 02',4,1,3,'2026-09-10 00:20:07.942347',59,25),(81,'2026-09-10 00:20:07.946335','KTDC-252-03','D201',58,'Kinh tế đại cương - Nhóm 03',2,7,9,'2026-09-10 00:20:07.946335',59,25),(82,'2026-09-10 00:20:07.951322','KTDC-252-04','D202',32,'Kinh tế đại cương - Nhóm 04',6,1,3,'2026-09-10 00:20:07.951322',59,25),(83,'2026-09-10 00:20:07.960298','QTKD-252-02','D203',52,'Quản trị KD số - Nhóm 02',5,1,3,'2026-09-10 00:20:07.960298',59,26),(84,'2026-09-10 00:20:07.969273','QTKD-252-03','D201',35,'Quản trị KD số - Nhóm 03',4,7,9,'2026-09-10 00:20:07.969273',59,26),(85,'2026-09-10 00:20:07.992214','KETOAN-252-01','D204',45,'Nguyên lý kế toán - Nhóm 01',5,4,6,'2026-09-10 00:20:07.992214',59,37),(86,'2026-09-10 00:20:08.003184','KETOAN-252-02','D204',46,'Nguyên lý kế toán - Nhóm 02',3,4,6,'2026-09-10 00:20:08.003184',59,37),(87,'2026-09-10 00:20:08.009169','MKT-252-01','D205',54,'Marketing số - Nhóm 01',4,4,6,'2026-09-10 00:20:08.009169',59,28),(88,'2026-09-10 00:20:08.013188','MKT-252-02','D205',68,'Marketing số - Nhóm 02',6,7,9,'2026-09-10 00:20:08.013188',59,28),(89,'2026-09-10 00:20:08.017146','MKT-252-03','D205',42,'Marketing số - Nhóm 03',6,4,6,'2026-09-10 00:20:08.017146',59,28),(90,'2026-09-10 00:20:08.037125','MMT-251-01','D101',45,'Mạng máy tính - HK1 Nhóm 1',2,4,6,'2026-09-10 00:20:08.037125',3,4),(91,'2026-09-10 00:20:08.042081','IOT-251-01','D103',40,'IoT - HK1 Nhóm 1',4,1,3,'2026-09-10 00:20:08.042081',3,13),(92,'2026-09-10 00:20:08.046100','KTHD-251-01','A401',48,'Kiểm thử PM - HK1 Nhóm 1',3,1,3,'2026-09-10 00:20:08.046100',3,6),(93,'2026-09-10 00:20:08.050061','KTPM-251-01','A403',42,'Kiến trúc PM - HK1 Nhóm 1',5,1,3,'2026-09-10 00:20:08.050061',3,14),(94,'2026-09-10 00:20:08.054048','ERP-251-01','B301',50,'HTTT ERP - HK1 Nhóm 1',2,7,9,'2026-09-10 00:20:08.054048',3,17),(95,'2026-09-10 00:20:08.058041','TMDT-251-01','B303',45,'TMĐT - HK1 Nhóm 1',4,7,9,'2026-09-10 00:20:08.058041',3,18),(96,'2026-09-10 00:20:08.062060','ML-251-01','C401',52,'Học máy - HK1 Nhóm 1',3,7,9,'2026-09-10 00:20:08.062060',3,21),(97,'2026-09-10 00:20:08.066020','XLA-251-01','C403',40,'Xử lý ảnh - HK1 Nhóm 1',5,4,6,'2026-09-10 00:20:08.066020',3,22),(98,'2026-09-10 00:20:08.071035','KTDC-251-01','D201',55,'Kinh tế ĐC - HK1 Nhóm 1',2,4,6,'2026-09-10 00:20:08.071035',3,25),(99,'2026-09-10 00:20:08.075990','QTKD-251-01','D203',46,'Quản trị KD - HK1 Nhóm 1',4,4,6,'2026-09-10 00:20:08.075990',3,26),(100,'2026-09-10 00:20:08.106760','MMT-242-01','D101',42,'Mạng máy tính - HK2 Nhóm 1',2,1,3,'2026-09-10 00:20:08.106760',2,4),(101,'2026-09-10 00:20:08.113742','IOT-242-01','D103',38,'IoT - HK2 Nhóm 1',4,1,3,'2026-09-10 00:20:08.113742',2,13),(102,'2026-09-10 00:20:08.120723','KTHD-242-01','A401',45,'Kiểm thử PM - HK2 Nhóm 1',3,1,3,'2026-09-10 00:20:08.120723',2,6),(103,'2026-09-10 00:20:08.127704','KTPM-242-01','A403',40,'Kiến trúc PM - HK2 Nhóm 1',5,1,3,'2026-09-10 00:20:08.127704',2,14),(104,'2026-09-10 00:20:08.133689','ERP-242-01','B301',48,'HTTT ERP - HK2 Nhóm 1',2,7,9,'2026-09-10 00:20:08.133689',2,17),(105,'2026-09-10 00:20:08.138831','TMDT-242-01','B303',42,'TMĐT - HK2 Nhóm 1',4,7,9,'2026-09-10 00:20:08.138831',2,18),(106,'2026-09-10 00:20:08.144819','ML-242-01','C401',50,'Học máy - HK2 Nhóm 1',3,4,6,'2026-09-10 00:20:08.144819',2,21),(107,'2026-09-10 00:20:08.160777','XLA-242-01','C403',38,'Xử lý ảnh - HK2 Nhóm 1',6,4,6,'2026-09-10 00:20:08.160777',2,22),(108,'2026-09-10 00:20:08.168756','KTDC-242-01','D201',55,'Kinh tế ĐC - HK2 Nhóm 1',2,1,3,'2026-09-10 00:20:08.168756',2,25),(109,'2026-09-10 00:20:08.174739','QTKD-242-01','D203',44,'Quản trị KD - HK2 Nhóm 1',5,4,6,'2026-09-10 00:20:08.174739',2,26);
/*!40000 ALTER TABLE `lop_hoc_phan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mon_hoc`
--

DROP TABLE IF EXISTS `mon_hoc`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mon_hoc` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `ma_mon` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `so_tiet` int NOT NULL,
  `so_tin_chi` int NOT NULL,
  `ten_mon` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `khoa_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_g70p1uvxnxc2a5002v13lahn5` (`ma_mon`),
  KEY `FKmu52ftg6qdrfy0j3oy5w3q6b9` (`khoa_id`),
  CONSTRAINT `FKmu52ftg6qdrfy0j3oy5w3q6b9` FOREIGN KEY (`khoa_id`) REFERENCES `khoa` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=38 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mon_hoc`
--

LOCK TABLES `mon_hoc` WRITE;
/*!40000 ALTER TABLE `mon_hoc` DISABLE KEYS */;
INSERT INTO `mon_hoc` VALUES (1,'2026-09-09 20:25:22.018087','LTJ',45,3,'Lập trình Java','2026-09-09 20:25:22.018087',1),(2,'2026-09-09 20:25:22.023274','CSDL',45,3,'Cơ sở dữ liệu','2026-09-09 20:25:22.023274',1),(3,'2026-09-09 20:25:22.029198','PTTKHT',30,2,'Phân tích thiết kế hệ thống','2026-09-09 20:25:22.029198',1),(4,'2026-09-09 20:25:22.032638','MMT',45,3,'Mạng máy tính','2026-09-09 20:25:22.032638',2),(5,'2026-09-09 20:25:22.037627','KTDK',30,2,'Kỹ thuật điều khiển','2026-09-09 20:25:22.037627',2),(6,'2026-09-09 20:25:22.040371','KTHD',30,2,'Kiểm thử phần mềm','2026-09-09 20:25:22.040371',3),(7,'2026-09-09 20:25:22.043307','ATTT',45,3,'An toàn thông tin','2026-09-09 20:25:22.043307',1),(8,'2026-09-09 20:25:22.047126','TTNT',45,3,'Trí tuệ nhân tạo','2026-09-09 20:25:22.047126',1),(9,'2026-09-09 21:59:36.958341','CTDL',45,3,'Cấu trúc dữ liệu & Giải thuật','2026-09-09 21:59:36.958341',1),(10,'2026-09-09 21:59:36.986368','LTW',45,3,'Lập trình Web & Spring Boot','2026-09-09 21:59:36.986368',1),(11,'2026-09-09 21:59:36.990370','DTTDM',30,2,'Điện toán đám mây','2026-09-09 21:59:36.990370',1),(12,'2026-09-09 21:59:36.997370','XLTN',45,3,'Xử lý tín hiệu số','2026-09-09 21:59:36.997370',2),(13,'2026-09-09 21:59:36.999334','IOT',45,3,'Internet vạn vật (IoT)','2026-09-09 21:59:36.999334',2),(14,'2026-09-09 21:59:37.003325','KTPM01',45,3,'Kiến trúc phần mềm nâng cao','2026-09-09 21:59:37.003325',3),(15,'2026-09-09 22:18:43.043499','QLLP',30,2,'Quản lý dự án phần mềm','2026-09-09 22:18:43.043499',3),(16,'2026-09-09 22:18:43.045494','CNW',45,3,'Công nghệ Web hiện đại','2026-09-09 22:18:43.045494',3),(17,'2026-09-09 22:18:43.048485','ERP',45,3,'Hệ thống thông tin ERP','2026-09-09 22:18:43.048485',58),(18,'2026-09-09 22:18:43.049482','TMDT',45,3,'Thương mại điện tử & Thanh toán số','2026-09-09 22:18:43.049482',58),(19,'2026-09-09 22:18:43.051478','KDDL',45,3,'Khai phá dữ liệu lớn','2026-09-09 22:18:43.051478',58),(20,'2026-09-09 22:18:43.054468','CSDLNC',45,3,'Cơ sở dữ liệu nâng cao','2026-09-09 22:18:43.054468',58),(21,'2026-09-09 22:18:43.056464','HOCMAY',45,3,'Học máy & Ứng dụng','2026-09-09 22:18:43.056464',59),(22,'2026-09-09 22:18:43.057460','XLA',45,3,'Xử lý ảnh số & Thị giác máy','2026-09-09 22:18:43.057460',59),(23,'2026-09-09 22:18:43.058458','XLNNTN',45,3,'Xử lý ngôn ngữ tự nhiên','2026-09-09 22:18:43.058458',59),(24,'2026-09-09 22:18:43.059456','TTNTNC',45,3,'Trí tuệ nhân tạo nâng cao','2026-09-09 22:18:43.059456',59),(25,'2026-09-09 22:18:43.062447','KTDC',45,3,'Kinh tế vi mô & vĩ mô','2026-09-09 22:18:43.062447',60),(26,'2026-09-09 22:18:43.063445','QTKD',30,2,'Quản trị kinh doanh số','2026-09-09 22:18:43.063445',60),(27,'2026-09-09 22:18:43.065440','TCKT',45,3,'Tài chính doanh nghiệp','2026-09-09 22:18:43.065440',60),(28,'2026-09-09 22:18:43.066437','MKT',30,2,'Marketing căn bản & Digital','2026-09-09 22:18:43.066437',60),(29,'2026-09-10 00:20:07.117313','XLTHS',45,3,'Xử lý tín hiệu số','2026-09-10 00:20:07.117313',2),(30,'2026-09-10 00:20:07.161067','HTN',45,3,'Hệ thống nhúng','2026-09-10 00:20:07.161067',2),(31,'2026-09-10 00:20:07.199764','QAPM',45,3,'Quản lý dự án phần mềm','2026-09-10 00:20:07.200300',3),(32,'2026-09-10 00:20:07.223477','TKGD',30,2,'Thiết kế giao diện người dùng (UI/UX)','2026-09-10 00:20:07.223477',3),(33,'2026-09-10 00:20:07.267275','QTDL',45,3,'Quản trị cơ sở dữ liệu lớn','2026-09-10 00:20:07.267275',58),(34,'2026-09-10 00:20:07.285293','BI',45,3,'Hệ thống hỗ trợ ra quyết định & BI','2026-09-10 00:20:07.285293',58),(35,'2026-09-10 00:20:07.334924','NLP',45,3,'Xử lý ngôn ngữ tự nhiên','2026-09-10 00:20:07.335446',59),(36,'2026-09-10 00:20:07.353726','DL',45,3,'Học sâu & Mạng nơ-ron (Deep Learning)','2026-09-10 00:20:07.353726',59),(37,'2026-09-10 00:20:07.395616','KETOAN',45,3,'Nguyên lý kế toán & Tài chính','2026-09-10 00:20:07.395616',60);
/*!40000 ALTER TABLE `mon_hoc` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `nguoi_dung`
--

DROP TABLE IF EXISTS `nguoi_dung`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `nguoi_dung` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `enabled` bit(1) NOT NULL,
  `ho_ten` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `username` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `vai_tro` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `khoa_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_qry03hbhke7yllbwer3e3b1x1` (`username`),
  KEY `FK5mbh0oqwdipdmdfvro6rxbs4v` (`khoa_id`),
  CONSTRAINT `FK5mbh0oqwdipdmdfvro6rxbs4v` FOREIGN KEY (`khoa_id`) REFERENCES `khoa` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=35 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `nguoi_dung`
--

LOCK TABLES `nguoi_dung` WRITE;
/*!40000 ALTER TABLE `nguoi_dung` DISABLE KEYS */;
INSERT INTO `nguoi_dung` VALUES (1,'2026-09-09 20:25:22.164602','admin@edu.vn',_binary '','Quản trị viên','$2a$10$fmW7XgkSA5UmheM/zzaW5eQRjeC7bnFRHShMd3TCIHUSp/VCrPEbq','2026-09-09 20:25:22.164602','admin','ADMIN',NULL),(2,'2026-09-09 20:25:22.170614','truong.cntt@edu.vn',_binary '','Bùi Văn Trường','$2a$10$fmW7XgkSA5UmheM/zzaW5eQRjeC7bnFRHShMd3TCIHUSp/VCrPEbq','2026-09-09 23:00:22.587106','tk.cntt','TRUONG_KHOA',1),(3,'2026-09-09 20:25:22.176430','hoa.dtvt@edu.vn',_binary '','PGS.TS. Trần Thị Hoa','$2a$10$fmW7XgkSA5UmheM/zzaW5eQRjeC7bnFRHShMd3TCIHUSp/VCrPEbq','2026-09-09 23:00:22.656874','tk.dtvt','TRUONG_KHOA',2),(4,'2026-09-09 20:25:22.182586','le.an@edu.vn',_binary '','Lê Văn An','$2a$10$fmW7XgkSA5UmheM/zzaW5eQRjeC7bnFRHShMd3TCIHUSp/VCrPEbq','2026-09-09 20:25:22.182586','gv.an','GIANG_VIEN',1),(5,'2026-09-09 20:25:22.193352','pham.binh@edu.vn',_binary '','Phạm Thị Bình','$2a$10$fmW7XgkSA5UmheM/zzaW5eQRjeC7bnFRHShMd3TCIHUSp/VCrPEbq','2026-09-09 20:25:22.193352','gv.binh','GIANG_VIEN',1),(6,'2026-09-09 20:25:22.205083','hoang.cuong@edu.vn',_binary '','Hoàng Văn Cường','$2a$10$fmW7XgkSA5UmheM/zzaW5eQRjeC7bnFRHShMd3TCIHUSp/VCrPEbq','2026-09-09 20:25:22.205083','gv.cuong','GIANG_VIEN',1),(7,'2026-09-09 20:25:22.223339','nguyen.dung@edu.vn',_binary '','Nguyễn Thị Dung','$2a$10$fmW7XgkSA5UmheM/zzaW5eQRjeC7bnFRHShMd3TCIHUSp/VCrPEbq','2026-09-09 20:25:22.223339','gv.dung','GIANG_VIEN',2),(8,'2026-09-09 20:25:22.233427','tran.em@edu.vn',_binary '','Trần Văn Em','$2a$10$fmW7XgkSA5UmheM/zzaW5eQRjeC7bnFRHShMd3TCIHUSp/VCrPEbq','2026-09-09 20:25:22.233427','gv.em','GIANG_VIEN',1),(9,'2026-09-09 20:33:59.177942','user@edu.vn',_binary '','Người dùng Demo','$2a$10$c9ySrPMwB6eADBsPOZdcxuLfZwD24TU03gkRXlxsrAZwyPa0pd1sG','2026-09-09 20:33:59.177942','user','GIANG_VIEN',1),(10,'2026-09-09 21:59:36.789043','vu.huong@edu.vn',_binary '','TS. Vũ Thu Hương','$2a$10$o.OR9y9TxIeitDd8mBud9eFkAraJDFRir3epkqojl9KidKq8EqwqS','2026-09-09 21:59:36.789043','gv.huong','GIANG_VIEN',1),(11,'2026-09-09 21:59:36.874581','dang.khoa@edu.vn',_binary '','ThS. Đặng Đăng Khoa','$2a$10$o.OR9y9TxIeitDd8mBud9eFkAraJDFRir3epkqojl9KidKq8EqwqS','2026-09-09 21:59:36.874581','gv.khoa','GIANG_VIEN',1),(12,'2026-09-09 22:18:42.888064','hai.ktpm@edu.vn',_binary '','TS. Ngô Quang Hải','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.888064','tk.ktpm','TRUONG_KHOA',3),(13,'2026-09-09 22:18:42.928043','tam.httt@edu.vn',_binary '','PGS.TS. Bùi Minh Tâm','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.928043','tk.httt','TRUONG_KHOA',58),(14,'2026-09-09 22:18:42.932032','tuan.khmt@edu.vn',_binary '','GS.TS. Dương Quốc Tuấn','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.932032','tk.khmt','TRUONG_KHOA',59),(15,'2026-09-09 22:18:42.937019','tung.kttc@edu.vn',_binary '','TS. Đoàn Thanh Tùng','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.937019','tk.kttc','TRUONG_KHOA',60),(16,'2026-09-09 22:18:42.954972','hieu.dtvt@edu.vn',_binary '','ThS. Lưu Trọng Hiếu','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.954972','gv.hieu','GIANG_VIEN',2),(17,'2026-09-09 22:18:42.958962','quang.dtvt@edu.vn',_binary '','TS. Trịnh Xuân Quang','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.958962','gv.quang','GIANG_VIEN',2),(18,'2026-09-09 22:18:42.963949','linh.dtvt@edu.vn',_binary '','ThS. Bùi Thùy Linh','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.963949','gv.linh','GIANG_VIEN',2),(19,'2026-09-09 22:18:42.965943','minh.ktpm@edu.vn',_binary '','ThS. Nguyễn Văn Minh','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.965943','gv.minh','GIANG_VIEN',3),(20,'2026-09-09 22:18:42.969934','thanh.ktpm@edu.vn',_binary '','TS. Lê Thị Thanh','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.969934','gv.thanh','GIANG_VIEN',3),(21,'2026-09-09 22:18:42.973940','tuan.ktpm@edu.vn',_binary '','ThS. Đỗ Anh Tuấn','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.973940','gv.tuan','GIANG_VIEN',3),(22,'2026-09-09 22:18:42.977916','giang.ktpm@edu.vn',_binary '','ThS. Vũ Hương Giang','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.977916','gv.giang','GIANG_VIEN',3),(23,'2026-09-09 22:18:42.981930','phuong.httt@edu.vn',_binary '','TS. Trần Thu Phương','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.981930','gv.phuong','GIANG_VIEN',58),(24,'2026-09-09 22:18:42.984872','long.httt@edu.vn',_binary '','ThS. Vũ Hoàng Long','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.984872','gv.long','GIANG_VIEN',58),(25,'2026-09-09 22:18:42.987863','hien.httt@edu.vn',_binary '','ThS. Nguyễn Diệu Hiền','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.987863','gv.hien','GIANG_VIEN',58),(26,'2026-09-09 22:18:42.991913','duc.httt@edu.vn',_binary '','ThS. Trương Minh Đức','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.991913','gv.duc','GIANG_VIEN',58),(27,'2026-09-09 22:18:42.996008','viet.khmt@edu.vn',_binary '','TS. Hoàng Quốc Việt','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.996008','gv.viet','GIANG_VIEN',59),(28,'2026-09-09 22:18:42.998997','nga.khmt@edu.vn',_binary '','TS. Phạm Thiên Nga','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:42.998997','gv.nga','GIANG_VIEN',59),(29,'2026-09-09 22:18:43.003003','son.khmt@edu.vn',_binary '','ThS. Đinh Hồng Sơn','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:43.003003','gv.son','GIANG_VIEN',59),(30,'2026-09-09 22:18:43.005979','mai.khmt@edu.vn',_binary '','ThS. Tạ Tuyết Mai','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:43.005979','gv.mai','GIANG_VIEN',59),(31,'2026-09-09 22:18:43.007973','lan.kttc@edu.vn',_binary '','ThS. Mai Thị Lan','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:43.007973','gv.lan','GIANG_VIEN',60),(32,'2026-09-09 22:18:43.011963','trang.kttc@edu.vn',_binary '','TS. Nguyễn Quỳnh Trang','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:43.011963','gv.trang','GIANG_VIEN',60),(33,'2026-09-09 22:18:43.015953','dat.kttc@edu.vn',_binary '','ThS. Phan Quốc Đạt','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:43.015953','gv.dat','GIANG_VIEN',60),(34,'2026-09-09 22:18:43.018946','thao.kttc@edu.vn',_binary '','ThS. Nguyễn Phương Thảo','$2a$10$UgGeMorq16scw90HYHtB2uUC/Q.QbCuIxWveqnBHUrsVKvBaWuP6a','2026-09-09 22:18:43.018946','gv.thao','GIANG_VIEN',60);
/*!40000 ALTER TABLE `nguoi_dung` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `phan_cong`
--

DROP TABLE IF EXISTS `phan_cong`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `phan_cong` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `ghi_chu` text COLLATE utf8mb4_unicode_ci,
  `gio_chuan_snapshot` double DEFAULT NULL,
  `he_so_snapshot` double DEFAULT NULL,
  `ngay_duyet` datetime(6) DEFAULT NULL,
  `ngay_phan_cong` datetime(6) DEFAULT NULL,
  `trang_thai` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `giang_vien_id` bigint NOT NULL,
  `hoc_ky_id` bigint NOT NULL,
  `lop_hoc_phan_id` bigint NOT NULL,
  `nguoi_duyet_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKf8bughe2bru83vvp8vjsw8nis` (`giang_vien_id`),
  KEY `FKomu3t6aar05uvq5s94b95yfeh` (`hoc_ky_id`),
  KEY `FK5nv1afwft6xsv50yypvy68uhq` (`lop_hoc_phan_id`),
  KEY `FKev5f2uavf5f7wg195ylmms2kn` (`nguoi_duyet_id`),
  CONSTRAINT `FK5nv1afwft6xsv50yypvy68uhq` FOREIGN KEY (`lop_hoc_phan_id`) REFERENCES `lop_hoc_phan` (`id`),
  CONSTRAINT `FKev5f2uavf5f7wg195ylmms2kn` FOREIGN KEY (`nguoi_duyet_id`) REFERENCES `nguoi_dung` (`id`),
  CONSTRAINT `FKf8bughe2bru83vvp8vjsw8nis` FOREIGN KEY (`giang_vien_id`) REFERENCES `giang_vien` (`id`),
  CONSTRAINT `FKomu3t6aar05uvq5s94b95yfeh` FOREIGN KEY (`hoc_ky_id`) REFERENCES `hoc_ky` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=109 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `phan_cong`
--

LOCK TABLES `phan_cong` WRITE;
/*!40000 ALTER TABLE `phan_cong` DISABLE KEYS */;
INSERT INTO `phan_cong` VALUES (1,'2026-09-09 21:59:37.312827','Phân công chính thức kỳ 2',54,1.2,'2026-09-09 21:59:37.310832','2026-09-09 21:59:37.310832','DA_DUYET','2026-09-09 21:59:37.312827',1,59,9,2),(2,'2026-09-09 21:59:37.343130','Phân công lớp nhóm 2',45,1,'2026-09-09 21:59:37.343130','2026-09-09 21:59:37.343130','DA_DUYET','2026-09-09 21:59:37.343130',1,59,10,2),(3,'2026-09-09 21:59:37.348279','Phân công dạy thực hành web',54,1.2,'2026-09-09 21:59:37.348279','2026-09-09 21:59:37.348279','DA_DUYET','2026-09-09 21:59:37.348279',1,59,20,2),(4,'2026-09-09 21:59:37.354266','Phân công lớp cơ sở dữ liệu',54,1.2,'2026-09-09 21:59:37.354266','2026-09-09 21:59:37.354266','DA_DUYET','2026-09-09 21:59:37.354266',2,59,12,2),(5,'2026-09-09 21:59:37.358797','Phân công lớp CSDL nhóm 2',54,1.2,'2026-09-09 21:59:37.358797','2026-09-09 21:59:37.358797','DA_DUYET','2026-09-09 21:59:37.358797',2,59,13,2),(6,'2026-09-09 21:59:37.367774','Phân công PTTKHT',36,1.2,'2026-09-09 21:59:37.367774','2026-09-09 21:59:37.367774','DA_DUYET','2026-09-09 21:59:37.367774',2,59,16,2),(7,'2026-09-09 21:59:37.373758','Phân công CTDL',54,1.2,'2026-09-09 21:59:37.373758','2026-09-09 21:59:37.373758','DA_DUYET','2026-09-09 21:59:37.373758',3,59,14,2),(8,'2026-09-09 21:59:37.379022','Phân công CTDL nhóm 2',54,1.2,'2026-09-09 21:59:37.379022','2026-09-09 21:59:37.379022','DA_DUYET','2026-09-09 21:59:37.379022',3,59,15,2),(9,'2026-09-09 21:59:37.383846','Phân công môn chuyên sâu TTNT',45,1,'2026-09-09 21:59:37.383846','2026-09-09 21:59:37.383846','DA_DUYET','2026-09-09 21:59:37.383846',3,59,19,2),(10,'2026-09-09 21:59:37.391826','Lớp đông hội trường',62.99999999999999,1.4,'2026-09-09 21:59:37.391826','2026-09-09 21:59:37.391826','DA_DUYET','2026-09-09 21:59:37.391826',3,59,11,2),(11,'2026-09-09 21:59:37.505570','Phân công chuẩn',30,1,'2026-09-09 21:59:37.505570','2026-09-09 21:59:37.505570','DA_DUYET','2026-09-09 21:59:37.505570',5,59,17,2),(12,'2026-09-09 21:59:37.510556','Dự kiến phân công',30,1,NULL,'2026-09-09 21:59:37.509559','NHAP','2026-09-09 21:59:37.510556',5,59,22,NULL),(13,'2026-09-09 21:59:37.516540','Phân công chuyên môn ATTT',54,1.2,'2026-09-09 21:59:37.516540','2026-09-09 21:59:37.516540','DA_DUYET','2026-09-09 21:59:37.516540',9,59,18,2),(14,'2026-09-09 21:59:37.522672','Phân công thực hành web nhóm 2',54,1.2,'2026-09-09 21:59:37.522672','2026-09-09 21:59:37.522672','DA_DUYET','2026-09-09 21:59:37.522672',10,59,21,2),(15,'2026-09-09 21:59:37.528641','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-09 21:59:37.527645','2026-09-09 21:59:37.527645','DA_DUYET','2026-09-09 21:59:37.528641',1,3,24,2),(16,'2026-09-09 21:59:37.533628','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-09 21:59:37.533628','2026-09-09 21:59:37.533628','DA_DUYET','2026-09-09 21:59:37.533628',2,3,25,2),(17,'2026-09-09 21:59:37.539616','Kỳ 1 năm học 2025-2026',30,1,'2026-09-09 21:59:37.539616','2026-09-09 21:59:37.539616','DA_DUYET','2026-09-09 21:59:37.539616',5,3,26,2),(18,'2026-09-09 21:59:37.543064','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-09 21:59:37.543064','2026-09-09 21:59:37.543064','DA_DUYET','2026-09-09 21:59:37.543064',9,3,27,2),(19,'2026-09-09 21:59:37.547788','Kỳ 1 năm học 2025-2026',45,1,'2026-09-09 21:59:37.547788','2026-09-09 21:59:37.547788','DA_DUYET','2026-09-09 21:59:37.547788',3,3,28,2),(20,'2026-09-09 21:59:37.551771','Học kỳ 2 2024-2025',54,1.2,'2026-09-09 21:59:37.551771','2026-09-09 21:59:37.551771','DA_DUYET','2026-09-09 21:59:37.551771',1,2,1,2),(21,'2026-09-09 21:59:37.556732','Học kỳ 2 2024-2025',45,1,'2026-09-09 21:59:37.556732','2026-09-09 21:59:37.556732','DA_DUYET','2026-09-09 21:59:37.556732',1,2,2,2),(22,'2026-09-09 21:59:37.559442','Học kỳ 2 2024-2025',54,1.2,'2026-09-09 21:59:37.559442','2026-09-09 21:59:37.559442','DA_DUYET','2026-09-09 21:59:37.559442',2,2,3,2),(23,'2026-09-09 21:59:37.572410','Học kỳ 2 2024-2025',54,1.2,'2026-09-09 21:59:37.571413','2026-09-09 21:59:37.571413','DA_DUYET','2026-09-09 21:59:37.572410',2,2,4,2),(24,'2026-09-09 21:59:37.586378','Học kỳ 2 2024-2025',36,1.2,'2026-09-09 21:59:37.586378','2026-09-09 21:59:37.586378','DA_DUYET','2026-09-09 21:59:37.586378',5,2,5,2),(25,'2026-09-09 21:59:37.591360','Học kỳ 2 2024-2025',54,1.2,'2026-09-09 21:59:37.591360','2026-09-09 21:59:37.591360','DA_DUYET','2026-09-09 21:59:37.591360',9,2,7,2),(26,'2026-09-09 21:59:37.597357','Học kỳ 2 2024-2025',45,1,'2026-09-09 21:59:37.597357','2026-09-09 21:59:37.597357','DA_DUYET','2026-09-09 21:59:37.597357',3,2,8,2),(27,'2026-09-09 22:19:41.742988','Phân công chính thức kỳ 2',54,1.2,'2026-09-09 22:19:41.742988','2026-09-09 22:19:41.742988','DA_DUYET','2026-09-09 22:19:41.742988',4,59,23,2),(28,'2026-09-09 22:19:41.755956','Phân công chuyên đề IoT',54,1.2,'2026-09-09 22:19:41.755956','2026-09-09 22:19:41.755956','DA_DUYET','2026-09-09 22:19:41.755956',15,59,29,2),(29,'2026-09-09 22:19:41.768554','Phân công kiểm thử phần mềm',36,1.2,'2026-09-09 22:19:41.768554','2026-09-09 22:19:41.768554','DA_DUYET','2026-09-09 22:19:41.768554',18,59,30,2),(30,'2026-09-09 22:19:41.780905','Phân công kiến trúc phần mềm',54,1.2,'2026-09-09 22:19:41.780905','2026-09-09 22:19:41.780905','DA_DUYET','2026-09-09 22:19:41.780905',19,59,31,2),(31,'2026-09-09 22:19:41.793443','Phân công hệ thống ERP',54,1.2,'2026-09-09 22:19:41.792443','2026-09-09 22:19:41.792443','DA_DUYET','2026-09-09 22:19:41.793443',22,59,32,2),(32,'2026-09-09 22:19:41.801032','Phân công thương mại điện tử',54,1.2,'2026-09-09 22:19:41.801032','2026-09-09 22:19:41.801032','DA_DUYET','2026-09-09 22:19:41.801032',23,59,33,2),(33,'2026-09-09 22:19:41.816990','Phân công học máy',54,1.2,'2026-09-09 22:19:41.816990','2026-09-09 22:19:41.816990','DA_DUYET','2026-09-09 22:19:41.816990',26,59,34,2),(34,'2026-09-09 22:19:41.823979','Phân công xử lý ảnh',45,1,'2026-09-09 22:19:41.823979','2026-09-09 22:19:41.823979','DA_DUYET','2026-09-09 22:19:41.823979',27,59,35,2),(35,'2026-09-09 22:19:41.845187','Phân công kinh tế đại cương',54,1.2,'2026-09-09 22:19:41.844598','2026-09-09 22:19:41.844598','DA_DUYET','2026-09-09 22:19:41.845187',30,59,36,2),(36,'2026-09-09 22:19:41.860025','Phân công quản trị KD số',36,1.2,'2026-09-09 22:19:41.859028','2026-09-09 22:19:41.859028','DA_DUYET','2026-09-09 22:19:41.860025',31,59,37,2),(37,'2026-09-10 00:20:08.350946','Phân công lớp Java nhóm 4',54,1.2,'2026-09-10 00:20:08.349950','2026-09-10 00:20:08.349950','DA_DUYET','2026-09-10 00:20:08.350946',10,59,38,2),(38,'2026-09-10 00:20:08.361915','Phân công lớp CSDL nhóm 3',45,1,'2026-09-10 00:20:08.361915','2026-09-10 00:20:08.361915','DA_DUYET','2026-09-10 00:20:08.361915',10,59,39,2),(39,'2026-09-10 00:20:08.401809','Phân công mạng MT nhóm 2',54,1.2,'2026-09-10 00:20:08.401809','2026-09-10 00:20:08.401809','DA_DUYET','2026-09-10 00:20:08.401809',4,59,40,3),(40,'2026-09-10 00:20:08.410812','Phân công xử lý tín hiệu',54,1.2,'2026-09-10 00:20:08.410812','2026-09-10 00:20:08.410812','DA_DUYET','2026-09-10 00:20:08.410812',4,59,45,3),(41,'2026-09-10 00:20:08.420785','Phân công nhóm 3',54,1.2,'2026-09-10 00:20:08.420785','2026-09-10 00:20:08.420785','DA_DUYET','2026-09-10 00:20:08.420785',15,59,41,3),(42,'2026-09-10 00:20:08.434749','Phân công chuyên đề IoT 2',54,1.2,'2026-09-10 00:20:08.434749','2026-09-10 00:20:08.434749','DA_DUYET','2026-09-10 00:20:08.434749',15,59,43,3),(43,'2026-09-10 00:20:08.442727','Phân công hệ thống nhúng 1',54,1.2,'2026-09-10 00:20:08.442727','2026-09-10 00:20:08.442727','DA_DUYET','2026-09-10 00:20:08.442727',15,59,47,3),(44,'2026-09-10 00:20:08.451716','Phân công hệ thống nhúng lớp đông',62.99999999999999,1.4,'2026-09-10 00:20:08.451716','2026-09-10 00:20:08.450710','DA_DUYET','2026-09-10 00:20:08.451716',15,59,48,3),(45,'2026-09-10 00:20:08.462459','Phân công IoT nhóm 3',45,1,'2026-09-10 00:20:08.461462','2026-09-10 00:20:08.461462','DA_DUYET','2026-09-10 00:20:08.462459',16,59,44,3),(46,'2026-09-10 00:20:08.483379','Phân công XLTHS nhóm 2',54,1.2,'2026-09-10 00:20:08.482380','2026-09-10 00:20:08.482380','DA_DUYET','2026-09-10 00:20:08.483379',16,59,46,3),(47,'2026-09-10 00:20:08.500331','Phân công HTN nhóm 3',54,1.2,'2026-09-10 00:20:08.500331','2026-09-10 00:20:08.500331','DA_DUYET','2026-09-10 00:20:08.500331',16,59,49,3),(48,'2026-09-10 00:20:08.509309','Phân công MMT nhóm 4',45,1,'2026-09-10 00:20:08.509309','2026-09-10 00:20:08.509309','DA_DUYET','2026-09-10 00:20:08.509309',17,59,42,3),(49,'2026-09-10 00:20:08.541223','Phân công kiểm thử PM 2',36,1.2,'2026-09-10 00:20:08.540225','2026-09-10 00:20:08.540225','DA_DUYET','2026-09-10 00:20:08.541223',18,59,50,12),(50,'2026-09-10 00:20:08.550229','Phân công thiết kế UI/UX 1',36,1.2,'2026-09-10 00:20:08.549200','2026-09-10 00:20:08.549200','DA_DUYET','2026-09-10 00:20:08.550229',18,59,58,12),(51,'2026-09-10 00:20:08.562165','Phân công kiểm thử nhóm 3',36,1.2,'2026-09-10 00:20:08.562165','2026-09-10 00:20:08.562165','DA_DUYET','2026-09-10 00:20:08.562165',19,59,51,12),(52,'2026-09-10 00:20:08.578123','Phân công kiến trúc PM 2',54,1.2,'2026-09-10 00:20:08.578123','2026-09-10 00:20:08.578123','DA_DUYET','2026-09-10 00:20:08.578123',19,59,53,12),(53,'2026-09-10 00:20:08.587103','Phân công quản lý DA 1',54,1.2,'2026-09-10 00:20:08.586135','2026-09-10 00:20:08.586135','DA_DUYET','2026-09-10 00:20:08.587103',19,59,55,12),(54,'2026-09-10 00:20:08.595109','Phân công quản lý DA lớp đông',62.99999999999999,1.4,'2026-09-10 00:20:08.595109','2026-09-10 00:20:08.595109','DA_DUYET','2026-09-10 00:20:08.595109',19,59,56,12),(55,'2026-09-10 00:20:08.604085','Phân công kiến trúc PM 3',45,1,'2026-09-10 00:20:08.604085','2026-09-10 00:20:08.604085','DA_DUYET','2026-09-10 00:20:08.604085',20,59,54,12),(56,'2026-09-10 00:20:08.613029','Phân công quản lý dự án 3',54,1.2,'2026-09-10 00:20:08.613029','2026-09-10 00:20:08.613029','DA_DUYET','2026-09-10 00:20:08.613029',20,59,57,12),(57,'2026-09-10 00:20:08.622037','Phân công UI/UX nhóm 2',36,1.2,'2026-09-10 00:20:08.622037','2026-09-10 00:20:08.622037','DA_DUYET','2026-09-10 00:20:08.622037',20,59,59,12),(58,'2026-09-10 00:20:08.635827','Phân công kiểm thử PM nhóm 4',30,1,'2026-09-10 00:20:08.635827','2026-09-10 00:20:08.635827','DA_DUYET','2026-09-10 00:20:08.635827',21,59,52,12),(59,'2026-09-10 00:20:08.666717','Phân công hệ thống ERP 2',54,1.2,'2026-09-10 00:20:08.665716','2026-09-10 00:20:08.665716','DA_DUYET','2026-09-10 00:20:08.666717',22,59,60,13),(60,'2026-09-10 00:20:08.676686','Phân công BI 1',54,1.2,'2026-09-10 00:20:08.675688','2026-09-10 00:20:08.675688','DA_DUYET','2026-09-10 00:20:08.676686',22,59,68,13),(61,'2026-09-10 00:20:08.686659','Phân công ERP nhóm 3',54,1.2,'2026-09-10 00:20:08.685662','2026-09-10 00:20:08.685662','DA_DUYET','2026-09-10 00:20:08.686659',23,59,61,13),(62,'2026-09-10 00:20:08.700622','Phân công TMĐT 2',54,1.2,'2026-09-10 00:20:08.700622','2026-09-10 00:20:08.700622','DA_DUYET','2026-09-10 00:20:08.700622',23,59,63,13),(63,'2026-09-10 00:20:08.710627','Phân công quản trị CSDL lớn 1',54,1.2,'2026-09-10 00:20:08.709629','2026-09-10 00:20:08.709629','DA_DUYET','2026-09-10 00:20:08.710627',23,59,65,13),(64,'2026-09-10 00:20:08.720569','Phân công quản trị CSDL lớn 2',62.99999999999999,1.4,'2026-09-10 00:20:08.719571','2026-09-10 00:20:08.719571','DA_DUYET','2026-09-10 00:20:08.720569',23,59,66,13),(65,'2026-09-10 00:20:08.751522','Phân công TMĐT nhóm 3',45,1,'2026-09-10 00:20:08.751522','2026-09-10 00:20:08.751522','DA_DUYET','2026-09-10 00:20:08.751522',24,59,64,13),(66,'2026-09-10 00:20:08.762486','Phân công QTDL nhóm 3',54,1.2,'2026-09-10 00:20:08.762486','2026-09-10 00:20:08.762486','DA_DUYET','2026-09-10 00:20:08.762486',24,59,67,13),(67,'2026-09-10 00:20:08.771463','Phân công BI nhóm 2',54,1.2,'2026-09-10 00:20:08.771463','2026-09-10 00:20:08.771463','DA_DUYET','2026-09-10 00:20:08.771463',24,59,69,13),(68,'2026-09-10 00:20:08.779442','Phân công ERP nhóm 4',45,1,'2026-09-10 00:20:08.779442','2026-09-10 00:20:08.779442','DA_DUYET','2026-09-10 00:20:08.779442',25,59,62,13),(69,'2026-09-10 00:20:08.821336','Phân công học máy ứng dụng 2',54,1.2,'2026-09-10 00:20:08.820337','2026-09-10 00:20:08.820337','DA_DUYET','2026-09-10 00:20:08.821336',26,59,70,14),(70,'2026-09-10 00:20:08.829309','Phân công NLP 1',54,1.2,'2026-09-10 00:20:08.829309','2026-09-10 00:20:08.829309','DA_DUYET','2026-09-10 00:20:08.829309',26,59,75,14),(71,'2026-09-10 00:20:08.838255','Phân công học máy nhóm 3',54,1.2,'2026-09-10 00:20:08.838255','2026-09-10 00:20:08.838255','DA_DUYET','2026-09-10 00:20:08.838255',27,59,71,14),(72,'2026-09-10 00:20:08.855240','Phân công xử lý ảnh 2',54,1.2,'2026-09-10 00:20:08.855240','2026-09-10 00:20:08.855240','DA_DUYET','2026-09-10 00:20:08.855240',27,59,73,14),(73,'2026-09-10 00:20:08.865182','Phân công học sâu 1',54,1.2,'2026-09-10 00:20:08.865182','2026-09-10 00:20:08.865182','DA_DUYET','2026-09-10 00:20:08.865182',27,59,77,14),(74,'2026-09-10 00:20:08.876153','Phân công học sâu 2',62.99999999999999,1.4,'2026-09-10 00:20:08.876153','2026-09-10 00:20:08.876153','DA_DUYET','2026-09-10 00:20:08.876153',27,59,78,14),(75,'2026-09-10 00:20:08.884134','Phân công xử lý ảnh 3',45,1,'2026-09-10 00:20:08.884134','2026-09-10 00:20:08.884134','DA_DUYET','2026-09-10 00:20:08.884134',28,59,74,14),(76,'2026-09-10 00:20:08.894115','Phân công NLP nhóm 2',54,1.2,'2026-09-10 00:20:08.894115','2026-09-10 00:20:08.894115','DA_DUYET','2026-09-10 00:20:08.894115',28,59,76,14),(77,'2026-09-10 00:20:08.904120','Phân công học sâu nhóm 3',54,1.2,'2026-09-10 00:20:08.903090','2026-09-10 00:20:08.903090','DA_DUYET','2026-09-10 00:20:08.904120',28,59,79,14),(78,'2026-09-10 00:20:08.913099','Phân công học máy nhóm 4',45,1,'2026-09-10 00:20:08.913099','2026-09-10 00:20:08.913099','DA_DUYET','2026-09-10 00:20:08.913099',29,59,72,14),(79,'2026-09-10 00:20:08.946380','Phân công kinh tế đại cương 2',54,1.2,'2026-09-10 00:20:08.946380','2026-09-10 00:20:08.946380','DA_DUYET','2026-09-10 00:20:08.946380',30,59,80,15),(80,'2026-09-10 00:20:08.955355','Phân công kế toán 1',54,1.2,'2026-09-10 00:20:08.954391','2026-09-10 00:20:08.954391','DA_DUYET','2026-09-10 00:20:08.955355',30,59,85,15),(81,'2026-09-10 00:20:08.963361','Phân công kinh tế nhóm 3',54,1.2,'2026-09-10 00:20:08.963361','2026-09-10 00:20:08.963361','DA_DUYET','2026-09-10 00:20:08.963361',31,59,81,15),(82,'2026-09-10 00:20:09.008945','Phân công quản trị KD 2',36,1.2,'2026-09-10 00:20:09.007948','2026-09-10 00:20:09.007948','DA_DUYET','2026-09-10 00:20:09.008945',31,59,83,15),(83,'2026-09-10 00:20:09.022906','Phân công marketing số 1',36,1.2,'2026-09-10 00:20:09.021909','2026-09-10 00:20:09.021909','DA_DUYET','2026-09-10 00:20:09.022906',31,59,87,15),(84,'2026-09-10 00:20:09.037359','Phân công marketing số 2',42,1.4,'2026-09-10 00:20:09.037359','2026-09-10 00:20:09.037359','DA_DUYET','2026-09-10 00:20:09.037359',31,59,88,15),(85,'2026-09-10 00:20:09.051327','Phân công quản trị KD 3',30,1,'2026-09-10 00:20:09.050327','2026-09-10 00:20:09.050327','DA_DUYET','2026-09-10 00:20:09.051327',32,59,84,15),(86,'2026-09-10 00:20:09.070273','Phân công kế toán 2',54,1.2,'2026-09-10 00:20:09.069285','2026-09-10 00:20:09.069285','DA_DUYET','2026-09-10 00:20:09.070273',32,59,86,15),(87,'2026-09-10 00:20:09.088224','Phân công marketing số 3',36,1.2,'2026-09-10 00:20:09.088224','2026-09-10 00:20:09.088224','DA_DUYET','2026-09-10 00:20:09.088224',32,59,89,15),(88,'2026-09-10 00:20:09.112421','Phân công kinh tế đại cương 4',45,1,'2026-09-10 00:20:09.112421','2026-09-10 00:20:09.112421','DA_DUYET','2026-09-10 00:20:09.112421',33,59,82,15),(89,'2026-09-10 00:20:09.170282','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-10 00:20:09.170282','2026-09-10 00:20:09.170282','DA_DUYET','2026-09-10 00:20:09.170282',4,3,90,3),(90,'2026-09-10 00:20:09.179258','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-10 00:20:09.179258','2026-09-10 00:20:09.179258','DA_DUYET','2026-09-10 00:20:09.179258',15,3,91,3),(91,'2026-09-10 00:20:09.190232','Kỳ 1 năm học 2025-2026',36,1.2,'2026-09-10 00:20:09.190232','2026-09-10 00:20:09.190232','DA_DUYET','2026-09-10 00:20:09.190232',18,3,92,12),(92,'2026-09-10 00:20:09.202196','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-10 00:20:09.202196','2026-09-10 00:20:09.202196','DA_DUYET','2026-09-10 00:20:09.202196',19,3,93,12),(93,'2026-09-10 00:20:09.215167','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-10 00:20:09.215167','2026-09-10 00:20:09.215167','DA_DUYET','2026-09-10 00:20:09.215167',22,3,94,13),(94,'2026-09-10 00:20:09.255037','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-10 00:20:09.254891','2026-09-10 00:20:09.254387','DA_DUYET','2026-09-10 00:20:09.255037',23,3,95,13),(95,'2026-09-10 00:20:09.277885','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-10 00:20:09.277885','2026-09-10 00:20:09.277885','DA_DUYET','2026-09-10 00:20:09.277885',26,3,96,14),(96,'2026-09-10 00:20:09.287859','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-10 00:20:09.287859','2026-09-10 00:20:09.287859','DA_DUYET','2026-09-10 00:20:09.287859',27,3,97,14),(97,'2026-09-10 00:20:09.295836','Kỳ 1 năm học 2025-2026',54,1.2,'2026-09-10 00:20:09.295836','2026-09-10 00:20:09.295836','DA_DUYET','2026-09-10 00:20:09.295836',30,3,98,15),(98,'2026-09-10 00:20:09.311796','Kỳ 1 năm học 2025-2026',36,1.2,'2026-09-10 00:20:09.310799','2026-09-10 00:20:09.310799','DA_DUYET','2026-09-10 00:20:09.311796',31,3,99,15),(99,'2026-09-10 00:20:09.361661','Học kỳ 2 2024-2025',54,1.2,'2026-09-10 00:20:09.361661','2026-09-10 00:20:09.361661','DA_DUYET','2026-09-10 00:20:09.361661',4,2,100,3),(100,'2026-09-10 00:20:09.370637','Học kỳ 2 2024-2025',54,1.2,'2026-09-10 00:20:09.370637','2026-09-10 00:20:09.370637','DA_DUYET','2026-09-10 00:20:09.370637',15,2,101,3),(101,'2026-09-10 00:20:09.379613','Học kỳ 2 2024-2025',36,1.2,'2026-09-10 00:20:09.379613','2026-09-10 00:20:09.379613','DA_DUYET','2026-09-10 00:20:09.379613',18,2,102,12),(102,'2026-09-10 00:20:09.392580','Học kỳ 2 2024-2025',54,1.2,'2026-09-10 00:20:09.392580','2026-09-10 00:20:09.392580','DA_DUYET','2026-09-10 00:20:09.392580',19,2,103,12),(103,'2026-09-10 00:20:09.403549','Học kỳ 2 2024-2025',54,1.2,'2026-09-10 00:20:09.403549','2026-09-10 00:20:09.403549','DA_DUYET','2026-09-10 00:20:09.403549',22,2,104,13),(104,'2026-09-10 00:20:09.414199','Học kỳ 2 2024-2025',54,1.2,'2026-09-10 00:20:09.414199','2026-09-10 00:20:09.414199','DA_DUYET','2026-09-10 00:20:09.414199',23,2,105,13),(105,'2026-09-10 00:20:09.425175','Học kỳ 2 2024-2025',54,1.2,'2026-09-10 00:20:09.425175','2026-09-10 00:20:09.425175','DA_DUYET','2026-09-10 00:20:09.425175',26,2,106,14),(106,'2026-09-10 00:20:09.435969','Học kỳ 2 2024-2025',54,1.2,'2026-09-10 00:20:09.435969','2026-09-10 00:20:09.435969','DA_DUYET','2026-09-10 00:20:09.435969',27,2,107,14),(107,'2026-09-10 00:20:09.457239','Học kỳ 2 2024-2025',54,1.2,'2026-09-10 00:20:09.456294','2026-09-10 00:20:09.456294','DA_DUYET','2026-09-10 00:20:09.457239',30,2,108,15),(108,'2026-09-10 00:20:09.467214','Học kỳ 2 2024-2025',36,1.2,'2026-09-10 00:20:09.466215','2026-09-10 00:20:09.466215','DA_DUYET','2026-09-10 00:20:09.467214',31,2,109,15);
/*!40000 ALTER TABLE `phan_cong` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping events for database 'quanlygiaoduc'
--

--
-- Dumping routines for database 'quanlygiaoduc'
--
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-09-10  0:54:34
