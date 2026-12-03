-- --------------------------------------------------------
-- 호스트:                          127.0.0.1
-- 서버 버전:                        10.11.18-MariaDB - MariaDB Server
-- 서버 OS:                        Win64
-- HeidiSQL 버전:                  12.17.0.7270
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- kiosk_db 데이터베이스 구조 내보내기
CREATE DATABASE IF NOT EXISTS `kiosk_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;
USE `kiosk_db`;

-- 테이블 kiosk_db.tbl_menu 구조 내보내기
CREATE TABLE IF NOT EXISTS `tbl_menu` (
  `menu_no` int(11) NOT NULL AUTO_INCREMENT COMMENT '메뉴 고유 번호',
  `menu_name` varchar(50) NOT NULL COMMENT '메뉴명',
  `menu_price` int(11) NOT NULL COMMENT '메뉴 가격',
  `menu_info` varchar(500) DEFAULT NULL COMMENT '메뉴 정보',
  `menu_category_no` int(11) NOT NULL COMMENT '메뉴 카테고리 번호',
  `menu_image` varchar(200) DEFAULT NULL COMMENT '메뉴 이미지',
  PRIMARY KEY (`menu_no`),
  KEY `fk_menu_category` (`menu_category_no`),
  CONSTRAINT `fk_menu_category` FOREIGN KEY (`menu_category_no`) REFERENCES `tbl_menu_category` (`menu_category_no`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='메뉴 테이블';

-- 내보낼 데이터가 선택되어 있지 않습니다.

-- 테이블 kiosk_db.tbl_menu_category 구조 내보내기
CREATE TABLE IF NOT EXISTS `tbl_menu_category` (
  `menu_category_no` int(11) NOT NULL AUTO_INCREMENT,
  `menu_category_name` varchar(50) NOT NULL,
  PRIMARY KEY (`menu_category_no`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 내보낼 데이터가 선택되어 있지 않습니다.

-- 테이블 kiosk_db.tbl_menu_option_value 구조 내보내기
CREATE TABLE IF NOT EXISTS `tbl_menu_option_value` (
  `menu_no` int(11) NOT NULL,
  `option_value_no` int(11) NOT NULL,
  `extra_price` int(11) NOT NULL DEFAULT 0,
  PRIMARY KEY (`menu_no`,`option_value_no`),
  KEY `option_value_no` (`option_value_no`),
  CONSTRAINT `tbl_menu_option_value_ibfk_1` FOREIGN KEY (`menu_no`) REFERENCES `tbl_menu` (`menu_no`),
  CONSTRAINT `tbl_menu_option_value_ibfk_2` FOREIGN KEY (`option_value_no`) REFERENCES `tbl_option_value` (`option_value_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 내보낼 데이터가 선택되어 있지 않습니다.

-- 테이블 kiosk_db.tbl_option_value 구조 내보내기
CREATE TABLE IF NOT EXISTS `tbl_option_value` (
  `option_value_no` int(11) NOT NULL AUTO_INCREMENT,
  `option_type` varchar(50) NOT NULL COMMENT '옵션 종류',
  `option_value` varchar(50) NOT NULL COMMENT '옵션 상세 값',
  PRIMARY KEY (`option_value_no`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 내보낼 데이터가 선택되어 있지 않습니다.

-- 테이블 kiosk_db.tbl_order 구조 내보내기
CREATE TABLE IF NOT EXISTS `tbl_order` (
  `order_no` int(11) NOT NULL AUTO_INCREMENT COMMENT '주문 고유 번호',
  `order_time` datetime DEFAULT current_timestamp() COMMENT '주문 접수 일시',
  `total_price` int(11) DEFAULT NULL COMMENT '주문 총 결제 금액',
  `order_status` varchar(50) NOT NULL DEFAULT '주문 접수 완료',
  PRIMARY KEY (`order_no`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='주문 기본 정보';

-- 내보낼 데이터가 선택되어 있지 않습니다.

-- 테이블 kiosk_db.tbl_order_detail 구조 내보내기
CREATE TABLE IF NOT EXISTS `tbl_order_detail` (
  `detail_no` int(11) NOT NULL AUTO_INCREMENT COMMENT '주문 상세 고유 번호',
  `order_no` int(11) DEFAULT NULL COMMENT '주문 번호',
  `menu_no` int(11) DEFAULT NULL COMMENT '메뉴 번호',
  `menu_name` varchar(50) NOT NULL COMMENT '주문 당시 메뉴명',
  `menu_price` int(11) DEFAULT NULL COMMENT '주문 당시 메뉴 가격',
  `quantity` int(11) DEFAULT NULL COMMENT '	주문 수량',
  PRIMARY KEY (`detail_no`),
  KEY `order_no` (`order_no`),
  CONSTRAINT `tbl_order_detail_ibfk_1` FOREIGN KEY (`order_no`) REFERENCES `tbl_order` (`order_no`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='주문 상세 정보';

-- 내보낼 데이터가 선택되어 있지 않습니다.

-- 테이블 kiosk_db.tbl_order_option 구조 내보내기
CREATE TABLE IF NOT EXISTS `tbl_order_option` (
  `option_no` int(11) NOT NULL AUTO_INCREMENT COMMENT '주문 옵션 고유 번호',
  `detail_no` int(11) DEFAULT NULL COMMENT '주문 상세 번호',
  `option_value_no` int(11) DEFAULT NULL COMMENT '메뉴 옵션 값 번호',
  `option_type` varchar(50) NOT NULL COMMENT '선택 옵션 유형',
  `option_value` varchar(50) NOT NULL COMMENT '선택 옵션 값',
  `extra_price` int(11) DEFAULT NULL COMMENT '옵션 추가 금액',
  PRIMARY KEY (`option_no`),
  KEY `detail_no` (`detail_no`),
  CONSTRAINT `tbl_order_option_ibfk_1` FOREIGN KEY (`detail_no`) REFERENCES `tbl_order_detail` (`detail_no`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='주문 옵션 정보';

-- 내보낼 데이터가 선택되어 있지 않습니다.

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
