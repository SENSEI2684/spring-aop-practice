CREATE DATABASE  IF NOT EXISTS `turing_jpa` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `turing_jpa`;
-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: turing_jpa
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `actor`
--

DROP TABLE IF EXISTS `actor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `actor` (
  `id` int NOT NULL AUTO_INCREMENT,
  `first_name` varchar(145) DEFAULT NULL,
  `last_name` varchar(145) DEFAULT NULL,
  `birthday` datetime DEFAULT NULL,
  `gender` smallint DEFAULT NULL,
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `actor`
--

LOCK TABLES `actor` WRITE;
/*!40000 ALTER TABLE `actor` DISABLE KEYS */;
INSERT INTO `actor` VALUES (1,'Leonardo','DiCaprio','1974-12-10 00:00:00',0,'2026-01-07 15:00:00','2026-01-07 15:34:26'),(3,'Kate','Winslet','1975-06-10 00:00:00',1,'2026-01-07 15:30:01','2026-01-07 15:30:01'),(4,'FirstName','LastName','1975-06-10 00:00:00',1,'2026-01-07 18:24:47','2026-01-07 18:24:47'),(5,'aung','khant','2026-01-16 21:26:32',0,'2026-01-16 21:27:00','2026-01-16 21:27:00'),(6,'aung','khant','2005-01-16 21:26:32',NULL,'2026-01-16 21:27:46','2026-01-16 21:27:46'),(7,'Ko Nyo','Aye','2005-01-16 21:26:32',0,'2026-01-16 21:28:00','2026-01-16 22:03:17');
/*!40000 ALTER TABLE `actor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `actor_in_movie`
--

DROP TABLE IF EXISTS `actor_in_movie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `actor_in_movie` (
  `id` int NOT NULL AUTO_INCREMENT,
  `movie_id` int DEFAULT NULL,
  `actor_id` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `actor_in_movie`
--

LOCK TABLES `actor_in_movie` WRITE;
/*!40000 ALTER TABLE `actor_in_movie` DISABLE KEYS */;
INSERT INTO `actor_in_movie` VALUES (1,1,1),(2,7,1),(3,7,3),(4,3,4),(5,3,5),(6,3,6),(7,3,7);
/*!40000 ALTER TABLE `actor_in_movie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `bank_account`
--

DROP TABLE IF EXISTS `bank_account`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bank_account` (
  `id` int NOT NULL AUTO_INCREMENT,
  `account_name` varchar(255) DEFAULT NULL,
  `balance` double DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bank_account`
--

