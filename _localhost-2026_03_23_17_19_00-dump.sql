-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: badminton_app
-- ------------------------------------------------------
-- Server version	8.0.41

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

--
-- Table structure for table `court_booking_locks`
--

DROP TABLE IF EXISTS `court_booking_locks`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `court_booking_locks` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `court_court_id` bigint NOT NULL COMMENT '场地ID',
  `court_id` bigint DEFAULT NULL COMMENT '球馆 ID',
  `booking_date` date NOT NULL COMMENT '预约日期',
  `start_time` time NOT NULL COMMENT '开始时间',
  `end_time` time NOT NULL COMMENT '结束时间',
  `user_id` bigint NOT NULL COMMENT '锁定用户ID',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `status` int DEFAULT '0' COMMENT '状态（0:待支付，1:已支付，2:已取消/过期）',
  `order_no` varchar(100) DEFAULT NULL COMMENT '订单号',
  `total_price` decimal(10,2) DEFAULT NULL COMMENT '订单总价',
  `lock_time` datetime DEFAULT NULL COMMENT '锁定时间',
  `expire_time` datetime DEFAULT NULL COMMENT '过期时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_booking_lock` (`court_court_id`,`booking_date`,`start_time`),
  UNIQUE KEY `uk_court_time` (`court_court_id`,`booking_date`,`start_time`,`end_time`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='锁单表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `court_booking_locks`
--

LOCK TABLES `court_booking_locks` WRITE;
/*!40000 ALTER TABLE `court_booking_locks` DISABLE KEYS */;
INSERT INTO `court_booking_locks` VALUES (19,11,2,'2026-03-18','14:00:00','15:00:00',14,'2026-03-18 16:51:40',2,'159946848923025408',120.00,'2026-03-18 16:51:40','2026-03-18 17:21:40'),(20,10,2,'2026-03-18','15:00:00','16:00:00',14,'2026-03-18 17:03:18',2,'159949776614326272',120.00,'2026-03-18 17:03:18','2026-03-18 17:33:18'),(21,13,2,'2026-03-18','12:00:00','13:00:00',14,'2026-03-18 17:11:11',2,'159951760394289152',120.00,'2026-03-18 17:11:11','2026-03-18 17:41:11'),(27,8,2,'2026-03-18','09:00:00','10:00:00',14,'2026-03-18 17:14:03',2,'159952479591596032',120.00,'2026-03-18 17:14:03','2026-03-18 17:44:03'),(32,10,2,'2026-03-18','19:00:00','21:00:00',14,'2026-03-18 17:16:03',2,'159952983084236800',240.00,'2026-03-18 17:16:03','2026-03-18 17:46:03'),(34,7,1,'2026-03-20','21:00:00','22:00:00',14,'2026-03-20 17:16:34',2,'160677888109051904',15.00,'2026-03-20 17:16:34','2026-03-20 17:16:34'),(35,7,1,'2026-03-23','21:00:00','22:00:00',14,'2026-03-23 16:45:59',2,'161757354314956800',15.00,'2026-03-23 16:45:59','2026-03-23 17:15:59');
/*!40000 ALTER TABLE `court_booking_locks` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `court_bookings`
--

DROP TABLE IF EXISTS `court_bookings`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `court_bookings` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_no` varchar(64) DEFAULT NULL COMMENT '订单号',
  `user_id` bigint NOT NULL COMMENT '预约用户ID',
  `court_court_id` bigint NOT NULL COMMENT '场地ID',
  `booking_date` date NOT NULL COMMENT '预约日期',
  `start_time` time NOT NULL COMMENT '开始时间',
  `end_time` time NOT NULL COMMENT '结束时间',
  `status` tinyint DEFAULT '1' COMMENT '状态(1:已预约 2:已取消)',
  `total_price` decimal(10,2) DEFAULT NULL COMMENT '总价',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_booking_check` (`court_court_id`,`booking_date`,`start_time`),
  KEY `idx_order_no` (`order_no`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='场地预约表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `court_bookings`
--

LOCK TABLES `court_bookings` WRITE;
/*!40000 ALTER TABLE `court_bookings` DISABLE KEYS */;
INSERT INTO `court_bookings` VALUES (25,'159949776614326272',14,10,'2026-03-18','15:00:00','16:00:00',2,120.00,'2026-03-18 17:03:18',NULL),(26,'159951760394289152',14,13,'2026-03-18','12:00:00','13:00:00',2,120.00,'2026-03-18 17:11:11',NULL),(27,'159952479591596032',14,8,'2026-03-18','09:00:00','10:00:00',2,120.00,'2026-03-18 17:14:03',NULL),(28,'161757354314956800',14,7,'2026-03-23','21:00:00','22:00:00',2,15.00,'2026-03-23 16:45:59',NULL);
/*!40000 ALTER TABLE `court_bookings` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `court_courts`
--

DROP TABLE IF EXISTS `court_courts`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `court_courts` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `court_id` bigint NOT NULL COMMENT '球馆ID',
  `court_number` varchar(20) NOT NULL COMMENT '场地编号',
  `status` tinyint DEFAULT '1' COMMENT '状态(1:可用 0:维护中)',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_court_number` (`court_id`,`court_number`),
  KEY `idx_court_id` (`court_id`)
) ENGINE=InnoDB AUTO_INCREMENT=48 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='场地编号表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `court_courts`
--

LOCK TABLES `court_courts` WRITE;
/*!40000 ALTER TABLE `court_courts` DISABLE KEYS */;
INSERT INTO `court_courts` VALUES (1,1,'1号场',1,'2026-03-10 12:10:37','2026-03-16 14:32:56'),(3,1,'2号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(4,1,'3号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(5,1,'4号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(6,1,'5号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(7,1,'6号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(8,2,'A1场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(9,2,'A2场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(10,2,'A3场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(11,2,'A4场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(12,2,'B1场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(13,2,'B2场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(14,2,'B3场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(15,2,'B4场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(16,3,'场地1',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(17,3,'场地2',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(18,3,'场地3',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(19,3,'场地4',0,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(20,4,'1号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(21,4,'2号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(22,4,'3号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(23,4,'4号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(24,4,'5号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(25,4,'6号场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(26,5,'P1场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(27,5,'P2场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(28,5,'P3场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(29,5,'P4场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(30,5,'P5场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(31,5,'P6场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(32,5,'P7场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(33,5,'P8场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(34,6,'东1场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(35,6,'东2场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(36,6,'西1场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(37,6,'西2场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(38,7,'VIP1场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(39,7,'VIP2场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(40,7,'普通1场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(41,7,'普通2场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(42,7,'普通3场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(43,7,'普通4场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(44,8,'A场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(45,8,'B场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(46,8,'C场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37'),(47,8,'D场',1,'2026-03-10 12:10:37','2026-03-10 12:10:37');
/*!40000 ALTER TABLE `court_courts` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `courts`
--

DROP TABLE IF EXISTS `courts`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `courts` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(100) NOT NULL COMMENT '球馆名称',
  `cover_image` varchar(255) DEFAULT NULL COMMENT '封面图URL',
  `address` varchar(255) DEFAULT NULL COMMENT '详细地址',
  `business_hours` json DEFAULT NULL COMMENT '营业时间',
  `price_per_hour` decimal(10,2) DEFAULT NULL COMMENT '参考价(元/小时)',
  `images_list` json DEFAULT NULL COMMENT '轮播图数组',
  `province` varchar(50) DEFAULT NULL COMMENT '省份',
  `description` text COMMENT '球馆简介',
  `city` varchar(50) DEFAULT NULL COMMENT '城市',
  `district` varchar(50) DEFAULT NULL COMMENT '区县',
  `city_code` varchar(20) DEFAULT NULL COMMENT '城市代码',
  `status` tinyint DEFAULT '1' COMMENT '状态(1:营业中 0:已关闭)',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_city` (`city`),
  KEY `idx_district` (`district`),
  KEY `idx_city_code` (`city_code`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='球馆主表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `courts`
--

LOCK TABLES `courts` WRITE;
/*!40000 ALTER TABLE `courts` DISABLE KEYS */;
INSERT INTO `courts` VALUES (1,'松果羽毛球技研社','/profile/upload/2026/02/28/730_19_20260228200339A001.jpg','仙女洞公交站旁','{\"open\": \"09:00\", \"close\": \"22:00\"}',15.00,'[\"http://26.88.17.21:9000/badminton-files/2026/03/16/7a316f32cacb48e1abed8b0171d810ce_1773641372499.jpg\"]',NULL,'学习交流','重庆','涪陵','500102',1,'2026-02-28 20:03:49','2026-03-16 15:25:33'),(2,'奥林匹克羽毛球馆','https://example.com/court2_cover.jpg','北京市朝阳区奥林匹克公园南路','{\"open\": \"09:00\", \"close\": \"22:00\"}',120.00,'[\"https://example.com/court2_1.jpg\", \"https://example.com/court2_2.jpg\"]',NULL,'标准比赛场地，灯光效果好，适合训练','北京','朝阳区','500102',1,'2026-02-28 21:24:06','2026-03-15 13:30:16'),(3,'海淀体育馆','https://example.com/court3_cover.jpg','北京市海淀区颐和园路11号','{\"open\": \"08:00\", \"close\": \"21:00\"}',70.00,'[\"https://example.com/court3_1.jpg\"]',NULL,'老牌体育馆，价格实惠，适合日常训练','北京','海淀区','50010',1,'2026-02-28 21:24:06','2026-03-15 13:31:04'),(4,'天河体育中心羽毛球馆','https://example.com/court4_cover.jpg','广州市天河区天河路299号','{\"open\": \"08:00\", \"close\": \"22:00\"}',90.00,'[\"https://example.com/court4_1.jpg\", \"https://example.com/court4_2.jpg\"]',NULL,'广州知名体育中心，场地宽敞，停车方便','广州','天河区',NULL,1,'2026-02-28 21:24:06','2026-02-28 21:24:06'),(5,'浦东羽毛球中心','https://example.com/court5_cover.jpg','上海市浦东新区世纪大道1000号','{\"open\": \"09:00\", \"close\": \"21:00\"}',100.00,'[\"https://example.com/court5_1.jpg\", \"https://example.com/court5_2.jpg\"]',NULL,'现代化球馆，设施先进，环境舒适','上海','浦东新区',NULL,1,'2026-02-28 21:24:06','2026-02-28 21:24:06'),(6,'徐汇羽毛球馆','https://example.com/court6_cover.jpg','上海市徐汇区虹桥路500号','{\"open\": \"08:00\", \"close\": \"22:00\"}',85.00,'[\"https://example.com/court6_1.jpg\"]',NULL,'交通便捷，地铁直达，性价比高','上海','徐汇区',NULL,1,'2026-02-28 21:24:06','2026-02-28 21:24:06'),(7,'深圳湾羽毛球馆','https://example.com/court7_cover.jpg','深圳市南山区滨海大道8888号','{\"open\": \"08:00\", \"close\": \"23:00\"}',110.00,'[\"https://example.com/court7_1.jpg\", \"https://example.com/court7_2.jpg\"]',NULL,'高端球馆，海景视野，豪华装修','深圳','南山区',NULL,1,'2026-02-28 21:24:06','2026-02-28 21:24:06'),(8,'福田体育中心','https://example.com/court8_cover.jpg','深圳市福田区福中一路1号','{\"open\": \"09:00\", \"close\": \"21:00\"}',95.00,'[\"https://example.com/court8_1.jpg\"]',NULL,'政府投资建设，场地专业，价格公道','深圳','福田区',NULL,1,'2026-02-28 21:24:06','2026-02-28 21:24:06');
/*!40000 ALTER TABLE `courts` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `game_comments`
--

DROP TABLE IF EXISTS `game_comments`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `game_comments` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `invite_id` bigint NOT NULL COMMENT '约球ID',
  `user_id` bigint NOT NULL COMMENT '评论人ID',
  `parent_id` bigint DEFAULT '0' COMMENT '父评论ID(0表示一级评论)',
  `reply_to_user_id` bigint DEFAULT NULL COMMENT '回复的用户ID',
  `content` varchar(500) NOT NULL COMMENT '评论内容',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_invite_id` (`invite_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='约球评论表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `game_comments`
--

LOCK TABLES `game_comments` WRITE;
/*!40000 ALTER TABLE `game_comments` DISABLE KEYS */;
INSERT INTO `game_comments` VALUES (1,1,2,0,NULL,'我来参加，准时到！','2026-02-28 21:22:56',NULL),(2,1,1,1,2,'好的，到时候见！','2026-02-28 21:22:56',NULL),(3,1,8,0,NULL,'这个时间有点晚了，下次早点吧','2026-02-28 21:22:56',NULL),(4,1,2,3,8,'好的，下次约个早点的','2026-02-28 21:22:56',NULL),(5,2,4,0,NULL,'场地怎么样？灯光如何？','2026-02-28 21:22:56','2026-02-28 21:22:56'),(6,2,2,4,4,'场地很棒，是标准比赛场地','2026-02-28 21:22:56','2026-02-28 21:22:56'),(7,4,9,0,NULL,'今天的球打得真不错！','2026-02-28 21:22:56',NULL),(8,4,4,6,9,'是的，下次再约！','2026-02-28 21:22:56',NULL),(9,4,1,0,NULL,'下周什么时候还能约一场？','2026-02-28 21:22:56',NULL),(12,8,14,NULL,NULL,'有没有同学一起打球','2026-03-08 11:06:26','2026-03-08 11:06:26'),(13,11,14,12,14,'cillum anim deserunt','2026-03-14 16:07:40','2026-03-14 16:07:40'),(14,6,14,0,NULL,'123','2026-03-17 20:54:10','2026-03-17 20:54:10'),(15,16,14,0,NULL,'hallo','2026-03-18 17:27:11','2026-03-18 17:27:11'),(16,8,17,0,NULL,'123','2026-03-20 14:51:54','2026-03-20 14:51:54'),(17,8,17,0,NULL,'123','2026-03-20 15:23:38','2026-03-20 15:23:38'),(18,8,17,0,NULL,'312','2026-03-20 15:36:23','2026-03-20 15:36:23'),(19,8,17,0,NULL,'123','2026-03-20 15:37:36','2026-03-20 15:37:36'),(20,8,17,0,NULL,'321','2026-03-20 15:45:23','2026-03-20 15:45:23'),(21,8,17,0,NULL,'312','2026-03-20 15:57:22','2026-03-20 15:57:22'),(22,8,17,0,NULL,'123','2026-03-20 15:59:37','2026-03-20 15:59:37'),(23,8,17,0,NULL,'321','2026-03-20 16:01:43','2026-03-20 16:01:43'),(24,8,17,0,NULL,'321','2026-03-20 16:04:48','2026-03-20 16:04:48'),(25,8,17,0,NULL,'312','2026-03-20 16:07:42','2026-03-20 16:07:42'),(26,8,17,0,NULL,'ces','2026-03-20 16:09:51','2026-03-20 16:09:51'),(27,17,17,0,NULL,'213','2026-03-20 16:37:38','2026-03-20 16:37:38');
/*!40000 ALTER TABLE `game_comments` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `game_invites`
--

DROP TABLE IF EXISTS `game_invites`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `game_invites` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `publisher_id` bigint NOT NULL COMMENT '发布人ID',
  `title` varchar(100) NOT NULL COMMENT '约球标题',
  `province` varchar(50) DEFAULT NULL COMMENT '省份',
  `city` varchar(50) DEFAULT NULL COMMENT '约球城市',
  `district` varchar(50) DEFAULT NULL COMMENT '约球区县',
  `city_code` varchar(20) DEFAULT NULL COMMENT '城市代码',
  `content` text COMMENT '自定义文案',
  `game_date` date NOT NULL COMMENT '约球日期',
  `start_time` time DEFAULT NULL COMMENT '开始时间',
  `end_time` time DEFAULT NULL COMMENT '结束时间',
  `court_id` bigint DEFAULT NULL COMMENT '球馆ID',
  `min_level` tinyint DEFAULT NULL COMMENT '最低等级要求',
  `max_level` tinyint DEFAULT NULL COMMENT '最高等级要求',
  `current_participants` int DEFAULT '1' COMMENT '当前参与人数',
  `max_participants` int NOT NULL COMMENT '人数上限',
  `status` tinyint DEFAULT '1' COMMENT '状态(1:进行中 2:已满员 3:已取消 4:已完成)',
  `cover_media` json DEFAULT NULL COMMENT '图片/视频URL数组',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_publisher_id` (`publisher_id`),
  KEY `idx_game_date_status` (`game_date`,`status`),
  KEY `idx_level_range` (`min_level`,`max_level`),
  KEY `idx_court_id` (`court_id`),
  KEY `idx_city_code_status` (`city_code`,`game_date`,`status`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='约球主表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `game_invites`
--

LOCK TABLES `game_invites` WRITE;
/*!40000 ALTER TABLE `game_invites` DISABLE KEYS */;
INSERT INTO `game_invites` VALUES (1,1,'周五晚约球，4-6级球友来！',NULL,NULL,NULL,NULL,'这周五晚19:00-21:00，羽毛球之约，4-6级水平的球友一起来打球吧！场地已订好，AA制。','2026-03-07','19:00:00','21:00:00',1,4,6,2,4,1,'[\"https://example.com/invite1_1.jpg\"]','2026-02-28 21:22:47','2026-03-19 10:47:37'),(2,2,'周六下午奥体约球，高手速来',NULL,NULL,NULL,NULL,'周六下午14:00-17:00，奥林匹克羽毛球馆，6-8级水平，名额已满！','2026-03-08','14:00:00','17:00:00',2,6,8,4,4,2,'[\"https://example.com/invite2_1.jpg\"]','2026-02-28 21:22:47','2026-02-28 21:22:47'),(3,3,'周三晚海淀体育馆约球',NULL,NULL,NULL,NULL,'周三晚18:00-20:00，海淀体育馆，2-4级水平，因故取消。','2026-03-05','18:00:00','20:00:00',3,2,4,1,3,3,'[\"https://example.com/invite3_1.jpg\"]','2026-02-28 21:22:47','2026-02-28 21:22:47'),(4,4,'周日上午天河体育中心约球',NULL,NULL,NULL,NULL,'周日上午10:00-12:00，天河体育中心，5-7级水平，已完成。','2026-03-23','10:00:00','12:00:00',4,5,9,3,6,1,'[\"https://example.com/invite4_1.jpg\"]','2026-02-28 21:22:47','2026-03-19 10:48:36'),(5,5,'深圳湾羽毛球馆周末约球',NULL,NULL,NULL,NULL,'周六下午15:00-17:00，深圳湾羽毛球馆，5-7级水平，欢迎加入！','2026-03-08','15:00:00','17:00:00',7,5,7,2,3,1,'[\"https://example.com/invite5_1.jpg\"]','2026-02-28 21:22:47','2026-02-28 21:22:47'),(6,6,'新手友好，周六下午海淀体育馆','重庆市','重庆市','涪陵区','500102','周六下午13:00-15:00，海淀体育馆，1-3级新手水平，欢迎初学者！','2026-03-31','13:00:00','15:00:00',3,1,9,4,4,1,'[\"http://26.88.17.21:9000/badminton-files/2026/03/16/7a316f32cacb48e1abed8b0171d810ce_1773641372499.jpg\"]','2026-02-28 21:22:47','2026-03-20 14:32:19'),(8,14,'哎呀热抚发型除了擅自驾驶假设','重庆市','重庆市','涪陵区','500102','有没有小哥哥一起打球呀 - 诗雨','2026-11-04','15:14:43','23:29:34',1,1,9,0,5,3,'[\"http://127.0.0.1/image1.jpg\", \"http://127.0.0.1/image2.jpg\"]','2026-03-04 11:33:49','2026-03-20 16:12:56'),(11,14,'哎呀热抚发型除了假设','重庆市','重庆市','万州区','500101','- 诗雨','2026-03-24','15:14:43','23:29:34',94,1,9,0,5,3,'[\"http://127.0.0.1/image1.jpg\", \"http://127.0.0.1/image2.jpg\"]','2026-03-14 15:44:49','2026-03-19 11:13:20'),(12,14,'123','重庆市','重庆市','万州区','500101','213','2026-03-16','12:00:00','13:00:00',2,1,9,1,4,4,NULL,'2026-03-16 12:50:38','2026-03-18 17:22:47'),(16,14,'123','重庆市','重庆市','万州区','500101','321','2026-03-21','14:00:00','15:00:00',1,2,9,4,10,1,'[\"http://26.88.17.21:9000/badminton-files/2026/03/16/7a316f32cacb48e1abed8b0171d810ce_1773641372499.jpg\"]','2026-03-16 14:10:40','2026-03-20 16:25:26'),(17,14,'312','重庆市','重庆市','涪陵区','500102','123','2026-03-20','20:21:00','20:21:00',1,1,9,1,4,1,'[\"http://26.88.17.21:9000/badminton-files/2026/03/20/086304db47fb4ff68c1b07a1975447b9_1773994904250.jpg\"]','2026-03-20 16:22:17','2026-03-20 17:33:52');
/*!40000 ALTER TABLE `game_invites` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `game_participants`
--

DROP TABLE IF EXISTS `game_participants`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `game_participants` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `invite_id` bigint NOT NULL COMMENT '约球ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `join_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
  `status` tinyint DEFAULT '1' COMMENT '状态(1:已加入 2:已退出)',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_invite_user` (`invite_id`,`user_id`),
  KEY `idx_invite_id` (`invite_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=78 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='约球成员表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `game_participants`
--

LOCK TABLES `game_participants` WRITE;
/*!40000 ALTER TABLE `game_participants` DISABLE KEYS */;
INSERT INTO `game_participants` VALUES (1,1,1,'2026-02-28 21:22:51',1),(2,1,2,'2026-02-28 21:22:51',1),(3,2,2,'2026-02-28 21:22:51',1),(4,2,4,'2026-02-28 21:22:51',1),(5,2,5,'2026-02-28 21:22:51',1),(6,2,1,'2026-02-28 21:22:51',1),(7,3,3,'2026-02-28 21:22:51',1),(8,3,6,'2026-02-28 21:22:51',2),(9,4,4,'2026-02-28 21:22:51',1),(10,4,9,'2026-02-28 21:22:51',1),(11,4,1,'2026-02-28 21:22:51',1),(12,4,5,'2026-02-28 21:22:51',1),(13,5,5,'2026-02-28 21:22:51',1),(14,5,10,'2026-02-28 21:22:51',1),(24,1,13,'2026-03-04 14:45:40',1),(36,12,14,'2026-03-16 12:50:38',1),(75,17,14,'2026-03-20 16:22:17',1);
/*!40000 ALTER TABLE `game_participants` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `gen_table`
--

DROP TABLE IF EXISTS `gen_table`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `gen_table` (
  `table_id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_name` varchar(200) DEFAULT '' COMMENT '表名称',
  `table_comment` varchar(500) DEFAULT '' COMMENT '表描述',
  `sub_table_name` varchar(64) DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) DEFAULT '' COMMENT '实体类名称',
  `tpl_category` varchar(200) DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作）',
  `tpl_web_type` varchar(30) DEFAULT '' COMMENT '前端模板类型（element-ui模版 element-plus模版）',
  `package_name` varchar(100) DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) DEFAULT NULL COMMENT '生成功能作者',
  `gen_type` char(1) DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) DEFAULT NULL COMMENT '其它生成选项',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='代码生成业务表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `gen_table`
--

LOCK TABLES `gen_table` WRITE;
/*!40000 ALTER TABLE `gen_table` DISABLE KEYS */;
INSERT INTO `gen_table` VALUES (1,'courts','球馆主表',NULL,NULL,'Courts','crud','element-plus','com.cpa.badminton_manage','manage','courts','球馆管理','Chen','0','/','{\"parentMenuId\":2014}','admin','2026-02-28 17:27:03','','2026-02-28 19:23:47',NULL),(2,'court_courts','场地编号表',NULL,NULL,'CourtCourts','crud','element-plus','com.ruoyi.manage','manage','courtsid','场地编号','Chen','0','/','{\"parentMenuId\":2014}','admin','2026-02-28 20:08:27','','2026-02-28 20:09:25',NULL),(3,'game_comments','约球评论表',NULL,NULL,'GameComments','crud','','com.ruoyi.system','system','comments','约球评论','ruoyi','0','/',NULL,'admin','2026-02-28 20:33:34','',NULL,NULL),(4,'game_invites','约球主表',NULL,NULL,'GameInvites','crud','element-plus','com.ruoyi.manage','manage','invites','约球管理','Chen','0','/','{\"parentMenuId\":2027}','admin','2026-02-28 20:33:34','','2026-02-28 20:39:22',NULL),(5,'game_participants','约球成员表',NULL,NULL,'GameParticipants','crud','','com.ruoyi.system','system','participants','约球成员','ruoyi','0','/',NULL,'admin','2026-02-28 20:33:34','',NULL,NULL),(6,'orders','场地订单表',NULL,NULL,'Orders','crud','element-plus','com.cpa.badminton_manage','manage','orders','场地订单管理','ruoyi','0','/','{\"parentMenuId\":2034}','admin','2026-03-01 17:14:40','','2026-03-01 19:48:20',NULL),(7,'court_bookings','场地预约表',NULL,NULL,'CourtBookings','crud','element-plus','com.cpa.badminton_manage','manage','bookings','场地预约管理','ruoyi','0','/','{\"parentMenuId\":2034}','admin','2026-03-01 17:49:17','','2026-03-01 19:48:14',NULL),(8,'court_booking_locks','锁单表',NULL,NULL,'CourtBookingLocks','crud','element-plus','com.cpa.badminton_manage','manage','badminton_locks','锁单管理','Chen','0','/','{\"parentMenuId\":2034}','admin','2026-03-01 17:49:37','','2026-03-01 19:48:06',NULL);
/*!40000 ALTER TABLE `gen_table` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `gen_table_column`
--

DROP TABLE IF EXISTS `gen_table_column`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `gen_table_column` (
  `column_id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_id` bigint DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` char(1) DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` char(1) DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` char(1) DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` char(1) DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` char(1) DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` char(1) DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` char(1) DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) DEFAULT '' COMMENT '字典类型',
  `sort` int DEFAULT NULL COMMENT '排序',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`)
) ENGINE=InnoDB AUTO_INCREMENT=79 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='代码生成业务表字段';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `gen_table_column`
--

LOCK TABLES `gen_table_column` WRITE;
/*!40000 ALTER TABLE `gen_table_column` DISABLE KEYS */;
INSERT INTO `gen_table_column` VALUES (1,1,'id','主键ID','bigint','Long','id','1','1','0','0',NULL,NULL,NULL,'EQ','input','',1,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(2,1,'name','球馆名称','varchar(100)','String','name','0','0','1','1','1','1','1','LIKE','input','',2,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(3,1,'cover_image','封面图URL','varchar(255)','String','coverImage','0','0','0','1','1','1','0','EQ','imageUpload','',3,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(4,1,'address','详细地址','varchar(255)','String','address','0','0','1','1','1','1','1','EQ','input','',4,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(5,1,'business_hours','营业时间','json','String','businessHours','0','0','1','1','1','1','0','EQ',NULL,'',5,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(6,1,'price_per_hour','价格/小时','decimal(10,2)','BigDecimal','pricePerHour','0','0','1','1','1','1','0','EQ','input','',6,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(7,1,'images_list','轮播图数组','json','String','imagesList','0','0','0','1','1','1','0','EQ',NULL,'',7,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(8,1,'description','球馆简介','text','String','description','0','0','0','1','1','1','0','EQ','textarea','',8,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(9,1,'city','城市','varchar(50)','String','city','0','0','1','1','1','1','0','EQ','input','',9,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(10,1,'district','区县','varchar(50)','String','district','0','0','1','1','1','1','0','EQ','input','',10,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(11,1,'status','状态(1:营业中 0:已关闭)','tinyint','Long','status','0','0','1','1','1','1','0','EQ','radio','',11,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(12,1,'created_at','创建时间','datetime','Date','createdAt','0','0','0','0','0','0','0','EQ','datetime','',12,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(13,1,'updated_at','更新时间','datetime','Date','updatedAt','0','0','0','0','0','0','0','EQ','datetime','',13,'admin','2026-02-28 17:27:03','','2026-02-28 19:23:47'),(14,2,'id','主键ID','bigint','Long','id','1','1','0','0',NULL,NULL,NULL,'EQ','input','',1,'admin','2026-02-28 20:08:27','','2026-02-28 20:09:25'),(15,2,'court_id','球馆ID','bigint','Long','courtId','0','0','1','1','1','1','1','EQ','input','',2,'admin','2026-02-28 20:08:27','','2026-02-28 20:09:25'),(16,2,'court_number','场地编号','varchar(20)','String','courtNumber','0','0','1','1','1','1','0','EQ','input','',3,'admin','2026-02-28 20:08:27','','2026-02-28 20:09:25'),(17,2,'status','状态(1:可用 0:维护中)','tinyint','Long','status','0','0','1','1','1','1','1','EQ','radio','',4,'admin','2026-02-28 20:08:27','','2026-02-28 20:09:25'),(18,3,'id','主键ID','bigint','Long','id','1','1','0','1',NULL,NULL,NULL,'EQ','input','',1,'admin','2026-02-28 20:33:34','',NULL),(19,3,'invite_id','约球ID','bigint','Long','inviteId','0','0','1','1','1','1','1','EQ','input','',2,'admin','2026-02-28 20:33:34','',NULL),(20,3,'user_id','评论人ID','bigint','Long','userId','0','0','1','1','1','1','1','EQ','input','',3,'admin','2026-02-28 20:33:34','',NULL),(21,3,'parent_id','父评论ID(0表示一级评论)','bigint','Long','parentId','0','0','0','1','1','1','1','EQ','input','',4,'admin','2026-02-28 20:33:34','',NULL),(22,3,'reply_to_user_id','回复的用户ID','bigint','Long','replyToUserId','0','0','0','1','1','1','1','EQ','input','',5,'admin','2026-02-28 20:33:34','',NULL),(23,3,'content','评论内容','varchar(500)','String','content','0','0','1','1','1','1','1','EQ','editor','',6,'admin','2026-02-28 20:33:34','',NULL),(24,3,'created_at','创建时间','datetime','Date','createdAt','0','0','0','1','1','1','1','EQ','datetime','',7,'admin','2026-02-28 20:33:34','',NULL),(25,4,'id','主键ID','bigint','Long','id','1','1','0','0',NULL,NULL,NULL,'EQ','input','',1,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(26,4,'publisher_id','发布人ID','bigint','Long','publisherId','0','0','1','1','1','1','1','EQ','input','',2,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(27,4,'title','约球标题','varchar(100)','String','title','0','0','1','1','1','1','1','EQ','input','',3,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(28,4,'content','自定义文案','text','String','content','0','0','0','1','1','0','0','EQ','editor','',4,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(29,4,'game_date','约球日期','date','Date','gameDate','0','0','1','1','1','1','0','EQ','datetime','',5,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(30,4,'start_time','开始时间','time','Date','startTime','0','0','1','1','1','1','0','EQ','datetime','',6,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(31,4,'end_time','结束时间','time','Date','endTime','0','0','1','1','1','1','0','EQ','datetime','',7,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(32,4,'court_id','球馆ID','bigint','Long','courtId','0','0','1','1','1','1','1','EQ','input','',8,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(33,4,'min_level','最低等级要求','tinyint','Long','minLevel','0','0','0','1','1','0','0','EQ','input','',9,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(34,4,'max_level','最高等级要求','tinyint','Long','maxLevel','0','0','0','1','1','0','0','EQ','input','',10,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(35,4,'current_participants','当前参与人数','int','Long','currentParticipants','0','0','0','1','1','1','1','EQ','input','',11,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(36,4,'max_participants','人数上限','int','Long','maxParticipants','0','0','1','1','1','0','0','EQ','input','',12,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(37,4,'status','状态(1:进行中 2:已满员 3:已取消 4:已完成)','tinyint','Long','status','0','0','0','1','1','1','1','EQ','radio','',13,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(38,4,'cover_media','图片/视频URL数组','json','String','coverMedia','0','0','0','1','1','0','0','EQ',NULL,'',14,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(39,4,'created_at','创建时间','datetime','Date','createdAt','0','0','0','0','0','1','0','EQ','datetime','',15,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(40,4,'updated_at','更新时间','datetime','Date','updatedAt','0','0','0','0','0','0','0','EQ','datetime','',16,'admin','2026-02-28 20:33:34','','2026-02-28 20:39:22'),(41,5,'id','主键ID','bigint','Long','id','1','1','0','1',NULL,NULL,NULL,'EQ','input','',1,'admin','2026-02-28 20:33:34','',NULL),(42,5,'invite_id','约球ID','bigint','Long','inviteId','0','0','1','1','1','1','1','EQ','input','',2,'admin','2026-02-28 20:33:34','',NULL),(43,5,'user_id','用户ID','bigint','Long','userId','0','0','1','1','1','1','1','EQ','input','',3,'admin','2026-02-28 20:33:34','',NULL),(44,5,'join_time','加入时间','datetime','Date','joinTime','0','0','0','1','1','1','1','EQ','datetime','',4,'admin','2026-02-28 20:33:34','',NULL),(45,5,'status','状态(1:已加入 2:已退出)','tinyint','Long','status','0','0','0','1','1','1','1','EQ','radio','',5,'admin','2026-02-28 20:33:34','',NULL),(46,6,'id','主键ID','bigint','Long','id','1','1','0','0',NULL,NULL,NULL,'EQ','input','',1,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(47,6,'order_no','订单号','varchar(32)','String','orderNo','0','0','1','0','0','1','1','EQ','input','',2,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(48,6,'user_id','用户ID','bigint','Long','userId','0','0','1','1','1','1','1','EQ','input','',3,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(49,6,'court_court_id','场地ID','bigint','Long','courtCourtId','0','0','1','1','1','1','1','EQ','input','',4,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(50,6,'booking_id','预约ID','bigint','Long','bookingId','0','0','0','1','1','1','0','EQ','input','',5,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(51,6,'booking_date','预约日期','date','Date','bookingDate','0','0','1','1','1','1','1','EQ','datetime','',6,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(52,6,'start_time','开始时间','time','Date','startTime','0','0','1','1','1','1','0','EQ','datetime','',7,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(53,6,'end_time','结束时间','time','Date','endTime','0','0','1','1','1','1','0','EQ','datetime','',8,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(54,6,'total_price','订单金额','decimal(10,2)','BigDecimal','totalPrice','0','0','0','1','1','1','0','EQ','input','',9,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(55,6,'status','订单状态(1:待支付 2:已支付 3:已取消 4:已退款)','tinyint','Long','status','0','0','0','1','1','1','1','EQ','radio','',10,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(56,6,'order_time','下单时间','datetime','Date','orderTime','0','0','0','0','0','1','0','EQ','datetime','',11,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(57,6,'pay_time','支付时间','datetime','Date','payTime','0','0','0','0','0','1','0','EQ','datetime','',12,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(58,6,'cancel_time','取消时间','datetime','Date','cancelTime','0','0','0','0','0','1','0','EQ','datetime','',13,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(59,6,'created_at','创建时间','datetime','Date','createdAt','0','0','0','0','0','0','0','EQ','datetime','',14,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(60,6,'updated_at','更新时间','datetime','Date','updatedAt','0','0','0','0','0','0','0','EQ','datetime','',15,'admin','2026-03-01 17:14:40','','2026-03-01 19:48:20'),(61,7,'id','主键ID','bigint','Long','id','1','1','0','0',NULL,NULL,NULL,'EQ','input','',1,'admin','2026-03-01 17:49:17','','2026-03-01 19:48:14'),(62,7,'user_id','预约用户ID','bigint','Long','userId','0','0','1','1','0','1','1','EQ','input','',2,'admin','2026-03-01 17:49:17','','2026-03-01 19:48:14'),(63,7,'court_court_id','场地ID','bigint','Long','courtCourtId','0','0','1','1','1','1','1','EQ','input','',3,'admin','2026-03-01 17:49:17','','2026-03-01 19:48:14'),(64,7,'booking_date','预约日期','date','Date','bookingDate','0','0','1','1','1','1','1','EQ','datetime','',4,'admin','2026-03-01 17:49:17','','2026-03-01 19:48:14'),(65,7,'start_time','开始时间','time','Date','startTime','0','0','1','1','1','1','0','EQ','datetime','',5,'admin','2026-03-01 17:49:17','','2026-03-01 19:48:14'),(66,7,'end_time','结束时间','time','Date','endTime','0','0','1','1','1','1','0','EQ','datetime','',6,'admin','2026-03-01 17:49:17','','2026-03-01 19:48:14'),(67,7,'status','状态(1:已预约 2:已取消)','tinyint','Long','status','0','0','1','1','1','1','1','EQ','radio','',7,'admin','2026-03-01 17:49:17','','2026-03-01 19:48:14'),(68,7,'total_price','总价','decimal(10,2)','BigDecimal','totalPrice','0','0','0','0','1','1','0','EQ','input','',8,'admin','2026-03-01 17:49:17','','2026-03-01 19:48:14'),(69,7,'created_at','创建时间','datetime','Date','createdAt','0','0','0','0','0','1','0','EQ','datetime','',9,'admin','2026-03-01 17:49:17','','2026-03-01 19:48:14'),(70,7,'updated_at','更新时间','datetime','Date','updatedAt','0','0','0','0','0','0','0','EQ','datetime','',10,'admin','2026-03-01 17:49:17','','2026-03-01 19:48:14'),(71,8,'id','主键ID','bigint','Long','id','1','1','0','0',NULL,NULL,NULL,'EQ','input','',1,'admin','2026-03-01 17:49:37','','2026-03-01 19:48:06'),(72,8,'court_court_id','场地ID','bigint','Long','courtCourtId','0','0','1','1','1','1','1','EQ','input','',2,'admin','2026-03-01 17:49:37','','2026-03-01 19:48:06'),(73,8,'booking_date','预约日期','date','Date','bookingDate','0','0','1','1','1','1','0','EQ','datetime','',3,'admin','2026-03-01 17:49:37','','2026-03-01 19:48:06'),(74,8,'start_time','开始时间','time','Date','startTime','0','0','1','1','1','1','0','EQ','datetime','',4,'admin','2026-03-01 17:49:37','','2026-03-01 19:48:06'),(75,8,'end_time','结束时间','time','Date','endTime','0','0','1','1','1','1','0','EQ','datetime','',5,'admin','2026-03-01 17:49:37','','2026-03-01 19:48:06'),(76,8,'user_id','锁定用户ID','bigint','Long','userId','0','0','1','1','0','1','1','EQ','input','',6,'admin','2026-03-01 17:49:37','','2026-03-01 19:48:06'),(77,8,'locked_until','锁定过期时间','datetime','Date','lockedUntil','0','0','0','0','0','1','0','EQ','datetime','',7,'admin','2026-03-01 17:49:37','','2026-03-01 19:48:06'),(78,8,'created_at','创建时间','datetime','Date','createdAt','0','0','0','0','0','1','0','EQ','datetime','',8,'admin','2026-03-01 17:49:37','','2026-03-01 19:48:06');
/*!40000 ALTER TABLE `gen_table_column` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `messages`
--

DROP TABLE IF EXISTS `messages`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `messages` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '消息ID（主键，自增）',
  `user_id` bigint NOT NULL COMMENT '接收用户ID',
  `type` tinyint NOT NULL COMMENT '类型（1:系统通知 2:约球通知 3:互动通知）',
  `title` varchar(200) NOT NULL COMMENT '标题',
  `content` text NOT NULL COMMENT '内容',
  `related_id` bigint DEFAULT NULL COMMENT '关联ID（如约球ID）',
  `related_type` varchar(50) DEFAULT NULL COMMENT '关联类型（如：invite_cancel）',
  `is_read` tinyint NOT NULL DEFAULT '0' COMMENT '是否已读（0:未读 1:已读）',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_at` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_is_read` (`is_read`),
  KEY `idx_user_read_time` (`user_id`,`is_read`,`created_at` DESC)
) ENGINE=InnoDB AUTO_INCREMENT=79 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='消息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `messages`
--

LOCK TABLES `messages` WRITE;
/*!40000 ALTER TABLE `messages` DISABLE KEYS */;
INSERT INTO `messages` VALUES (1,14,2,'约球已取消','「周末约球」已被发布者取消',1,'invite_cancel',1,'2026-03-04 19:45:43','2026-03-04 19:45:43'),(3,13,2,'约球取消','您加入的约球已被取消',8,'GameInvite_cancel',0,'2026-03-05 13:55:16','2026-03-05 13:55:16'),(15,4,2,'用户退出','用户阎诗雨已退出约球',4,'GameInvite_quit',0,'2026-03-14 15:33:10','2026-03-14 15:33:10'),(16,4,2,'约球','用户阎诗雨已加入约球',4,'game',0,'2026-03-14 15:35:33','2026-03-14 15:35:33'),(17,4,2,'用户退出','用户阎诗雨已退出约球',4,'GameInvite_quit',0,'2026-03-14 15:35:41','2026-03-14 15:35:41'),(18,4,2,'约球','用户阎诗雨已加入约球',4,'game',0,'2026-03-14 15:43:03','2026-03-14 15:43:03'),(19,4,2,'用户退出','用户阎诗雨已退出约球',4,'GameInvite_quit',0,'2026-03-14 15:43:06','2026-03-14 15:43:06'),(21,6,2,'约球','用户阎诗雨已加入约球',6,'game',0,'2026-03-17 16:03:06','2026-03-17 16:03:06'),(22,6,2,'约球','用户阎诗雨已加入约球',6,'game',0,'2026-03-17 20:18:47','2026-03-17 20:18:47'),(23,6,2,'约球','用户阎诗雨已加入约球',6,'game',0,'2026-03-17 20:20:39','2026-03-17 20:20:39'),(24,6,2,'约球','用户阎诗雨已加入约球',6,'game',0,'2026-03-17 20:21:41','2026-03-17 20:21:41'),(25,4,2,'约球','用户阎诗雨已加入约球',4,'game',0,'2026-03-17 20:47:14','2026-03-17 20:47:14'),(26,6,3,'您的约球收到一条评论','123',14,'COMMENT',0,'2026-03-17 20:54:10','2026-03-17 20:54:10'),(27,14,3,'您的约球收到一条评论','hallo',16,'COMMENT',1,'2026-03-18 17:27:12','2026-03-18 17:27:12'),(28,6,2,'约球','用户阎诗雨已加入约球',6,'game',0,'2026-03-18 17:39:39','2026-03-18 17:39:39'),(29,6,2,'约球','用户阎诗雨已加入约球',6,'game',0,'2026-03-18 17:49:47','2026-03-18 17:49:47'),(30,6,2,'约球','用户阎诗雨已加入约球',6,'game',0,'2026-03-18 17:59:18','2026-03-18 17:59:18'),(31,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:03:54','2026-03-19 10:03:54'),(32,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:04:01','2026-03-19 10:04:01'),(33,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:04:02','2026-03-19 10:04:02'),(34,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:04:03','2026-03-19 10:04:03'),(35,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:06:46','2026-03-19 10:06:46'),(36,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:06:47','2026-03-19 10:06:47'),(37,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:06:48','2026-03-19 10:06:48'),(38,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:28:12','2026-03-19 10:28:12'),(39,14,2,'用户退出','用户阎诗雨已退出约球',16,'GameInvite_quit',1,'2026-03-19 10:46:52','2026-03-19 10:46:52'),(40,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:47:21','2026-03-19 10:47:21'),(41,1,2,'用户退出','用户阎诗雨已退出约球',1,'GameInvite_quit',0,'2026-03-19 10:47:37','2026-03-19 10:47:37'),(42,4,2,'用户退出','用户阎诗雨已退出约球',4,'GameInvite_quit',0,'2026-03-19 10:48:37','2026-03-19 10:48:37'),(43,14,2,'用户退出','用户阎诗雨已退出约球',16,'GameInvite_quit',1,'2026-03-19 10:49:21','2026-03-19 10:49:21'),(44,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:49:30','2026-03-19 10:49:30'),(45,14,2,'用户退出','用户阎诗雨已退出约球',16,'GameInvite_quit',1,'2026-03-19 10:51:33','2026-03-19 10:51:33'),(46,14,2,'约球','用户阎诗雨已加入约球',16,'game',1,'2026-03-19 10:53:25','2026-03-19 10:53:25'),(47,14,2,'用户退出','用户阎诗雨已退出约球',16,'GameInvite_quit',1,'2026-03-19 10:53:38','2026-03-19 10:53:38'),(48,14,2,'约球取消','您加入的约球已被取消',11,'GameInvite_cancel',1,'2026-03-19 11:07:22','2026-03-19 11:07:22'),(49,14,2,'约球','用户阎诗雨已加入约球',11,'game',1,'2026-03-19 11:12:28','2026-03-19 11:12:28'),(50,14,2,'约球取消','您加入的约球已被取消',11,'GameInvite_cancel',1,'2026-03-19 11:12:37','2026-03-19 11:12:37'),(51,14,2,'约球','用户阎诗雨已加入约球',11,'game',1,'2026-03-19 11:13:12','2026-03-19 11:13:12'),(52,14,2,'约球取消','您加入的约球已被取消',11,'GameInvite_cancel',1,'2026-03-19 11:13:20','2026-03-19 11:13:20');
/*!40000 ALTER TABLE `messages` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notification_settings`
--

DROP TABLE IF EXISTS `notification_settings`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notification_settings` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `push_join_invite` tinyint DEFAULT '1' COMMENT '加入约球通知开关(1:开 0:关)',
  `push_quit_invite` tinyint DEFAULT '1' COMMENT '退出约球通知开关(1:开 0:关)',
  `push_game_remind` tinyint DEFAULT '1' COMMENT '约球提醒开关',
  `push_booking_remind` tinyint DEFAULT '1' COMMENT '预约提醒开关',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='通知设置表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notification_settings`
--

LOCK TABLES `notification_settings` WRITE;
/*!40000 ALTER TABLE `notification_settings` DISABLE KEYS */;
INSERT INTO `notification_settings` VALUES (1,1,1,1,1,1,'2026-02-28 21:23:13'),(2,2,1,1,1,1,'2026-02-28 21:23:13'),(3,3,1,1,0,1,'2026-02-28 21:23:13'),(4,4,1,0,1,1,'2026-02-28 21:23:13'),(5,5,1,1,1,1,'2026-02-28 21:23:13'),(6,6,1,1,1,1,'2026-02-28 21:23:13'),(7,7,0,1,1,1,'2026-02-28 21:23:13'),(8,8,1,1,1,1,'2026-02-28 21:23:13'),(9,9,1,1,1,1,'2026-02-28 21:23:13'),(10,10,1,1,1,1,'2026-02-28 21:23:13');
/*!40000 ALTER TABLE `notification_settings` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notifications`
--

DROP TABLE IF EXISTS `notifications`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notifications` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '接收人ID',
  `type` varchar(20) NOT NULL COMMENT '通知类型(join_invite/quit_invite/game_remind/booking_remind)',
  `title` varchar(100) DEFAULT NULL COMMENT '标题',
  `content` text COMMENT '内容',
  `related_id` bigint DEFAULT NULL COMMENT '关联对象ID',
  `is_read` tinyint DEFAULT '0' COMMENT '是否已读(0:未读 1:已读)',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_read` (`user_id`,`is_read`),
  KEY `idx_created_at` (`created_at`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='通知主表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notifications`
--

LOCK TABLES `notifications` WRITE;
/*!40000 ALTER TABLE `notifications` DISABLE KEYS */;
INSERT INTO `notifications` VALUES (1,1,'join_invite','有人加入了你的约球','快乐羽毛 加入了你的约球\"周五晚约球，4-6级球友来！\"',1,1,'2026-02-28 21:23:10'),(2,2,'join_invite','有人加入了你的约球','球王老李 加入了你的约球\"周六下午奥体约球，高手速来\"',2,1,'2026-02-28 21:23:10'),(3,3,'quit_invite','有人退出了你的约球','羽毛球新手 退出了你的约球\"周三晚海淀体育馆约球\"',3,0,'2026-02-28 21:23:10'),(4,2,'game_remind','约球提醒','您参与的约球\"周六下午奥体约球，高手速来\"将于2026-03-08 14:00开始',2,0,'2026-02-28 21:23:10'),(5,1,'game_remind','约球提醒','您参与的约球\"周五晚约球，4-6级球友来！\"将于2026-03-07 19:00开始',1,0,'2026-02-28 21:23:10'),(6,1,'booking_remind','预约提醒','您预约的场地将在1小时后开始，请准时到达',1,1,'2026-02-28 21:23:10'),(7,2,'booking_remind','预约提醒','您预约的场地将在1小时后开始，请准时到达',2,0,'2026-02-28 21:23:10'),(8,8,'join_invite','新的约球邀请','羽球达人阿明 邀请您参加约球',1,0,'2026-02-28 21:23:10'),(9,9,'join_invite','新的约球邀请','球王老李 邀请您参加约球',4,0,'2026-02-28 21:23:10');
/*!40000 ALTER TABLE `notifications` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_no` varchar(32) NOT NULL COMMENT '订单号',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `court_court_id` bigint NOT NULL COMMENT '场地ID',
  `booking_id` bigint DEFAULT NULL COMMENT '预约ID',
  `booking_date` date NOT NULL COMMENT '预约日期',
  `start_time` time NOT NULL COMMENT '开始时间',
  `end_time` time NOT NULL COMMENT '结束时间',
  `total_price` decimal(10,2) DEFAULT NULL COMMENT '订单金额',
  `status` tinyint DEFAULT '0' COMMENT '订单状态(0:待支付 1:已支付 2:已取消 3:已退款)',
  `order_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间',
  `pay_time` datetime DEFAULT NULL COMMENT '支付时间',
  `cancel_time` datetime DEFAULT NULL COMMENT '取消时间',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_booking_id` (`booking_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='场地订单表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES (25,'159949776614326272',14,10,25,'2026-03-18','15:00:00','16:00:00',120.00,3,'2026-03-18 17:03:21','2026-03-18 17:03:21','2026-03-18 17:07:46','2026-03-18 17:03:18','2026-03-18 17:03:21'),(26,'159951760394289152',14,13,26,'2026-03-18','12:00:00','13:00:00',120.00,3,'2026-03-18 17:12:13','2026-03-18 17:12:13','2026-03-18 17:12:32','2026-03-18 17:11:11','2026-03-18 17:12:13'),(27,'159952479591596032',14,8,27,'2026-03-18','09:00:00','10:00:00',120.00,3,'2026-03-18 17:18:24','2026-03-18 17:18:24','2026-03-19 16:00:58','2026-03-18 17:14:03','2026-03-18 17:18:24'),(28,'161757354314956800',14,7,28,'2026-03-23','21:00:00','22:00:00',15.00,3,'2026-03-23 16:46:11','2026-03-23 16:46:11','2026-03-23 16:47:11','2026-03-23 16:45:59','2026-03-23 16:46:11');
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_blob_triggers`
--

DROP TABLE IF EXISTS `qrtz_blob_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_blob_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `blob_data` blob COMMENT '存放持久化Trigger对象',
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`),
  CONSTRAINT `qrtz_blob_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='Blob类型的触发器表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_blob_triggers`
--

LOCK TABLES `qrtz_blob_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_blob_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_blob_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_calendars`
--

DROP TABLE IF EXISTS `qrtz_calendars`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_calendars` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `calendar_name` varchar(200) NOT NULL COMMENT '日历名称',
  `calendar` blob NOT NULL COMMENT '存放持久化calendar对象',
  PRIMARY KEY (`sched_name`,`calendar_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='日历信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_calendars`
--

LOCK TABLES `qrtz_calendars` WRITE;
/*!40000 ALTER TABLE `qrtz_calendars` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_calendars` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_cron_triggers`
--

DROP TABLE IF EXISTS `qrtz_cron_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_cron_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `cron_expression` varchar(200) NOT NULL COMMENT 'cron表达式',
  `time_zone_id` varchar(80) DEFAULT NULL COMMENT '时区',
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`),
  CONSTRAINT `qrtz_cron_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='Cron类型的触发器表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_cron_triggers`
--

LOCK TABLES `qrtz_cron_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_cron_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_cron_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_fired_triggers`
--

DROP TABLE IF EXISTS `qrtz_fired_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_fired_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `entry_id` varchar(95) NOT NULL COMMENT '调度器实例id',
  `trigger_name` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `instance_name` varchar(200) NOT NULL COMMENT '调度器实例名',
  `fired_time` bigint NOT NULL COMMENT '触发的时间',
  `sched_time` bigint NOT NULL COMMENT '定时器制定的时间',
  `priority` int NOT NULL COMMENT '优先级',
  `state` varchar(16) NOT NULL COMMENT '状态',
  `job_name` varchar(200) DEFAULT NULL COMMENT '任务名称',
  `job_group` varchar(200) DEFAULT NULL COMMENT '任务组名',
  `is_nonconcurrent` varchar(1) DEFAULT NULL COMMENT '是否并发',
  `requests_recovery` varchar(1) DEFAULT NULL COMMENT '是否接受恢复执行',
  PRIMARY KEY (`sched_name`,`entry_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='已触发的触发器表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_fired_triggers`
--

LOCK TABLES `qrtz_fired_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_fired_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_fired_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_job_details`
--

DROP TABLE IF EXISTS `qrtz_job_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_job_details` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `job_name` varchar(200) NOT NULL COMMENT '任务名称',
  `job_group` varchar(200) NOT NULL COMMENT '任务组名',
  `description` varchar(250) DEFAULT NULL COMMENT '相关介绍',
  `job_class_name` varchar(250) NOT NULL COMMENT '执行任务类名称',
  `is_durable` varchar(1) NOT NULL COMMENT '是否持久化',
  `is_nonconcurrent` varchar(1) NOT NULL COMMENT '是否并发',
  `is_update_data` varchar(1) NOT NULL COMMENT '是否更新数据',
  `requests_recovery` varchar(1) NOT NULL COMMENT '是否接受恢复执行',
  `job_data` blob COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`,`job_name`,`job_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='任务详细信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_job_details`
--

LOCK TABLES `qrtz_job_details` WRITE;
/*!40000 ALTER TABLE `qrtz_job_details` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_job_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_locks`
--

DROP TABLE IF EXISTS `qrtz_locks`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_locks` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `lock_name` varchar(40) NOT NULL COMMENT '悲观锁名称',
  PRIMARY KEY (`sched_name`,`lock_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='存储的悲观锁信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_locks`
--

LOCK TABLES `qrtz_locks` WRITE;
/*!40000 ALTER TABLE `qrtz_locks` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_locks` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_paused_trigger_grps`
--

DROP TABLE IF EXISTS `qrtz_paused_trigger_grps`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_paused_trigger_grps` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  PRIMARY KEY (`sched_name`,`trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='暂停的触发器表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_paused_trigger_grps`
--

LOCK TABLES `qrtz_paused_trigger_grps` WRITE;
/*!40000 ALTER TABLE `qrtz_paused_trigger_grps` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_paused_trigger_grps` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_scheduler_state`
--

DROP TABLE IF EXISTS `qrtz_scheduler_state`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_scheduler_state` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `instance_name` varchar(200) NOT NULL COMMENT '实例名称',
  `last_checkin_time` bigint NOT NULL COMMENT '上次检查时间',
  `checkin_interval` bigint NOT NULL COMMENT '检查间隔时间',
  PRIMARY KEY (`sched_name`,`instance_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='调度器状态表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_scheduler_state`
--

LOCK TABLES `qrtz_scheduler_state` WRITE;
/*!40000 ALTER TABLE `qrtz_scheduler_state` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_scheduler_state` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_simple_triggers`
--

DROP TABLE IF EXISTS `qrtz_simple_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_simple_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `repeat_count` bigint NOT NULL COMMENT '重复的次数统计',
  `repeat_interval` bigint NOT NULL COMMENT '重复的间隔时间',
  `times_triggered` bigint NOT NULL COMMENT '已经触发的次数',
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`),
  CONSTRAINT `qrtz_simple_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='简单触发器的信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_simple_triggers`
--

LOCK TABLES `qrtz_simple_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_simple_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_simple_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_simprop_triggers`
--

DROP TABLE IF EXISTS `qrtz_simprop_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_simprop_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `str_prop_1` varchar(512) DEFAULT NULL COMMENT 'String类型的trigger的第一个参数',
  `str_prop_2` varchar(512) DEFAULT NULL COMMENT 'String类型的trigger的第二个参数',
  `str_prop_3` varchar(512) DEFAULT NULL COMMENT 'String类型的trigger的第三个参数',
  `int_prop_1` int DEFAULT NULL COMMENT 'int类型的trigger的第一个参数',
  `int_prop_2` int DEFAULT NULL COMMENT 'int类型的trigger的第二个参数',
  `long_prop_1` bigint DEFAULT NULL COMMENT 'long类型的trigger的第一个参数',
  `long_prop_2` bigint DEFAULT NULL COMMENT 'long类型的trigger的第二个参数',
  `dec_prop_1` decimal(13,4) DEFAULT NULL COMMENT 'decimal类型的trigger的第一个参数',
  `dec_prop_2` decimal(13,4) DEFAULT NULL COMMENT 'decimal类型的trigger的第二个参数',
  `bool_prop_1` varchar(1) DEFAULT NULL COMMENT 'Boolean类型的trigger的第一个参数',
  `bool_prop_2` varchar(1) DEFAULT NULL COMMENT 'Boolean类型的trigger的第二个参数',
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`),
  CONSTRAINT `qrtz_simprop_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='同步机制的行锁表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_simprop_triggers`
--

LOCK TABLES `qrtz_simprop_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_simprop_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_simprop_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_triggers`
--

DROP TABLE IF EXISTS `qrtz_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `qrtz_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) NOT NULL COMMENT '触发器的名字',
  `trigger_group` varchar(200) NOT NULL COMMENT '触发器所属组的名字',
  `job_name` varchar(200) NOT NULL COMMENT 'qrtz_job_details表job_name的外键',
  `job_group` varchar(200) NOT NULL COMMENT 'qrtz_job_details表job_group的外键',
  `description` varchar(250) DEFAULT NULL COMMENT '相关介绍',
  `next_fire_time` bigint DEFAULT NULL COMMENT '上一次触发时间（毫秒）',
  `prev_fire_time` bigint DEFAULT NULL COMMENT '下一次触发时间（默认为-1表示不触发）',
  `priority` int DEFAULT NULL COMMENT '优先级',
  `trigger_state` varchar(16) NOT NULL COMMENT '触发器状态',
  `trigger_type` varchar(8) NOT NULL COMMENT '触发器的类型',
  `start_time` bigint NOT NULL COMMENT '开始时间',
  `end_time` bigint DEFAULT NULL COMMENT '结束时间',
  `calendar_name` varchar(200) DEFAULT NULL COMMENT '日程表名称',
  `misfire_instr` smallint DEFAULT NULL COMMENT '补偿执行的策略',
  `job_data` blob COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`),
  KEY `sched_name` (`sched_name`,`job_name`,`job_group`),
  CONSTRAINT `qrtz_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `job_name`, `job_group`) REFERENCES `qrtz_job_details` (`sched_name`, `job_name`, `job_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='触发器详细信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_triggers`
--

LOCK TABLES `qrtz_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_config`
--

DROP TABLE IF EXISTS `sys_config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_config` (
  `config_id` int NOT NULL AUTO_INCREMENT COMMENT '参数主键',
  `config_name` varchar(100) DEFAULT '' COMMENT '参数名称',
  `config_key` varchar(100) DEFAULT '' COMMENT '参数键名',
  `config_value` varchar(500) DEFAULT '' COMMENT '参数键值',
  `config_type` char(1) DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='参数配置表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_config`
--

LOCK TABLES `sys_config` WRITE;
/*!40000 ALTER TABLE `sys_config` DISABLE KEYS */;
INSERT INTO `sys_config` VALUES (1,'主框架页-默认皮肤样式名称','sys.index.skinName','skin-blue','Y','admin','2026-02-28 16:59:08','',NULL,'蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow'),(2,'用户管理-账号初始密码','sys.user.initPassword','123456','Y','admin','2026-02-28 16:59:08','',NULL,'初始化密码 123456'),(3,'主框架页-侧边栏主题','sys.index.sideTheme','theme-dark','Y','admin','2026-02-28 16:59:08','',NULL,'深色主题theme-dark，浅色主题theme-light'),(4,'账号自助-验证码开关','sys.account.captchaEnabled','false','Y','admin','2026-02-28 16:59:08','admin','2026-02-28 17:24:59','是否开启验证码功能（true开启，false关闭）'),(5,'账号自助-是否开启用户注册功能','sys.account.registerUser','false','Y','admin','2026-02-28 16:59:08','',NULL,'是否开启注册用户功能（true开启，false关闭）'),(6,'用户登录-黑名单列表','sys.login.blackIPList','','Y','admin','2026-02-28 16:59:08','',NULL,'设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）'),(7,'用户管理-初始密码修改策略','sys.account.initPasswordModify','1','Y','admin','2026-02-28 16:59:08','',NULL,'0：初始密码修改策略关闭，没有任何提示，1：提醒用户，如果未修改初始密码，则在登录时就会提醒修改密码对话框'),(8,'用户管理-账号密码更新周期','sys.account.passwordValidateDays','0','Y','admin','2026-02-28 16:59:08','',NULL,'密码更新周期（填写数字，数据初始化值为0不限制，若修改必须为大于0小于365的正整数），如果超过这个周期登录系统时，则在登录时就会提醒修改密码对话框');
/*!40000 ALTER TABLE `sys_config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_dept`
--

DROP TABLE IF EXISTS `sys_dept`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_dept` (
  `dept_id` bigint NOT NULL AUTO_INCREMENT COMMENT '部门id',
  `parent_id` bigint DEFAULT '0' COMMENT '父部门id',
  `ancestors` varchar(50) DEFAULT '' COMMENT '祖级列表',
  `dept_name` varchar(30) DEFAULT '' COMMENT '部门名称',
  `order_num` int DEFAULT '0' COMMENT '显示顺序',
  `leader` varchar(20) DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) DEFAULT NULL COMMENT '邮箱',
  `status` char(1) DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`)
) ENGINE=InnoDB AUTO_INCREMENT=200 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='部门表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_dept`
--

LOCK TABLES `sys_dept` WRITE;
/*!40000 ALTER TABLE `sys_dept` DISABLE KEYS */;
INSERT INTO `sys_dept` VALUES (100,0,'0','若依科技',0,'若依','15888888888','ry@qq.com','0','0','admin','2026-02-28 16:59:07','',NULL),(101,100,'0,100','深圳总公司',1,'若依','15888888888','ry@qq.com','0','0','admin','2026-02-28 16:59:07','',NULL),(102,100,'0,100','长沙分公司',2,'若依','15888888888','ry@qq.com','0','0','admin','2026-02-28 16:59:07','',NULL),(103,101,'0,100,101','研发部门',1,'若依','15888888888','ry@qq.com','0','0','admin','2026-02-28 16:59:07','',NULL),(104,101,'0,100,101','市场部门',2,'若依','15888888888','ry@qq.com','0','0','admin','2026-02-28 16:59:07','',NULL),(105,101,'0,100,101','测试部门',3,'若依','15888888888','ry@qq.com','0','0','admin','2026-02-28 16:59:07','',NULL),(106,101,'0,100,101','财务部门',4,'若依','15888888888','ry@qq.com','0','0','admin','2026-02-28 16:59:07','',NULL),(107,101,'0,100,101','运维部门',5,'若依','15888888888','ry@qq.com','0','0','admin','2026-02-28 16:59:07','',NULL),(108,102,'0,100,102','市场部门',1,'若依','15888888888','ry@qq.com','0','0','admin','2026-02-28 16:59:07','',NULL),(109,102,'0,100,102','财务部门',2,'若依','15888888888','ry@qq.com','0','0','admin','2026-02-28 16:59:07','',NULL);
/*!40000 ALTER TABLE `sys_dept` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_dict_data`
--

DROP TABLE IF EXISTS `sys_dict_data`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_dict_data` (
  `dict_code` bigint NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int DEFAULT '0' COMMENT '字典排序',
  `dict_label` varchar(100) DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) DEFAULT '' COMMENT '字典类型',
  `css_class` varchar(100) DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) DEFAULT NULL COMMENT '表格回显样式',
  `is_default` char(1) DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='字典数据表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_dict_data`
--

LOCK TABLES `sys_dict_data` WRITE;
/*!40000 ALTER TABLE `sys_dict_data` DISABLE KEYS */;
INSERT INTO `sys_dict_data` VALUES (1,1,'男','0','sys_user_sex','','','Y','0','admin','2026-02-28 16:59:08','',NULL,'性别男'),(2,2,'女','1','sys_user_sex','','','N','0','admin','2026-02-28 16:59:08','',NULL,'性别女'),(3,3,'未知','2','sys_user_sex','','','N','0','admin','2026-02-28 16:59:08','',NULL,'性别未知'),(4,1,'显示','0','sys_show_hide','','primary','Y','0','admin','2026-02-28 16:59:08','',NULL,'显示菜单'),(5,2,'隐藏','1','sys_show_hide','','danger','N','0','admin','2026-02-28 16:59:08','',NULL,'隐藏菜单'),(6,1,'正常','0','sys_normal_disable','','primary','Y','0','admin','2026-02-28 16:59:08','',NULL,'正常状态'),(7,2,'停用','1','sys_normal_disable','','danger','N','0','admin','2026-02-28 16:59:08','',NULL,'停用状态'),(8,1,'正常','0','sys_job_status','','primary','Y','0','admin','2026-02-28 16:59:08','',NULL,'正常状态'),(9,2,'暂停','1','sys_job_status','','danger','N','0','admin','2026-02-28 16:59:08','',NULL,'停用状态'),(10,1,'默认','DEFAULT','sys_job_group','','','Y','0','admin','2026-02-28 16:59:08','',NULL,'默认分组'),(11,2,'系统','SYSTEM','sys_job_group','','','N','0','admin','2026-02-28 16:59:08','',NULL,'系统分组'),(12,1,'是','Y','sys_yes_no','','primary','Y','0','admin','2026-02-28 16:59:08','',NULL,'系统默认是'),(13,2,'否','N','sys_yes_no','','danger','N','0','admin','2026-02-28 16:59:08','',NULL,'系统默认否'),(14,1,'通知','1','sys_notice_type','','warning','Y','0','admin','2026-02-28 16:59:08','',NULL,'通知'),(15,2,'公告','2','sys_notice_type','','success','N','0','admin','2026-02-28 16:59:08','',NULL,'公告'),(16,1,'正常','0','sys_notice_status','','primary','Y','0','admin','2026-02-28 16:59:08','',NULL,'正常状态'),(17,2,'关闭','1','sys_notice_status','','danger','N','0','admin','2026-02-28 16:59:08','',NULL,'关闭状态'),(18,99,'其他','0','sys_oper_type','','info','N','0','admin','2026-02-28 16:59:08','',NULL,'其他操作'),(19,1,'新增','1','sys_oper_type','','info','N','0','admin','2026-02-28 16:59:08','',NULL,'新增操作'),(20,2,'修改','2','sys_oper_type','','info','N','0','admin','2026-02-28 16:59:08','',NULL,'修改操作'),(21,3,'删除','3','sys_oper_type','','danger','N','0','admin','2026-02-28 16:59:08','',NULL,'删除操作'),(22,4,'授权','4','sys_oper_type','','primary','N','0','admin','2026-02-28 16:59:08','',NULL,'授权操作'),(23,5,'导出','5','sys_oper_type','','warning','N','0','admin','2026-02-28 16:59:08','',NULL,'导出操作'),(24,6,'导入','6','sys_oper_type','','warning','N','0','admin','2026-02-28 16:59:08','',NULL,'导入操作'),(25,7,'强退','7','sys_oper_type','','danger','N','0','admin','2026-02-28 16:59:08','',NULL,'强退操作'),(26,8,'生成代码','8','sys_oper_type','','warning','N','0','admin','2026-02-28 16:59:08','',NULL,'生成操作'),(27,9,'清空数据','9','sys_oper_type','','danger','N','0','admin','2026-02-28 16:59:08','',NULL,'清空操作'),(28,1,'成功','0','sys_common_status','','primary','N','0','admin','2026-02-28 16:59:08','',NULL,'正常状态'),(29,2,'失败','1','sys_common_status','','danger','N','0','admin','2026-02-28 16:59:08','',NULL,'停用状态');
/*!40000 ALTER TABLE `sys_dict_data` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_dict_type`
--

DROP TABLE IF EXISTS `sys_dict_type`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_dict_type` (
  `dict_id` bigint NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) DEFAULT '' COMMENT '字典类型',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`),
  UNIQUE KEY `dict_type` (`dict_type`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='字典类型表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_dict_type`
--

LOCK TABLES `sys_dict_type` WRITE;
/*!40000 ALTER TABLE `sys_dict_type` DISABLE KEYS */;
INSERT INTO `sys_dict_type` VALUES (1,'用户性别','sys_user_sex','0','admin','2026-02-28 16:59:08','',NULL,'用户性别列表'),(2,'菜单状态','sys_show_hide','0','admin','2026-02-28 16:59:08','',NULL,'菜单状态列表'),(3,'系统开关','sys_normal_disable','0','admin','2026-02-28 16:59:08','',NULL,'系统开关列表'),(4,'任务状态','sys_job_status','0','admin','2026-02-28 16:59:08','',NULL,'任务状态列表'),(5,'任务分组','sys_job_group','0','admin','2026-02-28 16:59:08','',NULL,'任务分组列表'),(6,'系统是否','sys_yes_no','0','admin','2026-02-28 16:59:08','',NULL,'系统是否列表'),(7,'通知类型','sys_notice_type','0','admin','2026-02-28 16:59:08','',NULL,'通知类型列表'),(8,'通知状态','sys_notice_status','0','admin','2026-02-28 16:59:08','',NULL,'通知状态列表'),(9,'操作类型','sys_oper_type','0','admin','2026-02-28 16:59:08','',NULL,'操作类型列表'),(10,'系统状态','sys_common_status','0','admin','2026-02-28 16:59:08','',NULL,'登录状态列表');
/*!40000 ALTER TABLE `sys_dict_type` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_job`
--

DROP TABLE IF EXISTS `sys_job`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_job` (
  `job_id` bigint NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `job_name` varchar(64) NOT NULL DEFAULT '' COMMENT '任务名称',
  `job_group` varchar(64) NOT NULL DEFAULT 'DEFAULT' COMMENT '任务组名',
  `invoke_target` varchar(500) NOT NULL COMMENT '调用目标字符串',
  `cron_expression` varchar(255) DEFAULT '' COMMENT 'cron执行表达式',
  `misfire_policy` varchar(20) DEFAULT '3' COMMENT '计划执行错误策略（1立即执行 2执行一次 3放弃执行）',
  `concurrent` char(1) DEFAULT '1' COMMENT '是否并发执行（0允许 1禁止）',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1暂停）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT '' COMMENT '备注信息',
  PRIMARY KEY (`job_id`,`job_name`,`job_group`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='定时任务调度表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_job`
--

LOCK TABLES `sys_job` WRITE;
/*!40000 ALTER TABLE `sys_job` DISABLE KEYS */;
INSERT INTO `sys_job` VALUES (1,'系统默认（无参）','DEFAULT','ryTask.ryNoParams','0/10 * * * * ?','3','1','1','admin','2026-02-28 16:59:08','',NULL,''),(2,'系统默认（有参）','DEFAULT','ryTask.ryParams(\'ry\')','0/15 * * * * ?','3','1','1','admin','2026-02-28 16:59:08','',NULL,''),(3,'系统默认（多参）','DEFAULT','ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)','0/20 * * * * ?','3','1','1','admin','2026-02-28 16:59:08','',NULL,'');
/*!40000 ALTER TABLE `sys_job` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_job_log`
--

DROP TABLE IF EXISTS `sys_job_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_job_log` (
  `job_log_id` bigint NOT NULL AUTO_INCREMENT COMMENT '任务日志ID',
  `job_name` varchar(64) NOT NULL COMMENT '任务名称',
  `job_group` varchar(64) NOT NULL COMMENT '任务组名',
  `invoke_target` varchar(500) NOT NULL COMMENT '调用目标字符串',
  `job_message` varchar(500) DEFAULT NULL COMMENT '日志信息',
  `status` char(1) DEFAULT '0' COMMENT '执行状态（0正常 1失败）',
  `exception_info` varchar(2000) DEFAULT '' COMMENT '异常信息',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`job_log_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='定时任务调度日志表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_job_log`
--

LOCK TABLES `sys_job_log` WRITE;
/*!40000 ALTER TABLE `sys_job_log` DISABLE KEYS */;
/*!40000 ALTER TABLE `sys_job_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_logininfor`
--

DROP TABLE IF EXISTS `sys_logininfor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_logininfor` (
  `info_id` bigint NOT NULL AUTO_INCREMENT COMMENT '访问ID',
  `user_name` varchar(50) DEFAULT '' COMMENT '用户账号',
  `ipaddr` varchar(128) DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) DEFAULT '' COMMENT '操作系统',
  `status` char(1) DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
  `msg` varchar(255) DEFAULT '' COMMENT '提示消息',
  `login_time` datetime DEFAULT NULL COMMENT '访问时间',
  PRIMARY KEY (`info_id`),
  KEY `idx_sys_logininfor_s` (`status`),
  KEY `idx_sys_logininfor_lt` (`login_time`)
) ENGINE=InnoDB AUTO_INCREMENT=123 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='系统访问记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_logininfor`
--

LOCK TABLES `sys_logininfor` WRITE;
/*!40000 ALTER TABLE `sys_logininfor` DISABLE KEYS */;
INSERT INTO `sys_logininfor` VALUES (100,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-02-28 17:05:22'),(101,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','退出成功','2026-02-28 17:22:22'),(102,'ry','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-02-28 17:22:27'),(103,'ry','127.0.0.1','内网IP','Edge 145','Windows >=10','0','退出成功','2026-02-28 17:22:32'),(104,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-02-28 17:22:41'),(105,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','退出成功','2026-02-28 17:25:05'),(106,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-02-28 17:25:06'),(107,'admin','127.0.0.1','内网IP','Chrome 145','Windows10','0','登录成功','2026-02-28 17:47:03'),(108,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','退出成功','2026-02-28 18:36:12'),(109,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-02-28 18:36:17'),(110,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-02-28 19:31:03'),(111,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','退出成功','2026-02-28 19:31:03'),(112,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','退出成功','2026-02-28 19:33:06'),(113,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-02-28 19:33:10'),(114,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-02-28 21:24:15'),(115,'admin','127.0.0.1','内网IP','WindowsPowerShell 5.1.26100.2161','Windows 10.0','0','登录成功','2026-02-28 21:39:35'),(116,'admin','127.0.0.1','内网IP','WindowsPowerShell 5.1.26100.2161','Windows 10.0','0','登录成功','2026-02-28 22:00:22'),(117,'admin','127.0.0.1','内网IP','WindowsPowerShell 5.1.26100.2161','Windows 10.0','0','登录成功','2026-02-28 22:00:31'),(118,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-03-01 13:22:31'),(119,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-03-01 15:49:37'),(120,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-03-01 16:57:58'),(121,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-03-01 17:48:02'),(122,'admin','127.0.0.1','内网IP','Edge 145','Windows >=10','0','登录成功','2026-03-01 18:35:29');
/*!40000 ALTER TABLE `sys_logininfor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_menu`
--

DROP TABLE IF EXISTS `sys_menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_menu` (
  `menu_id` bigint NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) NOT NULL COMMENT '菜单名称',
  `parent_id` bigint DEFAULT '0' COMMENT '父菜单ID',
  `order_num` int DEFAULT '0' COMMENT '显示顺序',
  `path` varchar(200) DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) DEFAULT NULL COMMENT '组件路径',
  `query` varchar(255) DEFAULT NULL COMMENT '路由参数',
  `route_name` varchar(50) DEFAULT '' COMMENT '路由名称',
  `is_frame` int DEFAULT '1' COMMENT '是否为外链（0是 1否）',
  `is_cache` int DEFAULT '0' COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` char(1) DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) DEFAULT '#' COMMENT '菜单图标',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2053 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='菜单权限表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_menu`
--

LOCK TABLES `sys_menu` WRITE;
/*!40000 ALTER TABLE `sys_menu` DISABLE KEYS */;
INSERT INTO `sys_menu` VALUES (1,'系统管理',0,1,'system',NULL,'','',1,0,'M','0','0','','system','admin','2026-02-28 16:59:07','',NULL,'系统管理目录'),(2,'系统监控',0,2,'monitor',NULL,'','',1,0,'M','0','0','','monitor','admin','2026-02-28 16:59:07','',NULL,'系统监控目录'),(3,'系统工具',0,3,'tool',NULL,'','',1,0,'M','0','0','','tool','admin','2026-02-28 16:59:07','',NULL,'系统工具目录'),(4,'若依官网',0,4,'http://ruoyi.vip',NULL,'','',0,0,'M','0','0','','guide','admin','2026-02-28 16:59:07','',NULL,'若依官网地址'),(100,'用户管理',1,1,'user','system/user/index','','',1,0,'C','0','0','system:user:list','user','admin','2026-02-28 16:59:07','',NULL,'用户管理菜单'),(101,'角色管理',1,2,'role','system/role/index','','',1,0,'C','0','0','system:role:list','peoples','admin','2026-02-28 16:59:07','',NULL,'角色管理菜单'),(102,'菜单管理',1,3,'menu','system/menu/index','','',1,0,'C','0','0','system:menu:list','tree-table','admin','2026-02-28 16:59:07','',NULL,'菜单管理菜单'),(103,'部门管理',1,4,'dept','system/dept/index','','',1,0,'C','0','0','system:dept:list','tree','admin','2026-02-28 16:59:07','',NULL,'部门管理菜单'),(104,'岗位管理',1,5,'post','system/post/index','','',1,0,'C','0','0','system:post:list','post','admin','2026-02-28 16:59:07','',NULL,'岗位管理菜单'),(105,'字典管理',1,6,'dict','system/dict/index','','',1,0,'C','0','0','system:dict:list','dict','admin','2026-02-28 16:59:07','',NULL,'字典管理菜单'),(106,'参数设置',1,7,'config','system/config/index','','',1,0,'C','0','0','system:config:list','edit','admin','2026-02-28 16:59:07','',NULL,'参数设置菜单'),(107,'通知公告',1,8,'notice','system/notice/index','','',1,0,'C','0','0','system:notice:list','message','admin','2026-02-28 16:59:07','',NULL,'通知公告菜单'),(108,'日志管理',1,9,'log','','','',1,0,'M','0','0','','log','admin','2026-02-28 16:59:07','',NULL,'日志管理菜单'),(109,'在线用户',2,1,'online','monitor/online/index','','',1,0,'C','0','0','monitor:online:list','online','admin','2026-02-28 16:59:07','',NULL,'在线用户菜单'),(110,'定时任务',2,2,'job','monitor/job/index','','',1,0,'C','0','0','monitor:job:list','job','admin','2026-02-28 16:59:07','',NULL,'定时任务菜单'),(111,'数据监控',2,3,'druid','monitor/druid/index','','',1,0,'C','0','0','monitor:druid:list','druid','admin','2026-02-28 16:59:07','',NULL,'数据监控菜单'),(112,'服务监控',2,4,'server','monitor/server/index','','',1,0,'C','0','0','monitor:server:list','server','admin','2026-02-28 16:59:07','',NULL,'服务监控菜单'),(113,'缓存监控',2,5,'cache','monitor/cache/index','','',1,0,'C','0','0','monitor:cache:list','redis','admin','2026-02-28 16:59:07','',NULL,'缓存监控菜单'),(114,'缓存列表',2,6,'cacheList','monitor/cache/list','','',1,0,'C','0','0','monitor:cache:list','redis-list','admin','2026-02-28 16:59:07','',NULL,'缓存列表菜单'),(115,'表单构建',3,1,'build','tool/build/index','','',1,0,'C','0','0','tool:build:list','build','admin','2026-02-28 16:59:07','',NULL,'表单构建菜单'),(116,'代码生成',3,2,'gen','tool/gen/index','','',1,0,'C','0','0','tool:gen:list','code','admin','2026-02-28 16:59:07','',NULL,'代码生成菜单'),(117,'系统接口',3,3,'swagger','tool/swagger/index','','',1,0,'C','0','0','tool:swagger:list','swagger','admin','2026-02-28 16:59:07','',NULL,'系统接口菜单'),(500,'操作日志',108,1,'operlog','monitor/operlog/index','','',1,0,'C','0','0','monitor:operlog:list','form','admin','2026-02-28 16:59:07','',NULL,'操作日志菜单'),(501,'登录日志',108,2,'logininfor','monitor/logininfor/index','','',1,0,'C','0','0','monitor:logininfor:list','logininfor','admin','2026-02-28 16:59:07','',NULL,'登录日志菜单'),(1000,'用户查询',100,1,'','','','',1,0,'F','0','0','system:user:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1001,'用户新增',100,2,'','','','',1,0,'F','0','0','system:user:add','#','admin','2026-02-28 16:59:07','',NULL,''),(1002,'用户修改',100,3,'','','','',1,0,'F','0','0','system:user:edit','#','admin','2026-02-28 16:59:07','',NULL,''),(1003,'用户删除',100,4,'','','','',1,0,'F','0','0','system:user:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1004,'用户导出',100,5,'','','','',1,0,'F','0','0','system:user:export','#','admin','2026-02-28 16:59:07','',NULL,''),(1005,'用户导入',100,6,'','','','',1,0,'F','0','0','system:user:import','#','admin','2026-02-28 16:59:07','',NULL,''),(1006,'重置密码',100,7,'','','','',1,0,'F','0','0','system:user:resetPwd','#','admin','2026-02-28 16:59:07','',NULL,''),(1007,'角色查询',101,1,'','','','',1,0,'F','0','0','system:role:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1008,'角色新增',101,2,'','','','',1,0,'F','0','0','system:role:add','#','admin','2026-02-28 16:59:07','',NULL,''),(1009,'角色修改',101,3,'','','','',1,0,'F','0','0','system:role:edit','#','admin','2026-02-28 16:59:07','',NULL,''),(1010,'角色删除',101,4,'','','','',1,0,'F','0','0','system:role:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1011,'角色导出',101,5,'','','','',1,0,'F','0','0','system:role:export','#','admin','2026-02-28 16:59:07','',NULL,''),(1012,'菜单查询',102,1,'','','','',1,0,'F','0','0','system:menu:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1013,'菜单新增',102,2,'','','','',1,0,'F','0','0','system:menu:add','#','admin','2026-02-28 16:59:07','',NULL,''),(1014,'菜单修改',102,3,'','','','',1,0,'F','0','0','system:menu:edit','#','admin','2026-02-28 16:59:07','',NULL,''),(1015,'菜单删除',102,4,'','','','',1,0,'F','0','0','system:menu:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1016,'部门查询',103,1,'','','','',1,0,'F','0','0','system:dept:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1017,'部门新增',103,2,'','','','',1,0,'F','0','0','system:dept:add','#','admin','2026-02-28 16:59:07','',NULL,''),(1018,'部门修改',103,3,'','','','',1,0,'F','0','0','system:dept:edit','#','admin','2026-02-28 16:59:07','',NULL,''),(1019,'部门删除',103,4,'','','','',1,0,'F','0','0','system:dept:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1020,'岗位查询',104,1,'','','','',1,0,'F','0','0','system:post:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1021,'岗位新增',104,2,'','','','',1,0,'F','0','0','system:post:add','#','admin','2026-02-28 16:59:07','',NULL,''),(1022,'岗位修改',104,3,'','','','',1,0,'F','0','0','system:post:edit','#','admin','2026-02-28 16:59:07','',NULL,''),(1023,'岗位删除',104,4,'','','','',1,0,'F','0','0','system:post:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1024,'岗位导出',104,5,'','','','',1,0,'F','0','0','system:post:export','#','admin','2026-02-28 16:59:07','',NULL,''),(1025,'字典查询',105,1,'#','','','',1,0,'F','0','0','system:dict:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1026,'字典新增',105,2,'#','','','',1,0,'F','0','0','system:dict:add','#','admin','2026-02-28 16:59:07','',NULL,''),(1027,'字典修改',105,3,'#','','','',1,0,'F','0','0','system:dict:edit','#','admin','2026-02-28 16:59:07','',NULL,''),(1028,'字典删除',105,4,'#','','','',1,0,'F','0','0','system:dict:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1029,'字典导出',105,5,'#','','','',1,0,'F','0','0','system:dict:export','#','admin','2026-02-28 16:59:07','',NULL,''),(1030,'参数查询',106,1,'#','','','',1,0,'F','0','0','system:config:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1031,'参数新增',106,2,'#','','','',1,0,'F','0','0','system:config:add','#','admin','2026-02-28 16:59:07','',NULL,''),(1032,'参数修改',106,3,'#','','','',1,0,'F','0','0','system:config:edit','#','admin','2026-02-28 16:59:07','',NULL,''),(1033,'参数删除',106,4,'#','','','',1,0,'F','0','0','system:config:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1034,'参数导出',106,5,'#','','','',1,0,'F','0','0','system:config:export','#','admin','2026-02-28 16:59:07','',NULL,''),(1035,'公告查询',107,1,'#','','','',1,0,'F','0','0','system:notice:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1036,'公告新增',107,2,'#','','','',1,0,'F','0','0','system:notice:add','#','admin','2026-02-28 16:59:07','',NULL,''),(1037,'公告修改',107,3,'#','','','',1,0,'F','0','0','system:notice:edit','#','admin','2026-02-28 16:59:07','',NULL,''),(1038,'公告删除',107,4,'#','','','',1,0,'F','0','0','system:notice:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1039,'操作查询',500,1,'#','','','',1,0,'F','0','0','monitor:operlog:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1040,'操作删除',500,2,'#','','','',1,0,'F','0','0','monitor:operlog:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1041,'日志导出',500,3,'#','','','',1,0,'F','0','0','monitor:operlog:export','#','admin','2026-02-28 16:59:07','',NULL,''),(1042,'登录查询',501,1,'#','','','',1,0,'F','0','0','monitor:logininfor:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1043,'登录删除',501,2,'#','','','',1,0,'F','0','0','monitor:logininfor:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1044,'日志导出',501,3,'#','','','',1,0,'F','0','0','monitor:logininfor:export','#','admin','2026-02-28 16:59:07','',NULL,''),(1045,'账户解锁',501,4,'#','','','',1,0,'F','0','0','monitor:logininfor:unlock','#','admin','2026-02-28 16:59:07','',NULL,''),(1046,'在线查询',109,1,'#','','','',1,0,'F','0','0','monitor:online:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1047,'批量强退',109,2,'#','','','',1,0,'F','0','0','monitor:online:batchLogout','#','admin','2026-02-28 16:59:07','',NULL,''),(1048,'单条强退',109,3,'#','','','',1,0,'F','0','0','monitor:online:forceLogout','#','admin','2026-02-28 16:59:07','',NULL,''),(1049,'任务查询',110,1,'#','','','',1,0,'F','0','0','monitor:job:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1050,'任务新增',110,2,'#','','','',1,0,'F','0','0','monitor:job:add','#','admin','2026-02-28 16:59:07','',NULL,''),(1051,'任务修改',110,3,'#','','','',1,0,'F','0','0','monitor:job:edit','#','admin','2026-02-28 16:59:07','',NULL,''),(1052,'任务删除',110,4,'#','','','',1,0,'F','0','0','monitor:job:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1053,'状态修改',110,5,'#','','','',1,0,'F','0','0','monitor:job:changeStatus','#','admin','2026-02-28 16:59:07','',NULL,''),(1054,'任务导出',110,6,'#','','','',1,0,'F','0','0','monitor:job:export','#','admin','2026-02-28 16:59:07','',NULL,''),(1055,'生成查询',116,1,'#','','','',1,0,'F','0','0','tool:gen:query','#','admin','2026-02-28 16:59:07','',NULL,''),(1056,'生成修改',116,2,'#','','','',1,0,'F','0','0','tool:gen:edit','#','admin','2026-02-28 16:59:07','',NULL,''),(1057,'生成删除',116,3,'#','','','',1,0,'F','0','0','tool:gen:remove','#','admin','2026-02-28 16:59:07','',NULL,''),(1058,'导入代码',116,4,'#','','','',1,0,'F','0','0','tool:gen:import','#','admin','2026-02-28 16:59:07','',NULL,''),(1059,'预览代码',116,5,'#','','','',1,0,'F','0','0','tool:gen:preview','#','admin','2026-02-28 16:59:07','',NULL,''),(1060,'生成代码',116,6,'#','','','',1,0,'F','0','0','tool:gen:code','#','admin','2026-02-28 16:59:07','',NULL,''),(2014,'球馆管理',0,2,'Gymnasium_management',NULL,NULL,'',1,0,'M','0','0',NULL,'#','admin','2026-02-28 19:23:28','',NULL,''),(2015,'球馆管理',2014,1,'courts','manage/courts/index',NULL,'',1,0,'C','0','0','manage:courts:list','#','admin','2026-02-28 19:24:12','',NULL,'球馆管理菜单'),(2016,'球馆管理查询',2015,1,'#','',NULL,'',1,0,'F','0','0','manage:courts:query','#','admin','2026-02-28 19:24:12','',NULL,''),(2017,'球馆管理新增',2015,2,'#','',NULL,'',1,0,'F','0','0','manage:courts:add','#','admin','2026-02-28 19:24:12','',NULL,''),(2018,'球馆管理修改',2015,3,'#','',NULL,'',1,0,'F','0','0','manage:courts:edit','#','admin','2026-02-28 19:24:12','',NULL,''),(2019,'球馆管理删除',2015,4,'#','',NULL,'',1,0,'F','0','0','manage:courts:remove','#','admin','2026-02-28 19:24:12','',NULL,''),(2020,'球馆管理导出',2015,5,'#','',NULL,'',1,0,'F','0','0','manage:courts:export','#','admin','2026-02-28 19:24:12','',NULL,''),(2021,'场地管理',2014,1,'courtsid','manage/courtsid/index',NULL,'',1,0,'C','0','0','manage:courts:list','#','admin','2026-02-28 20:09:56','admin','2026-02-28 20:19:09','球馆管理菜单'),(2022,'球馆管理查询',2021,1,'#','',NULL,'',1,0,'F','0','0','manage:courts:query','#','admin','2026-02-28 20:09:56','',NULL,''),(2023,'球馆管理新增',2021,2,'#','',NULL,'',1,0,'F','0','0','manage:courts:add','#','admin','2026-02-28 20:09:56','',NULL,''),(2024,'球馆管理修改',2021,3,'#','',NULL,'',1,0,'F','0','0','manage:courts:edit','#','admin','2026-02-28 20:09:56','',NULL,''),(2025,'球馆管理删除',2021,4,'#','',NULL,'',1,0,'F','0','0','manage:courts:remove','#','admin','2026-02-28 20:09:56','',NULL,''),(2026,'球馆管理导出',2021,5,'#','',NULL,'',1,0,'F','0','0','manage:courts:export','#','admin','2026-02-28 20:09:56','',NULL,''),(2027,'约球管理',0,2,'Matchmaking_Management',NULL,NULL,'',1,0,'M','0','0',NULL,'#','admin','2026-02-28 20:33:02','',NULL,''),(2028,'约球管理',2027,1,'invites','manage/invites/index',NULL,'',1,0,'C','0','0','manage:invites:list','#','admin','2026-02-28 20:41:18','',NULL,'约球管理菜单'),(2029,'约球管理查询',2028,1,'#','',NULL,'',1,0,'F','0','0','manage:invites:query','#','admin','2026-02-28 20:41:18','',NULL,''),(2030,'约球管理新增',2028,2,'#','',NULL,'',1,0,'F','0','0','manage:invites:add','#','admin','2026-02-28 20:41:18','',NULL,''),(2031,'约球管理修改',2028,3,'#','',NULL,'',1,0,'F','0','0','manage:invites:edit','#','admin','2026-02-28 20:41:18','',NULL,''),(2032,'约球管理删除',2028,4,'#','',NULL,'',1,0,'F','0','0','manage:invites:remove','#','admin','2026-02-28 20:41:18','',NULL,''),(2033,'约球管理导出',2028,5,'#','',NULL,'',1,0,'F','0','0','manage:invites:export','#','admin','2026-02-28 20:41:18','',NULL,''),(2034,'订单管理',0,2,'order_management',NULL,NULL,'',1,0,'M','0','0','','#','admin','2026-03-01 17:16:28','admin','2026-03-01 17:48:11',''),(2035,'锁单管理',2034,1,'badminton_locks','manage/badminton_locks/index',NULL,'',1,0,'C','0','0','badminton_manage:badminton_locks:list','#','admin','2026-03-01 18:40:53','admin','2026-03-01 19:40:31','锁单管理菜单'),(2036,'锁单管理查询',2035,1,'#','',NULL,'',1,0,'F','0','0','badminton_manage:badminton_locks:query','#','admin','2026-03-01 18:40:53','',NULL,''),(2037,'锁单管理新增',2035,2,'#','',NULL,'',1,0,'F','0','0','badminton_manage:badminton_locks:add','#','admin','2026-03-01 18:40:53','',NULL,''),(2038,'锁单管理修改',2035,3,'#','',NULL,'',1,0,'F','0','0','badminton_manage:badminton_locks:edit','#','admin','2026-03-01 18:40:53','',NULL,''),(2039,'锁单管理删除',2035,4,'#','',NULL,'',1,0,'F','0','0','badminton_manage:badminton_locks:remove','#','admin','2026-03-01 18:40:53','',NULL,''),(2040,'锁单管理导出',2035,5,'#','',NULL,'',1,0,'F','0','0','badminton_manage:badminton_locks:export','#','admin','2026-03-01 18:40:53','',NULL,''),(2041,'场地预约管理',2034,1,'bookings','manage/bookings/index',NULL,'',1,0,'C','0','0','badminton_manage:bookings:list','#','admin','2026-03-01 18:40:53','admin','2026-03-01 19:40:39','场地预约管理菜单'),(2042,'场地预约管理查询',2041,1,'#','',NULL,'',1,0,'F','0','0','badminton_manage:bookings:query','#','admin','2026-03-01 18:40:53','',NULL,''),(2043,'场地预约管理新增',2041,2,'#','',NULL,'',1,0,'F','0','0','badminton_manage:bookings:add','#','admin','2026-03-01 18:40:53','',NULL,''),(2044,'场地预约管理修改',2041,3,'#','',NULL,'',1,0,'F','0','0','badminton_manage:bookings:edit','#','admin','2026-03-01 18:40:53','',NULL,''),(2045,'场地预约管理删除',2041,4,'#','',NULL,'',1,0,'F','0','0','badminton_manage:bookings:remove','#','admin','2026-03-01 18:40:53','',NULL,''),(2046,'场地预约管理导出',2041,5,'#','',NULL,'',1,0,'F','0','0','badminton_manage:bookings:export','#','admin','2026-03-01 18:40:53','',NULL,''),(2047,'场地订单管理',2034,1,'orders','manage/orders/index',NULL,'',1,0,'C','0','0','badminton_manage:orders:list','#','admin','2026-03-01 18:40:53','admin','2026-03-01 19:36:33','场地订单管理菜单'),(2048,'场地订单管理查询',2047,1,'#','',NULL,'',1,0,'F','0','0','badminton_manage:orders:query','#','admin','2026-03-01 18:40:53','',NULL,''),(2049,'场地订单管理新增',2047,2,'#','',NULL,'',1,0,'F','0','0','badminton_manage:orders:add','#','admin','2026-03-01 18:40:53','',NULL,''),(2050,'场地订单管理修改',2047,3,'#','',NULL,'',1,0,'F','0','0','badminton_manage:orders:edit','#','admin','2026-03-01 18:40:53','',NULL,''),(2051,'场地订单管理删除',2047,4,'#','',NULL,'',1,0,'F','0','0','badminton_manage:orders:remove','#','admin','2026-03-01 18:40:53','',NULL,''),(2052,'场地订单管理导出',2047,5,'#','',NULL,'',1,0,'F','0','0','badminton_manage:orders:export','#','admin','2026-03-01 18:40:53','',NULL,'');
/*!40000 ALTER TABLE `sys_menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_notice`
--

DROP TABLE IF EXISTS `sys_notice`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_notice` (
  `notice_id` int NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(50) NOT NULL COMMENT '公告标题',
  `notice_type` char(1) NOT NULL COMMENT '公告类型（1通知 2公告）',
  `notice_content` longblob COMMENT '公告内容',
  `status` char(1) DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`notice_id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='通知公告表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_notice`
--

LOCK TABLES `sys_notice` WRITE;
/*!40000 ALTER TABLE `sys_notice` DISABLE KEYS */;
INSERT INTO `sys_notice` VALUES (1,'温馨提醒：2018-07-01 若依新版本发布啦','2',_binary '新版本内容','0','admin','2026-02-28 16:59:09','',NULL,'管理员'),(2,'维护通知：2018-07-01 若依系统凌晨维护','1',_binary '维护内容','0','admin','2026-02-28 16:59:09','',NULL,'管理员');
/*!40000 ALTER TABLE `sys_notice` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_oper_log`
--

DROP TABLE IF EXISTS `sys_oper_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_oper_log` (
  `oper_id` bigint NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title` varchar(50) DEFAULT '' COMMENT '模块标题',
  `business_type` int DEFAULT '0' COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(200) DEFAULT '' COMMENT '方法名称',
  `request_method` varchar(10) DEFAULT '' COMMENT '请求方式',
  `operator_type` int DEFAULT '0' COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` varchar(50) DEFAULT '' COMMENT '操作人员',
  `dept_name` varchar(50) DEFAULT '' COMMENT '部门名称',
  `oper_url` varchar(255) DEFAULT '' COMMENT '请求URL',
  `oper_ip` varchar(128) DEFAULT '' COMMENT '主机地址',
  `oper_location` varchar(255) DEFAULT '' COMMENT '操作地点',
  `oper_param` varchar(2000) DEFAULT '' COMMENT '请求参数',
  `json_result` varchar(2000) DEFAULT '' COMMENT '返回参数',
  `status` int DEFAULT '0' COMMENT '操作状态（0正常 1异常）',
  `error_msg` varchar(2000) DEFAULT '' COMMENT '错误消息',
  `oper_time` datetime DEFAULT NULL COMMENT '操作时间',
  `cost_time` bigint DEFAULT '0' COMMENT '消耗时间',
  PRIMARY KEY (`oper_id`),
  KEY `idx_sys_oper_log_bt` (`business_type`),
  KEY `idx_sys_oper_log_s` (`status`),
  KEY `idx_sys_oper_log_ot` (`oper_time`)
) ENGINE=InnoDB AUTO_INCREMENT=164 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='操作日志记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_oper_log`
--

LOCK TABLES `sys_oper_log` WRITE;
/*!40000 ALTER TABLE `sys_oper_log` DISABLE KEYS */;
INSERT INTO `sys_oper_log` VALUES (100,'参数管理',2,'com.ruoyi.web.controller.system.SysConfigController.edit()','PUT',1,'admin','研发部门','/system/config','127.0.0.1','内网IP','{\"configId\":4,\"configKey\":\"sys.account.captchaEnabled\",\"configName\":\"账号自助-验证码开关\",\"configType\":\"Y\",\"configValue\":\"false\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 16:59:08\",\"params\":{},\"remark\":\"是否开启验证码功能（true开启，false关闭）\",\"updateBy\":\"admin\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 17:24:59',21),(101,'代码生成',6,'com.ruoyi.generator.controller.GenController.importTableSave()','POST',1,'admin','研发部门','/tool/gen/importTable','127.0.0.1','内网IP','{\"tables\":\"courts\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 17:27:03',87),(102,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"courts\",\"className\":\"Courts\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"球馆名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(100)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CoverImage\",\"columnComment\":\"封面图URL\",\"columnId\":3,\"columnName\":\"cover_image\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"imageUpload\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"coverImage\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"详细地址\",\"columnId\":4,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 17:35:46',58),(103,'菜单管理',1,'com.ruoyi.web.controller.system.SysMenuController.add()','POST',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"球馆管理\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":0,\"path\":\"Gymnasium_Management\",\"status\":\"0\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 17:36:31',26),(104,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"courts\",\"className\":\"Courts\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 17:35:46\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"球馆名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(100)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 17:35:46\",\"usableColumn\":false},{\"capJavaField\":\"CoverImage\",\"columnComment\":\"封面图URL\",\"columnId\":3,\"columnName\":\"cover_image\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"imageUpload\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"coverImage\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 17:35:46\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"详细地址\",\"columnId\":4,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdi','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 17:36:43',40),(105,'代码生成',8,'com.ruoyi.generator.controller.GenController.batchGenCode()','GET',1,'admin','研发部门','/tool/gen/batchGenCode','127.0.0.1','内网IP','{\"tables\":\"courts\"}',NULL,0,NULL,'2026-02-28 17:36:46',123),(106,'菜单管理',2,'com.ruoyi.web.controller.system.SysMenuController.edit()','PUT',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"createTime\":\"2026-02-28 17:36:31\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2000,\"menuName\":\"球馆管理\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":0,\"path\":\"Manage\",\"perms\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 17:43:24',32),(107,'菜单管理',2,'com.ruoyi.web.controller.system.SysMenuController.edit()','PUT',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"createTime\":\"2026-02-28 17:36:31\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2000,\"menuName\":\"球馆管理\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":0,\"path\":\"Gymnasium_Management\",\"perms\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 17:44:11',28),(108,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"courts\",\"className\":\"Courts\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 17:36:43\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"球馆名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(100)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 17:36:43\",\"usableColumn\":false},{\"capJavaField\":\"CoverImage\",\"columnComment\":\"封面图URL\",\"columnId\":3,\"columnName\":\"cover_image\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"imageUpload\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"coverImage\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 17:36:43\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"详细地址\",\"columnId\":4,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdi','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:18:43',78),(109,'菜单管理',3,'com.ruoyi.web.controller.system.SysMenuController.remove()','DELETE',1,'admin','研发部门','/system/menu/2001','127.0.0.1','内网IP','2001 ','{\"msg\":\"存在子菜单,不允许删除\",\"code\":601}',0,NULL,'2026-02-28 18:21:29',6),(110,'菜单管理',3,'com.ruoyi.web.controller.system.SysMenuController.remove()','DELETE',1,'admin','研发部门','/system/menu/2002','127.0.0.1','内网IP','2002 ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:21:37',17),(111,'菜单管理',3,'com.ruoyi.web.controller.system.SysMenuController.remove()','DELETE',1,'admin','研发部门','/system/menu/2003','127.0.0.1','内网IP','2003 ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:21:40',14),(112,'菜单管理',3,'com.ruoyi.web.controller.system.SysMenuController.remove()','DELETE',1,'admin','研发部门','/system/menu/2004','127.0.0.1','内网IP','2004 ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:21:42',12),(113,'菜单管理',3,'com.ruoyi.web.controller.system.SysMenuController.remove()','DELETE',1,'admin','研发部门','/system/menu/2006','127.0.0.1','内网IP','2006 ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:21:44',16),(114,'菜单管理',3,'com.ruoyi.web.controller.system.SysMenuController.remove()','DELETE',1,'admin','研发部门','/system/menu/2005','127.0.0.1','内网IP','2005 ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:21:46',15),(115,'菜单管理',3,'com.ruoyi.web.controller.system.SysMenuController.remove()','DELETE',1,'admin','研发部门','/system/menu/2001','127.0.0.1','内网IP','2001 ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:21:48',17),(116,'代码生成',8,'com.ruoyi.generator.controller.GenController.batchGenCode()','GET',1,'admin','研发部门','/tool/gen/batchGenCode','127.0.0.1','内网IP','{\"tables\":\"courts\"}',NULL,0,NULL,'2026-02-28 18:24:10',139),(117,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"courts\",\"className\":\"Courts\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:18:43\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"球馆名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(100)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:18:43\",\"usableColumn\":false},{\"capJavaField\":\"CoverImage\",\"columnComment\":\"封面图URL\",\"columnId\":3,\"columnName\":\"cover_image\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"imageUpload\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"coverImage\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:18:43\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"详细地址\",\"columnId\":4,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdi','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:25:02',45),(118,'代码生成',8,'com.ruoyi.generator.controller.GenController.batchGenCode()','GET',1,'admin','研发部门','/tool/gen/batchGenCode','127.0.0.1','内网IP','{\"tables\":\"courts\"}',NULL,0,NULL,'2026-02-28 18:25:04',31),(119,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"courts\",\"className\":\"Courts\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:25:02\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"球馆名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(100)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:25:02\",\"usableColumn\":false},{\"capJavaField\":\"CoverImage\",\"columnComment\":\"封面图URL\",\"columnId\":3,\"columnName\":\"cover_image\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"imageUpload\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"coverImage\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:25:02\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"详细地址\",\"columnId\":4,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdi','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:29:13',34),(120,'代码生成',8,'com.ruoyi.generator.controller.GenController.batchGenCode()','GET',1,'admin','研发部门','/tool/gen/batchGenCode','127.0.0.1','内网IP','{\"tables\":\"courts\"}',NULL,0,NULL,'2026-02-28 18:29:22',35),(121,'菜单管理',3,'com.ruoyi.web.controller.system.SysMenuController.remove()','DELETE',1,'admin','研发部门','/system/menu/2000','127.0.0.1','内网IP','2000 ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:44:55',23),(122,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"courts\",\"className\":\"Courts\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:29:12\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"球馆名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(100)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:29:12\",\"usableColumn\":false},{\"capJavaField\":\"CoverImage\",\"columnComment\":\"封面图URL\",\"columnId\":3,\"columnName\":\"cover_image\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"imageUpload\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"coverImage\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:29:12\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"详细地址\",\"columnId\":4,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdi','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:45:43',73),(123,'菜单管理',1,'com.ruoyi.web.controller.system.SysMenuController.add()','POST',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"球馆管理\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":0,\"path\":\"Gymnasium_management\",\"status\":\"0\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:56:50',30),(124,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"courts\",\"className\":\"Courts\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:45:43\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"球馆名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(100)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:45:43\",\"usableColumn\":false},{\"capJavaField\":\"CoverImage\",\"columnComment\":\"封面图URL\",\"columnId\":3,\"columnName\":\"cover_image\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"imageUpload\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"coverImage\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:45:43\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"详细地址\",\"columnId\":4,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdi','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 18:57:56',59),(125,'代码生成',8,'com.ruoyi.generator.controller.GenController.batchGenCode()','GET',1,'admin','研发部门','/tool/gen/batchGenCode','127.0.0.1','内网IP','{\"tables\":\"courts\"}',NULL,0,NULL,'2026-02-28 18:57:59',156),(126,'菜单管理',1,'com.ruoyi.web.controller.system.SysMenuController.add()','POST',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"球馆管理\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":0,\"path\":\"Gymnasium_management\",\"status\":\"0\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 19:23:28',137),(127,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"courts\",\"className\":\"Courts\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:57:56\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"球馆名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(100)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:57:56\",\"usableColumn\":false},{\"capJavaField\":\"CoverImage\",\"columnComment\":\"封面图URL\",\"columnId\":3,\"columnName\":\"cover_image\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"imageUpload\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"coverImage\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2026-02-28 18:57:56\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"详细地址\",\"columnId\":4,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 17:27:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdi','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 19:23:47',60),(128,'代码生成',8,'com.ruoyi.generator.controller.GenController.batchGenCode()','GET',1,'admin','研发部门','/tool/gen/batchGenCode','127.0.0.1','内网IP','{\"tables\":\"courts\"}',NULL,0,NULL,'2026-02-28 19:23:49',150),(129,'角色管理',2,'com.ruoyi.web.controller.system.SysRoleController.changeStatus()','PUT',1,'admin','研发部门','/system/role/changeStatus','127.0.0.1','内网IP','{\"admin\":false,\"deptCheckStrictly\":false,\"flag\":false,\"menuCheckStrictly\":false,\"params\":{},\"roleId\":2,\"status\":\"1\",\"updateBy\":\"admin\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 19:30:54',18),(130,'球馆管理',1,'com.cpa.badminton_manage.controller.CourtsController.add()','POST',1,'admin','研发部门','/manage/courts','127.0.0.1','内网IP','{\"address\":\"123\",\"city\":\"重庆\",\"coverImage\":\"/profile/upload/2026/02/28/730_19_20260228200339A001.jpg\",\"district\":\"涪陵\",\"id\":1,\"name\":\"松果\",\"params\":{},\"pricePerHour\":15} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 20:03:49',128),(131,'球馆管理',2,'com.cpa.badminton_manage.controller.CourtsController.edit()','PUT',1,'admin','研发部门','/manage/courts','127.0.0.1','内网IP','{\"address\":\"仙女洞公交站旁\",\"city\":\"重庆\",\"coverImage\":\"/profile/upload/2026/02/28/730_19_20260228200339A001.jpg\",\"createdAt\":\"2026-02-28 20:03:49\",\"description\":\"学习交流\",\"district\":\"涪陵\",\"id\":1,\"name\":\"松果羽毛球技研社\",\"params\":{},\"pricePerHour\":15,\"status\":1,\"updatedAt\":\"2026-02-28 20:03:49\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 20:06:09',13),(132,'代码生成',6,'com.ruoyi.generator.controller.GenController.importTableSave()','POST',1,'admin','研发部门','/tool/gen/importTable','127.0.0.1','内网IP','{\"tables\":\"court_courts\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 20:08:27',68),(133,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"courtsid\",\"className\":\"CourtCourts\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":14,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 20:08:27\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CourtId\",\"columnComment\":\"球馆ID\",\"columnId\":15,\"columnName\":\"court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 20:08:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"courtId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CourtNumber\",\"columnComment\":\"场地编号\",\"columnId\":16,\"columnName\":\"court_number\",\"columnType\":\"varchar(20)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 20:08:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"courtNumber\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Status\",\"columnComment\":\"状态(1:可用 0:维护中)\",\"columnId\":17,\"columnName\":\"status\",\"columnType\":\"tinyint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 20:08:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"radio\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"ja','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 20:09:26',37),(134,'代码生成',8,'com.ruoyi.generator.controller.GenController.batchGenCode()','GET',1,'admin','研发部门','/tool/gen/batchGenCode','127.0.0.1','内网IP','{\"tables\":\"court_courts\"}',NULL,0,NULL,'2026-02-28 20:09:29',128),(135,'菜单管理',2,'com.ruoyi.web.controller.system.SysMenuController.edit()','PUT',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"component\":\"manage/courtsid/index\",\"createTime\":\"2026-02-28 20:09:56\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2021,\"menuName\":\"场地管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2014,\"path\":\"courtsid\",\"perms\":\"manage:courts:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 20:19:09',39),(136,'场地编号',1,'com.cpa.badminton_manage.controller.CourtCourtsController.add()','POST',1,'admin','研发部门','/manage/courtsid','127.0.0.1','内网IP','{\"courtId\":1,\"courtNumber\":\"1\",\"id\":1,\"params\":{}} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 20:19:34',17),(137,'菜单管理',1,'com.ruoyi.web.controller.system.SysMenuController.add()','POST',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"约球管理\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":0,\"path\":\"Matchmaking_Management\",\"status\":\"0\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 20:33:02',22),(138,'代码生成',6,'com.ruoyi.generator.controller.GenController.importTableSave()','POST',1,'admin','研发部门','/tool/gen/importTable','127.0.0.1','内网IP','{\"tables\":\"game_invites,game_comments,game_participants\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 20:33:34',123),(139,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"invites\",\"className\":\"GameInvites\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":25,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 20:33:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PublisherId\",\"columnComment\":\"发布人ID\",\"columnId\":26,\"columnName\":\"publisher_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 20:33:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"publisherId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Title\",\"columnComment\":\"约球标题\",\"columnId\":27,\"columnName\":\"title\",\"columnType\":\"varchar(100)\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 20:33:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"title\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Content\",\"columnComment\":\"自定义文案\",\"columnId\":28,\"columnName\":\"content\",\"columnType\":\"text\",\"createBy\":\"admin\",\"createTime\":\"2026-02-28 20:33:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"editor\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"conten','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-02-28 20:39:22',52),(140,'代码生成',8,'com.ruoyi.generator.controller.GenController.batchGenCode()','GET',1,'admin','研发部门','/tool/gen/batchGenCode','127.0.0.1','内网IP','{\"tables\":\"game_invites\"}',NULL,0,NULL,'2026-02-28 20:39:32',37),(141,'代码生成',6,'com.ruoyi.generator.controller.GenController.importTableSave()','POST',1,'admin','研发部门','/tool/gen/importTable','127.0.0.1','内网IP','{\"tables\":\"orders\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 17:14:40',230),(142,'菜单管理',1,'com.ruoyi.web.controller.system.SysMenuController.add()','POST',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"订单管理\",\"menuType\":\"M\",\"orderNum\":3,\"params\":{},\"parentId\":0,\"path\":\"order_management\",\"status\":\"0\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 17:16:28',28),(143,'菜单管理',2,'com.ruoyi.web.controller.system.SysMenuController.edit()','PUT',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"createTime\":\"2026-03-01 17:16:28\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2034,\"menuName\":\"订单管理\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":0,\"path\":\"order_management\",\"perms\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 17:48:11',32),(144,'代码生成',6,'com.ruoyi.generator.controller.GenController.importTableSave()','POST',1,'admin','研发部门','/tool/gen/importTable','127.0.0.1','内网IP','{\"tables\":\"court_bookings\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 17:49:17',63),(145,'代码生成',6,'com.ruoyi.generator.controller.GenController.importTableSave()','POST',1,'admin','研发部门','/tool/gen/importTable','127.0.0.1','内网IP','{\"tables\":\"court_booking_locks\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 17:49:37',49),(146,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"badminton_locks\",\"className\":\"CourtBookingLocks\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":71,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CourtCourtId\",\"columnComment\":\"场地ID\",\"columnId\":72,\"columnName\":\"court_court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"courtCourtId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"BookingDate\",\"columnComment\":\"预约日期\",\"columnId\":73,\"columnName\":\"booking_date\",\"columnType\":\"date\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"bookingDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StartTime\",\"columnComment\":\"开始时间\",\"columnId\":74,\"columnName\":\"start_time\",\"columnType\":\"time\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 17:57:36',59),(147,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"bookings\",\"className\":\"CourtBookings\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":61,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"预约用户ID\",\"columnId\":62,\"columnName\":\"user_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CourtCourtId\",\"columnComment\":\"场地ID\",\"columnId\":63,\"columnName\":\"court_court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"courtCourtId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"BookingDate\",\"columnComment\":\"预约日期\",\"columnId\":64,\"columnName\":\"booking_date\",\"columnType\":\"date\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"jav','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 17:59:29',48),(148,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"badminton_locks\",\"className\":\"CourtBookingLocks\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":71,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 17:57:36\",\"usableColumn\":false},{\"capJavaField\":\"CourtCourtId\",\"columnComment\":\"场地ID\",\"columnId\":72,\"columnName\":\"court_court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"courtCourtId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 17:57:36\",\"usableColumn\":false},{\"capJavaField\":\"BookingDate\",\"columnComment\":\"预约日期\",\"columnId\":73,\"columnName\":\"booking_date\",\"columnType\":\"date\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"bookingDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 17:57:36\",\"usableColumn\":false},{\"capJavaField\":\"StartTime\",\"columnComment\":\"开始时间\",\"columnId\":74,\"columnName\":\"start_time\",\"columnType\":\"time\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\"','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 18:03:33',28),(149,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"bookings\",\"className\":\"CourtBookings\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":61,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 17:59:29\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"预约用户ID\",\"columnId\":62,\"columnName\":\"user_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 17:59:29\",\"usableColumn\":false},{\"capJavaField\":\"CourtCourtId\",\"columnComment\":\"场地ID\",\"columnId\":63,\"columnName\":\"court_court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"courtCourtId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 17:59:29\",\"usableColumn\":false},{\"capJavaField\":\"BookingDate\",\"columnComment\":\"预约日期\",\"columnId\":64,\"columnName\":\"booking_date\",\"columnType\":\"date\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 18:05:56',30),(150,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"orders\",\"className\":\"Orders\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":46,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OrderNo\",\"columnComment\":\"订单号\",\"columnId\":47,\"columnName\":\"order_no\",\"columnType\":\"varchar(32)\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户ID\",\"columnId\":48,\"columnName\":\"user_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CourtCourtId\",\"columnComment\":\"场地ID\",\"columnId\":49,\"columnName\":\"court_court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"courtCour','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 18:38:29',44),(151,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"bookings\",\"className\":\"CourtBookings\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":61,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:05:56\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"预约用户ID\",\"columnId\":62,\"columnName\":\"user_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:05:56\",\"usableColumn\":false},{\"capJavaField\":\"CourtCourtId\",\"columnComment\":\"场地ID\",\"columnId\":63,\"columnName\":\"court_court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"courtCourtId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:05:56\",\"usableColumn\":false},{\"capJavaField\":\"BookingDate\",\"columnComment\":\"预约日期\",\"columnId\":64,\"columnName\":\"booking_date\",\"columnType\":\"date\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 18:38:38',36),(152,'代码生成',8,'com.ruoyi.generator.controller.GenController.batchGenCode()','GET',1,'admin','研发部门','/tool/gen/batchGenCode','127.0.0.1','内网IP','{\"tables\":\"orders,court_bookings,court_booking_locks\"}',NULL,0,NULL,'2026-03-01 18:38:50',187),(153,'菜单管理',2,'com.ruoyi.web.controller.system.SysMenuController.edit()','PUT',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"component\":\"manage/orders/index\",\"createTime\":\"2026-03-01 18:40:53\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2047,\"menuName\":\"场地订单管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"path\":\"orders\",\"perms\":\"badminton_manage:orders:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 18:59:12',31),(154,'菜单管理',2,'com.ruoyi.web.controller.system.SysMenuController.edit()','PUT',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"component\":\"badminton_manage/orders/index\",\"createTime\":\"2026-03-01 18:40:53\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2047,\"menuName\":\"场地订单管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"path\":\"orders\",\"perms\":\"badminton_manage:orders:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 19:19:03',19),(155,'菜单管理',2,'com.ruoyi.web.controller.system.SysMenuController.edit()','PUT',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"component\":\"manage/badminton_locks/index\",\"createTime\":\"2026-03-01 18:40:53\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2047,\"menuName\":\"场地订单管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"path\":\"orders\",\"perms\":\"badminton_manage:orders:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 19:35:21',19),(156,'菜单管理',2,'com.ruoyi.web.controller.system.SysMenuController.edit()','PUT',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"component\":\"manage/orders/index\",\"createTime\":\"2026-03-01 18:40:53\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2047,\"menuName\":\"场地订单管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"path\":\"orders\",\"perms\":\"badminton_manage:orders:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 19:36:33',19),(157,'菜单管理',2,'com.ruoyi.web.controller.system.SysMenuController.edit()','PUT',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"component\":\"manage/badminton_locks/index\",\"createTime\":\"2026-03-01 18:40:53\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2035,\"menuName\":\"锁单管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"path\":\"badminton_locks\",\"perms\":\"badminton_manage:badminton_locks:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 19:40:31',25),(158,'菜单管理',2,'com.ruoyi.web.controller.system.SysMenuController.edit()','PUT',1,'admin','研发部门','/system/menu','127.0.0.1','内网IP','{\"children\":[],\"component\":\"manage/bookings/index\",\"createTime\":\"2026-03-01 18:40:53\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2041,\"menuName\":\"场地预约管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"path\":\"bookings\",\"perms\":\"badminton_manage:bookings:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 19:40:39',30),(159,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"orders\",\"className\":\"Orders\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":46,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:38:29\",\"usableColumn\":false},{\"capJavaField\":\"OrderNo\",\"columnComment\":\"订单号\",\"columnId\":47,\"columnName\":\"order_no\",\"columnType\":\"varchar(32)\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:38:29\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户ID\",\"columnId\":48,\"columnName\":\"user_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:38:29\",\"usableColumn\":false},{\"capJavaField\":\"CourtCourtId\",\"columnComment\":\"场地ID\",\"columnId\":49,\"columnName\":\"court_court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIn','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 19:47:57',78),(160,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"badminton_locks\",\"className\":\"CourtBookingLocks\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":71,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:03:33\",\"usableColumn\":false},{\"capJavaField\":\"CourtCourtId\",\"columnComment\":\"场地ID\",\"columnId\":72,\"columnName\":\"court_court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"courtCourtId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:03:33\",\"usableColumn\":false},{\"capJavaField\":\"BookingDate\",\"columnComment\":\"预约日期\",\"columnId\":73,\"columnName\":\"booking_date\",\"columnType\":\"date\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"bookingDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:03:33\",\"usableColumn\":false},{\"capJavaField\":\"StartTime\",\"columnComment\":\"开始时间\",\"columnId\":74,\"columnName\":\"start_time\",\"columnType\":\"time\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\"','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 19:48:06',28),(161,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"bookings\",\"className\":\"CourtBookings\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":61,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:38:38\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"预约用户ID\",\"columnId\":62,\"columnName\":\"user_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:38:38\",\"usableColumn\":false},{\"capJavaField\":\"CourtCourtId\",\"columnComment\":\"场地ID\",\"columnId\":63,\"columnName\":\"court_court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"courtCourtId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 18:38:38\",\"usableColumn\":false},{\"capJavaField\":\"BookingDate\",\"columnComment\":\"预约日期\",\"columnId\":64,\"columnName\":\"booking_date\",\"columnType\":\"date\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:49:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 19:48:14',31),(162,'代码生成',2,'com.ruoyi.generator.controller.GenController.editSave()','PUT',1,'admin','研发部门','/tool/gen','127.0.0.1','内网IP','{\"businessName\":\"orders\",\"className\":\"Orders\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键ID\",\"columnId\":46,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 19:47:57\",\"usableColumn\":false},{\"capJavaField\":\"OrderNo\",\"columnComment\":\"订单号\",\"columnId\":47,\"columnName\":\"order_no\",\"columnType\":\"varchar(32)\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 19:47:57\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户ID\",\"columnId\":48,\"columnName\":\"user_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2026-03-01 19:47:57\",\"usableColumn\":false},{\"capJavaField\":\"CourtCourtId\",\"columnComment\":\"场地ID\",\"columnId\":49,\"columnName\":\"court_court_id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2026-03-01 17:14:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIn','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2026-03-01 19:48:20',51),(163,'代码生成',8,'com.ruoyi.generator.controller.GenController.batchGenCode()','GET',1,'admin','研发部门','/tool/gen/batchGenCode','127.0.0.1','内网IP','{\"tables\":\"orders,court_bookings,court_booking_locks\"}',NULL,0,NULL,'2026-03-01 19:48:31',195);
/*!40000 ALTER TABLE `sys_oper_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_post`
--

DROP TABLE IF EXISTS `sys_post`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_post` (
  `post_id` bigint NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `post_code` varchar(64) NOT NULL COMMENT '岗位编码',
  `post_name` varchar(50) NOT NULL COMMENT '岗位名称',
  `post_sort` int NOT NULL COMMENT '显示顺序',
  `status` char(1) NOT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`post_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='岗位信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_post`
--

LOCK TABLES `sys_post` WRITE;
/*!40000 ALTER TABLE `sys_post` DISABLE KEYS */;
INSERT INTO `sys_post` VALUES (1,'ceo','董事长',1,'0','admin','2026-02-28 16:59:07','',NULL,''),(2,'se','项目经理',2,'0','admin','2026-02-28 16:59:07','',NULL,''),(3,'hr','人力资源',3,'0','admin','2026-02-28 16:59:07','',NULL,''),(4,'user','普通员工',4,'0','admin','2026-02-28 16:59:07','',NULL,'');
/*!40000 ALTER TABLE `sys_post` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_role`
--

DROP TABLE IF EXISTS `sys_role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_role` (
  `role_id` bigint NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) NOT NULL COMMENT '角色权限字符串',
  `role_sort` int NOT NULL COMMENT '显示顺序',
  `data_scope` char(1) DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `menu_check_strictly` tinyint(1) DEFAULT '1' COMMENT '菜单树选择项是否关联显示',
  `dept_check_strictly` tinyint(1) DEFAULT '1' COMMENT '部门树选择项是否关联显示',
  `status` char(1) NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='角色信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_role`
--

LOCK TABLES `sys_role` WRITE;
/*!40000 ALTER TABLE `sys_role` DISABLE KEYS */;
INSERT INTO `sys_role` VALUES (1,'超级管理员','admin',1,'1',1,1,'0','0','admin','2026-02-28 16:59:07','',NULL,'超级管理员'),(2,'普通角色','common',2,'2',0,0,'1','0','admin','2026-02-28 16:59:07','admin','2026-02-28 19:30:54','普通角色');
/*!40000 ALTER TABLE `sys_role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_role_dept`
--

DROP TABLE IF EXISTS `sys_role_dept`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_role_dept` (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `dept_id` bigint NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`,`dept_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='角色和部门关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_role_dept`
--

LOCK TABLES `sys_role_dept` WRITE;
/*!40000 ALTER TABLE `sys_role_dept` DISABLE KEYS */;
INSERT INTO `sys_role_dept` VALUES (2,100),(2,101),(2,105);
/*!40000 ALTER TABLE `sys_role_dept` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_role_menu`
--

DROP TABLE IF EXISTS `sys_role_menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_role_menu` (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `menu_id` bigint NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`,`menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='角色和菜单关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_role_menu`
--

LOCK TABLES `sys_role_menu` WRITE;
/*!40000 ALTER TABLE `sys_role_menu` DISABLE KEYS */;
INSERT INTO `sys_role_menu` VALUES (2,1),(2,2),(2,3),(2,4),(2,100),(2,101),(2,102),(2,103),(2,104),(2,105),(2,106),(2,107),(2,108),(2,109),(2,110),(2,111),(2,112),(2,113),(2,114),(2,115),(2,116),(2,117),(2,500),(2,501),(2,1000),(2,1001),(2,1002),(2,1003),(2,1004),(2,1005),(2,1006),(2,1007),(2,1008),(2,1009),(2,1010),(2,1011),(2,1012),(2,1013),(2,1014),(2,1015),(2,1016),(2,1017),(2,1018),(2,1019),(2,1020),(2,1021),(2,1022),(2,1023),(2,1024),(2,1025),(2,1026),(2,1027),(2,1028),(2,1029),(2,1030),(2,1031),(2,1032),(2,1033),(2,1034),(2,1035),(2,1036),(2,1037),(2,1038),(2,1039),(2,1040),(2,1041),(2,1042),(2,1043),(2,1044),(2,1045),(2,1046),(2,1047),(2,1048),(2,1049),(2,1050),(2,1051),(2,1052),(2,1053),(2,1054),(2,1055),(2,1056),(2,1057),(2,1058),(2,1059),(2,1060);
/*!40000 ALTER TABLE `sys_role_menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_user`
--

DROP TABLE IF EXISTS `sys_user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_user` (
  `user_id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `dept_id` bigint DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) NOT NULL COMMENT '用户昵称',
  `user_type` varchar(2) DEFAULT '00' COMMENT '用户类型（00系统用户）',
  `email` varchar(50) DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) DEFAULT '' COMMENT '手机号码',
  `sex` char(1) DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(100) DEFAULT '' COMMENT '头像地址',
  `password` varchar(100) DEFAULT '' COMMENT '密码',
  `status` char(1) DEFAULT '0' COMMENT '账号状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) DEFAULT '' COMMENT '最后登录IP',
  `login_date` datetime DEFAULT NULL COMMENT '最后登录时间',
  `pwd_update_date` datetime DEFAULT NULL COMMENT '密码最后更新时间',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_user`
--

LOCK TABLES `sys_user` WRITE;
/*!40000 ALTER TABLE `sys_user` DISABLE KEYS */;
INSERT INTO `sys_user` VALUES (1,103,'admin','若依','00','ry@163.com','15888888888','1','','$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2','0','0','127.0.0.1','2026-03-01 18:35:29','2026-02-28 16:59:07','admin','2026-02-28 16:59:07','',NULL,'管理员'),(2,105,'ry','若依','00','ry@qq.com','15666666666','1','','$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2','0','0','127.0.0.1','2026-02-28 17:22:28','2026-02-28 16:59:07','admin','2026-02-28 16:59:07','',NULL,'测试员');
/*!40000 ALTER TABLE `sys_user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_user_post`
--

DROP TABLE IF EXISTS `sys_user_post`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_user_post` (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `post_id` bigint NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`,`post_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户与岗位关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_user_post`
--

LOCK TABLES `sys_user_post` WRITE;
/*!40000 ALTER TABLE `sys_user_post` DISABLE KEYS */;
INSERT INTO `sys_user_post` VALUES (1,1),(2,2);
/*!40000 ALTER TABLE `sys_user_post` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_user_role`
--

DROP TABLE IF EXISTS `sys_user_role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_user_role` (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`,`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户和角色关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_user_role`
--

LOCK TABLES `sys_user_role` WRITE;
/*!40000 ALTER TABLE `sys_user_role` DISABLE KEYS */;
INSERT INTO `sys_user_role` VALUES (1,1),(2,2);
/*!40000 ALTER TABLE `sys_user_role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_auths`
--

DROP TABLE IF EXISTS `user_auths`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_auths` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '关联用户ID',
  `auth_type` varchar(20) NOT NULL COMMENT '认证类型(weixin/alipay)',
  `auth_id` varchar(100) NOT NULL COMMENT '第三方平台openid',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_auth_type_auth_id` (`auth_type`,`auth_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='第三方登录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_auths`
--

LOCK TABLES `user_auths` WRITE;
/*!40000 ALTER TABLE `user_auths` DISABLE KEYS */;
INSERT INTO `user_auths` VALUES (1,1,'weixin','wx_openid_001','2026-02-28 21:22:20'),(2,2,'weixin','wx_openid_002','2026-02-28 21:22:20'),(3,3,'alipay','ali_openid_003','2026-02-28 21:22:20'),(4,4,'weixin','wx_openid_004','2026-02-28 21:22:20'),(5,5,'alipay','ali_openid_005','2026-02-28 21:22:20'),(6,6,'weixin','wx_openid_006','2026-02-28 21:22:20'),(7,7,'weixin','wx_openid_007','2026-02-28 21:22:20'),(8,8,'alipay','ali_openid_008','2026-02-28 21:22:20'),(9,9,'weixin','wx_openid_009','2026-02-28 21:22:20'),(10,10,'weixin','wx_openid_010','2026-02-28 21:22:20');
/*!40000 ALTER TABLE `user_auths` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_profiles`
--

DROP TABLE IF EXISTS `user_profiles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_profiles` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '关联用户ID',
  `total_matches` int DEFAULT '0' COMMENT '总场次',
  `win_count` int DEFAULT '0' COMMENT '胜场',
  `win_rate` decimal(5,2) DEFAULT '0.00' COMMENT '胜率',
  `preferred_time` json DEFAULT NULL COMMENT '偏好时间段',
  `preferred_courts` json DEFAULT NULL COMMENT '常去球馆ID数组',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户扩展信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_profiles`
--

LOCK TABLES `user_profiles` WRITE;
/*!40000 ALTER TABLE `user_profiles` DISABLE KEYS */;
INSERT INTO `user_profiles` VALUES (1,1,150,90,60.00,'[{\"end\": \"21:00\", \"start\": \"19:00\", \"weekday\": 1}, {\"end\": \"21:00\", \"start\": \"19:00\", \"weekday\": 3}]','[1, 2, 3]','2026-02-28 21:22:20','2026-02-28 21:22:20'),(2,2,80,40,50.00,'[{\"end\": \"17:00\", \"start\": \"14:00\", \"weekday\": 6}]','[1, 4]','2026-02-28 21:22:20','2026-02-28 21:22:20'),(3,3,20,5,25.00,'[{\"end\": \"20:00\", \"start\": \"18:00\", \"weekday\": 2}]','[5, 6]','2026-02-28 21:22:20','2026-02-28 21:22:20'),(4,4,300,240,80.00,'[{\"end\": \"22:00\", \"start\": \"19:00\", \"weekday\": 5}, {\"end\": \"18:00\", \"start\": \"14:00\", \"weekday\": 7}]','[1, 2, 4]','2026-02-28 21:22:20','2026-02-28 21:22:20'),(5,5,200,120,60.00,'[{\"end\": \"22:00\", \"start\": \"20:00\", \"weekday\": 1}]','[7, 8]','2026-02-28 21:22:20','2026-02-28 21:22:20'),(6,6,10,2,20.00,'[{\"end\": \"20:00\", \"start\": \"18:00\", \"weekday\": 3}]','[1]','2026-02-28 21:22:20','2026-02-28 21:22:20'),(7,7,50,20,40.00,'[{\"end\": \"12:00\", \"start\": \"10:00\", \"weekday\": 6}]','[5, 6]','2026-02-28 21:22:20','2026-02-28 21:22:20'),(8,8,100,60,60.00,'[{\"end\": \"21:00\", \"start\": \"19:00\", \"weekday\": 2}]','[2, 3]','2026-02-28 21:22:20','2026-02-28 21:22:20'),(9,9,120,72,60.00,'[{\"end\": \"18:00\", \"start\": \"15:00\", \"weekday\": 7}]','[4, 5]','2026-02-28 21:22:20','2026-02-28 21:22:20'),(10,10,180,108,60.00,'[{\"end\": \"22:00\", \"start\": \"20:00\", \"weekday\": 4}]','[7, 8]','2026-02-28 21:22:20','2026-02-28 21:22:20');
/*!40000 ALTER TABLE `user_profiles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `phone` varchar(11) NOT NULL COMMENT '手机号',
  `password` varchar(255) DEFAULT NULL COMMENT '密码(加密存储)',
  `nickname` varchar(50) DEFAULT NULL COMMENT '昵称',
  `avatar_url` varchar(255) DEFAULT NULL COMMENT '头像URL',
  `badminton_level` tinyint DEFAULT NULL COMMENT '中羽等级(1-9)',
  `province` varchar(50) DEFAULT NULL COMMENT '省份',
  `city` varchar(50) DEFAULT NULL COMMENT '城市',
  `district` varchar(50) DEFAULT NULL COMMENT '区县',
  `city_code` varchar(20) DEFAULT NULL COMMENT '城市代码',
  `school` varchar(100) DEFAULT NULL COMMENT '学校',
  `status` tinyint DEFAULT '1' COMMENT '角色和状态(1:普通用户 2:管理员 0:禁用)',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `user_key` varchar(255) DEFAULT NULL COMMENT '用户安全标识',
  `online_status` tinyint DEFAULT '0' COMMENT '0:离线 1:在线',
  `last_heartbeat_time` datetime DEFAULT NULL COMMENT '最后心跳时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_phone` (`phone`),
  KEY `idx_badminton_level` (`badminton_level`),
  KEY `idx_city` (`city`),
  KEY `idx_city_code` (`city_code`),
  KEY `idx_online_heartbeat` (`online_status`,`last_heartbeat_time`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户主表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'13800138001','123456','羽球达人阿明','https://example.com/avatar1.jpg',6,'北京','北京','海淀区',NULL,'北京大学',1,'2026-02-28 21:22:20','2026-03-03 18:35:11',NULL,0,NULL),(2,'13800138002','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','快乐羽毛','https://example.com/avatar2.jpg',4,'北京','北京','朝阳区',NULL,'清华大学',1,'2026-02-28 21:22:20','2026-03-03 18:35:42',NULL,0,NULL),(3,'13800138003','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','小白学球','https://example.com/avatar3.jpg',2,'上海市','上海','浦东新区',NULL,'复旦大学',1,'2026-02-28 21:22:20','2026-03-03 18:35:42',NULL,0,NULL),(4,'13800138004','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','球王老李','https://example.com/avatar4.jpg',8,'广东省','广州','天河区',NULL,'中山大学',1,'2026-02-28 21:22:20','2026-03-03 18:35:42',NULL,0,NULL),(5,'13800138005','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','运动健将','https://example.com/avatar5.jpg',7,NULL,'深圳','南山区',NULL,'深圳大学',1,'2026-02-28 21:22:20','2026-02-28 21:22:20',NULL,0,NULL),(6,'13800138006','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','羽毛球新手','https://example.com/avatar6.jpg',1,NULL,'北京','西城区',NULL,'人民大学',1,'2026-02-28 21:22:20','2026-02-28 21:22:20',NULL,0,NULL),(7,'13800138007','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','网球转羽毛球','https://example.com/avatar7.jpg',3,NULL,'上海','徐汇区',NULL,'上海交大',1,'2026-02-28 21:22:20','2026-02-28 21:22:20',NULL,0,NULL),(8,'13800138008','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','周末球员','https://example.com/avatar8.jpg',5,NULL,'北京','朝阳区',NULL,'北京科技大学',1,'2026-02-28 21:22:20','2026-02-28 21:22:20',NULL,0,NULL),(9,'13800138009','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','球馆常客','https://example.com/avatar9.jpg',5,NULL,'广州','海珠区',NULL,'暨南大学',1,'2026-02-28 21:22:20','2026-02-28 21:22:20',NULL,0,NULL),(10,'13800138010','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','运动爱好者','https://example.com/avatar10.jpg',6,NULL,'深圳','福田区',NULL,'深圳技术大学',1,'2026-02-28 21:22:20','2026-02-28 21:22:20',NULL,0,NULL),(13,'13800138011','$2a$10$m6w2g.jF5san07rN5uPjhOzRES0Niib6Rt/NUtAdyBGpAURy1US1m','用户13800138011',NULL,0,NULL,NULL,NULL,NULL,NULL,1,'2026-03-03 13:28:48','2026-03-03 13:28:48','9a1012b52c7d4ac08feb1d4b34d06add',0,NULL),(14,'13800138012','$2a$10$5oMcSL9bgQTgzPw7gbLtFOqs2pgzgZL8K6doS8y/aCl1o9tImY4NG','阎诗雨','http://26.88.17.21:9000/badminton-files/2026/03/18/f76ec9b2a6e34bdfb2286f762fa6cd6c_1773847666367.jpg',8,'重庆市','重庆市','涪陵区','500102','重庆大学',1,'2026-03-03 13:30:34','2026-03-23 16:56:42','3130ae3a5c314a3ba0e27a37d92aae99',0,'2026-03-23 16:56:18');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-03-23 17:19:00
