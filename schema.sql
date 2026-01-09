-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: iron_shop_db
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `cloth_rate`
--

DROP TABLE IF EXISTS `cloth_rate`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cloth_rate` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cloth_name` varchar(255) NOT NULL,
  `rate` double NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_lpqv0o2exfpa30ehjuoxmru64` (`cloth_name`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cloth_rate`
--

LOCK TABLES `cloth_rate` WRITE;
/*!40000 ALTER TABLE `cloth_rate` DISABLE KEYS */;
INSERT INTO `cloth_rate` VALUES (1,'Shirt',20),(2,'Pant',20),(3,'Saree',30),(4,'Jacket',20),(6,'kurta',15),(7,'Skirt',20),(10,'Dhoti',20);
/*!40000 ALTER TABLE `cloth_rate` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `customer_orders`
--

DROP TABLE IF EXISTS `customer_orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `customer_orders` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `customer_name` varchar(255) DEFAULT NULL,
  `customer_phone` varchar(255) DEFAULT NULL,
  `dispatch_date` date DEFAULT NULL,
  `entry_date` date DEFAULT NULL,
  `items_summary` varchar(255) DEFAULT NULL,
  `payment_status` varchar(255) DEFAULT NULL,
  `total_amount` double NOT NULL,
  `work_status` varchar(255) DEFAULT NULL,
  `payment_mode` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `customer_orders`
--

LOCK TABLES `customer_orders` WRITE;
/*!40000 ALTER TABLE `customer_orders` DISABLE KEYS */;
INSERT INTO `customer_orders` VALUES (1,'Kichu','9090908989','2025-12-29','2025-12-23','Shirt(5) Saree(4) ','Completed',310,'Completed','Cash on Delivery'),(3,'Achu','5454767690','2025-12-30','2025-12-26','Shirt(4) Pant(2) Saree(4) kurta(3) ','Completed',365,'Completed','Cash on Delivery'),(4,'Parvathy','9089809055','2025-12-30','2025-12-26','Saree(3) ','Completed',120,'Completed','Online'),(5,'Abhu','8989676767','2025-12-29','2025-12-26','Shirt(5) Pant(5) ','Completed',250,'Completed','Cash on Delivery'),(6,'Asha','6767454546','2026-01-01','2025-12-30','Shirt(3) Pant(2) Saree(5) kurta(2) Dhoti(2) ','Completed',400,'Completed','Cash on Delivery'),(7,'Ram','1232323456','2026-01-02','2026-01-01','Shirt(5) Pant(4) ','Completed',230,'Completed','Cash on Delivery'),(8,'Wilson','9898090909','2026-01-06','2026-01-02','Shirt(5) Pant(5) kurta(4) ','Completed',310,'Completed','Cash on Delivery'),(9,'Devassy','2787878790','2026-01-07','2026-01-05','Shirt(5) Saree(1) Dhoti(4) ','Completed',270,'Completed','Cash on Delivery'),(10,'Thobiyas','9890898909','2026-01-07','2026-01-05','Shirt(4) Dhoti(2) ','Completed',160,'Completed','Cash on Delivery'),(11,'Moly','8978098908','2026-01-09','2026-01-05','Shirt(5) Saree(4) ','Completed',270,'Completed','Cash on Delivery'),(12,'Appunni','4345756907','2026-01-09','2026-01-06','Shirt(2) kurta(3) Dhoti(5) ','Completed',205,'Completed','Cash on Delivery'),(13,'Jillcy','9898654334','2026-01-09','2026-01-07','Shirt(5) Saree(3) Dhoti(2) ','Completed',280,'Completed','Cash on Delivery'),(14,'Hanna','2323232323','2026-01-10','2026-01-07','Shirt(2) kurta(3) ','Pending',105,'Completed','Online'),(15,'Mary','98980975654','2026-01-09','2026-01-08','Shirt(2) Saree(1) ','Completed',90,'Pending','Cash on Delivery'),(16,'Jose','9089765645','2026-01-09','2026-01-05','Shirt(6) Pant(6) kurta(2) Skirt(1) ','Pending',290,'Pending','Online');
/*!40000 ALTER TABLE `customer_orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shop_expenses`
--

DROP TABLE IF EXISTS `shop_expenses`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `shop_expenses` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `amount` double NOT NULL,
  `category` varchar(255) DEFAULT NULL,
  `date` date DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `payment_mode` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shop_expenses`
--

LOCK TABLES `shop_expenses` WRITE;
/*!40000 ALTER TABLE `shop_expenses` DISABLE KEYS */;
INSERT INTO `shop_expenses` VALUES (1,12000,'Salary','2026-01-09','Ramu','Online/UPI','Paid'),(2,10000,'Salary','2026-01-09','Prem Raj','Cash','Paid'),(3,300,'General','2026-01-09','electricity','Cash','Paid'),(5,200,'General','2025-12-17','electricity','Online/UPI','Paid'),(7,5000,'General','2026-01-09','rent','Online/UPI','Paid'),(12,450,'General','2026-01-09','damage','Cash','Paid'),(13,20,'General','2026-01-09','tea','Cash','Paid'),(14,30,'General','2026-01-09','jgtgn','Cash','Paid'),(15,20,'General','2026-01-09','bwd','Cash','Paid');
/*!40000 ALTER TABLE `shop_expenses` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  `role` varchar(20) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'admin','123','ADMIN'),(2,'worker1','worker','WORKER');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `workers`
--

DROP TABLE IF EXISTS `workers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `workers` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `address` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `salary` double NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `workers`
--

LOCK TABLES `workers` WRITE;
/*!40000 ALTER TABLE `workers` DISABLE KEYS */;
INSERT INTO `workers` VALUES (1,'Chungath (H) Parappur','Ramu','3454343474',12000),(2,'Kalarikkal (H) Tholur','Prem Raj','9898009091',10000),(4,'Chakkalakal(H) Tholur','Suma','4545454545',12000);
/*!40000 ALTER TABLE `workers` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-01-09 20:09:30