LOCK TABLES `bank_account` WRITE;
/*!40000 ALTER TABLE `bank_account` DISABLE KEYS */;
INSERT INTO `bank_account` VALUES (1,'Aung Aung',500,NULL,NULL),(2,'Maung Maung',200,NULL,NULL);
/*!40000 ALTER TABLE `bank_account` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `book`
--

DROP TABLE IF EXISTS `book`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `book` (
  `idbook` int NOT NULL AUTO_INCREMENT,
  `title` varchar(150) DEFAULT NULL,
  `author` varchar(150) DEFAULT NULL,
  `description` varchar(150) DEFAULT NULL,
  `price` int DEFAULT NULL,
  PRIMARY KEY (`idbook`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `book`
--

LOCK TABLES `book` WRITE;
/*!40000 ALTER TABLE `book` DISABLE KEYS */;
INSERT INTO `book` VALUES (1,'Man\'s search of meaning','viktor frankl','Book on survival and meaning of life',200),(2,'What is life','Erwin Schrodinger','Book on life',600),(4,'Title3','Book3','Desc3',300);
/*!40000 ALTER TABLE `book` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `comment`
--

DROP TABLE IF EXISTS `comment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `comment` (
  `id` int NOT NULL AUTO_INCREMENT,
  `movie_id` int DEFAULT NULL,
  `comment` varchar(255) DEFAULT NULL,
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `comment`
--

LOCK TABLES `comment` WRITE;
/*!40000 ALTER TABLE `comment` DISABLE KEYS */;
INSERT INTO `comment` VALUES (17,1,'c1','2026-01-10 19:50:44',NULL),(18,1,'c1','2026-01-10 19:50:44',NULL),(19,1,'c1','2026-01-10 19:50:44',NULL),(20,2,'c2','2026-01-10 19:50:44',NULL),(21,2,'c2','2026-01-10 19:50:44',NULL),(22,3,'c3','2026-01-10 19:50:44',NULL),(23,3,'c3','2026-01-10 19:50:44',NULL),(24,6,'c6','2026-01-10 19:50:44',NULL);
/*!40000 ALTER TABLE `comment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `director`
--

DROP TABLE IF EXISTS `director`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `director` (
  `id` int NOT NULL AUTO_INCREMENT,
  `first_name` varchar(145) DEFAULT NULL,
  `last_name` varchar(145) DEFAULT NULL,
  `birthday` datetime DEFAULT NULL,
  `gende` smallint DEFAULT NULL,
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `director`
--

LOCK TABLES `director` WRITE;
/*!40000 ALTER TABLE `director` DISABLE KEYS */;
/*!40000 ALTER TABLE `director` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `director_in_movie`
--

DROP TABLE IF EXISTS `director_in_movie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `director_in_movie` (
  `id` int NOT NULL AUTO_INCREMENT,
  `movie_id` int DEFAULT NULL,
  `director_id` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `director_in_movie`
--

LOCK TABLES `director_in_movie` WRITE;
/*!40000 ALTER TABLE `director_in_movie` DISABLE KEYS */;
/*!40000 ALTER TABLE `director_in_movie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `movie`
--

DROP TABLE IF EXISTS `movie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `movie` (
  `id` int NOT NULL AUTO_INCREMENT,
  `genre` varchar(255) DEFAULT NULL,
  `title` varchar(45) DEFAULT NULL,
  `year` int DEFAULT NULL,
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=56 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `movie`
--

LOCK TABLES `movie` WRITE;
/*!40000 ALTER TABLE `movie` DISABLE KEYS */;
INSERT INTO `movie` VALUES (1,'Horror','Movie0',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(2,'Drama','Movie1',2005,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(3,'Horror','Movie2',2010,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(4,'Horror','Movie3',2006,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(6,'Horror','Movie5',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(7,'Horror','Movie6',1999,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(8,'Horror','Movie7',2020,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(9,'Horror','Movie8',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(10,'Horror','Movie9',2025,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(11,'Horror','Movie10',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(12,'Horror','Movie11',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(13,'Horror','Movie12',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(14,'Horror','Movie13',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(15,'Horror','Movie14',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(16,'Horror','Movie15',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(17,'Horror','Movie16',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(18,'Horror','Movie17',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(19,'Horror','Movie18',2000,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(20,'Horror','Movie19',2021,'2026-01-09 15:11:16','2026-01-09 15:11:16'),(22,NULL,'Movie mohana',NULL,'2026-01-11 01:33:19',NULL),(23,NULL,'CowBoyschool',NULL,'2026-01-11 01:33:19',NULL),(24,NULL,'Naruto',NULL,'2026-01-11 01:37:11',NULL),(25,NULL,'One Piece',1999,'2026-01-11 01:37:11',NULL),(26,'Horror','HappyFeet',2010,'2026-01-15 23:55:59','2026-01-15 23:55:59'),(27,'Horror','IT',2018,'2026-01-16 00:03:28','2026-01-16 00:03:28'),(28,'Horror','IT',2018,'2026-01-16 00:04:06','2026-01-16 00:04:06'),(29,'Horror','IT',2018,'2026-01-16 00:33:08','2026-01-16 00:33:08'),(30,'Horror','IT',2018,'2026-01-16 00:37:59','2026-01-16 00:37:59'),(31,'Horror','IT',2018,'2026-01-16 00:38:10','2026-01-16 00:38:10'),(32,'Horror','IT',2018,'2026-01-16 00:38:41','2026-01-16 00:38:41'),(33,'Horror','IT',2018,'2026-01-16 00:50:23','2026-01-16 00:50:23'),(34,'Horror','Movie0',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(35,'Horror','Movie1',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(36,'Horror','Movie2',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(37,'Horror','Movie3',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(38,'Horror','Movie4',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(39,'Horror','Movie5',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(40,'Horror','Movie6',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(41,'Horror','Movie7',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(42,'Horror','Movie8',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(43,'Horror','Movie9',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(44,'Horror','Movie10',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(45,'Horror','Movie11',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(46,'Horror','Movie12',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(47,'Horror','Movie13',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(48,'Horror','Movie14',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(49,'Horror','Movie15',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(51,'Horror','Movie17',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(52,'Horror','Movie18',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(53,'Horror','Movie19',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(54,'Horror','Movie20',2000,'2026-01-16 13:39:52','2026-01-16 13:39:52'),(55,'Horror',NULL,2018,'2026-01-16 13:41:33','2026-01-16 13:41:33');
/*!40000 ALTER TABLE `movie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `movie_details`
--

DROP TABLE IF EXISTS `movie_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `movie_details` (
  `id` int NOT NULL AUTO_INCREMENT,
  `movie_id` int DEFAULT NULL,
  `details` varchar(255) DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=49 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `movie_details`
--

LOCK TABLES `movie_details` WRITE;
/*!40000 ALTER TABLE `movie_details` DISABLE KEYS */;
INSERT INTO `movie_details` VALUES (1,1,'Movie0 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(2,2,'Movie1 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(3,3,'Movie2 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(4,4,'Movie3 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(6,6,'Movie5 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(7,7,'Movie6 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(8,8,'Movie7 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(9,9,'Movie8 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(10,10,'Movie9 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(11,11,'Movie10 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(12,12,'Movie11 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(13,13,'Movie12 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(14,14,'Movie13 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(15,15,'Movie14 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(16,16,'Movie15 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(17,17,'Movie16 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(18,18,'Movie17 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(19,19,'Movie18 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(20,20,'Movie19 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(21,21,'Movie20 detail','2026-01-09 15:11:16','2026-01-09 15:11:16'),(22,29,'The 3 light entity came from space feeding on childs and childs fight back movie','2026-01-16 00:33:08','2026-01-16 00:33:08'),(23,30,'The 3 light entity came from space feeding on childs and childs fight back movie','2026-01-16 00:37:59','2026-01-16 00:37:59'),(24,31,'The 3 light entity came from space feeding on childs and childs fight back movie','2026-01-16 00:38:10','2026-01-16 00:38:10'),(25,32,'The 3 light entity came from space feeding on childs and childs fight back movie','2026-01-16 00:38:41','2026-01-16 00:38:41'),(26,33,'The 3 light entity came from space feeding on childs and childs fight back movie','2026-01-16 00:50:23','2026-01-16 00:50:23'),(27,34,'Movie0 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(28,35,'Movie1 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(29,36,'Movie2 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(30,37,'Movie3 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(31,38,'Movie4 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(32,39,'Movie5 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(33,40,'Movie6 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(34,41,'Movie7 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(35,42,'Movie8 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(36,43,'Movie9 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(37,44,'Movie10 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(38,45,'Movie11 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(39,46,'Movie12 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(40,47,'Movie13 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(41,48,'Movie14 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(42,49,'Movie15 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(44,51,'Movie17 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(45,52,'Movie18 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(46,53,'Movie19 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(47,54,'Movie20 detail','2026-01-16 13:39:52','2026-01-16 13:39:52'),(48,55,'The 3 light entity came from space feeding on childs and childs fight back movie','2026-01-16 13:41:33','2026-01-16 13:41:33');
/*!40000 ALTER TABLE `movie_details` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-01-17  0:20:37
