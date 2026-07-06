-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: erasm_db
-- ------------------------------------------------------
-- Server version	8.0.46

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
-- Table structure for table `audit_logs`
--

DROP TABLE IF EXISTS `audit_logs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `audit_logs` (
  `audit_id` bigint NOT NULL AUTO_INCREMENT,
  `action` varchar(255) NOT NULL,
  `action_time` datetime(6) NOT NULL,
  `description` varchar(500) DEFAULT NULL,
  `performed_by` varchar(255) NOT NULL,
  PRIMARY KEY (`audit_id`)
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `audit_logs`
--

LOCK TABLES `audit_logs` WRITE;
/*!40000 ALTER TABLE `audit_logs` DISABLE KEYS */;
INSERT INTO `audit_logs` VALUES (1,'CREATE_EMPLOYEE','2026-07-02 09:20:15.690478','Created Employee EMP001','Admin'),(2,'CREATE_PROJECT','2026-07-04 11:44:49.114690','Created Project PRJ002','Admin'),(3,'CHANGE_PASSWORD','2026-07-04 12:25:08.361280','Password Changed Successfully','priya@gmail.com'),(4,'CREATE_USER','2026-07-05 15:27:58.903128','Created User admin@gmail.com','Admin'),(5,'CREATE_SKILL','2026-07-05 15:43:18.277193','Created Skill Java','Admin'),(6,'UPDATE_SKILL','2026-07-05 15:47:09.158028','Updated Skill Spring Boot','Admin'),(7,'DELETE_SKILL','2026-07-05 15:48:27.559060','Deleted Skill Java','Admin'),(8,'CREATE_USER','2026-07-05 18:49:05.461954','Created User karan.admin@erasm.com','Admin'),(9,'CREATE_USER','2026-07-05 18:50:48.094885','Created User rohit.rm@erasm.com','Admin'),(10,'CREATE_USER','2026-07-05 18:51:35.730132','Created User sneha.dm@erasm.com','Admin'),(11,'CREATE_USER','2026-07-05 18:52:16.923150','Created User arjun.emp@erasm.com','Admin'),(12,'CREATE_USER','2026-07-05 18:53:25.618811','Created User meera.audit@erasm.com','Admin'),(13,'CREATE_EMPLOYEE','2026-07-05 19:04:09.885202','Created Employee EMP101','Admin'),(14,'CREATE_USER','2026-07-05 19:09:32.371518','Created User akhil.emp@erasm.com','Admin'),(15,'CREATE_EMPLOYEE','2026-07-05 19:10:05.444091','Created Employee EMP102','Admin'),(16,'CREATE_SKILL','2026-07-05 19:16:57.555790','Created Skill Java','Admin'),(17,'CREATE_SKILL','2026-07-05 19:17:41.029705','Created Skill React','Admin'),(18,'CREATE_SKILL','2026-07-05 19:17:50.909428','Created Skill MySQL','Admin'),(19,'DELETE_SKILL','2026-07-05 19:19:48.146234','Deleted Skill MySQL','Admin'),(20,'CREATE_USER','2026-07-06 08:45:21.329746','Created User rakesh.shetty@erasm.com','Admin'),(21,'CREATE_USER','2026-07-06 09:15:21.640627','Created User karan.admin2@erasm.com','Admin'),(22,'CREATE_EMPLOYEE','2026-07-06 09:17:38.765660','Created Employee EMP103','Admin'),(23,'CREATE_PROJECT','2026-07-06 09:41:07.246340','Created Project PRJ003','Admin'),(24,'UPDATE_PROJECT','2026-07-06 09:47:11.768715','Updated Project PRJ003','Admin'),(25,'DELETE_PROJECT','2026-07-06 09:48:11.096549','Deleted Project PRJ003','Admin'),(26,'CREATE_PROJECT','2026-07-06 09:49:25.709740','Created Project PRJ003','Admin'),(27,'ALLOCATE_EMPLOYEE','2026-07-06 10:17:22.682012','Allocated Employee EMP101 to Project PRJ003','Manager'),(28,'DELETE_PROJECT','2026-07-06 10:17:37.238238','Deleted Project PRJ002','Admin'),(29,'CREATE_PROJECT','2026-07-06 10:18:21.103162','Created Project PRJ005','Admin'),(30,'UPDATE_ALLOCATION','2026-07-06 10:24:06.019770','Updated Allocation','Admin'),(31,'RELEASE_EMPLOYEE','2026-07-06 15:45:09.647484','Released Employee EMP101','Manager'),(32,'REALLOCATE_EMPLOYEE','2026-07-06 15:49:22.233471','Reallocated Employee EMP101','Manager'),(33,'DELETE_ALLOCATION','2026-07-06 15:50:14.445457','Deleted Allocation','Admin');
/*!40000 ALTER TABLE `audit_logs` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `certifications`
--

DROP TABLE IF EXISTS `certifications`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `certifications` (
  `certification_id` bigint NOT NULL AUTO_INCREMENT,
  `certification_name` varchar(255) NOT NULL,
  `expiry_date` date DEFAULT NULL,
  `issue_date` date DEFAULT NULL,
  `issuing_organization` varchar(255) NOT NULL,
  `employee_skill_id` bigint DEFAULT NULL,
  PRIMARY KEY (`certification_id`),
  KEY `FKkfkphd47ghsac9hu3d95vdmts` (`employee_skill_id`),
  CONSTRAINT `FKkfkphd47ghsac9hu3d95vdmts` FOREIGN KEY (`employee_skill_id`) REFERENCES `employee_skills` (`employee_skill_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `certifications`
--

LOCK TABLES `certifications` WRITE;
/*!40000 ALTER TABLE `certifications` DISABLE KEYS */;
INSERT INTO `certifications` VALUES (1,'Oracle Certified Java Professional','2028-01-15','2025-01-15','Oracle',1);
/*!40000 ALTER TABLE `certifications` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employee_projects`
--

DROP TABLE IF EXISTS `employee_projects`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employee_projects` (
  `assignment_id` bigint NOT NULL AUTO_INCREMENT,
  `allocation_date` date NOT NULL,
  `allocation_status` varchar(255) NOT NULL,
  `employee_id` bigint DEFAULT NULL,
  `project_id` bigint DEFAULT NULL,
  `allocation_percentage` int NOT NULL,
  PRIMARY KEY (`assignment_id`),
  KEY `FK5qvhtbabqqm0eko03y1edw0ov` (`employee_id`),
  KEY `FKnxw95o16xcyxe3qaiy1tyarnc` (`project_id`),
  CONSTRAINT `FK5qvhtbabqqm0eko03y1edw0ov` FOREIGN KEY (`employee_id`) REFERENCES `employees` (`employee_id`),
  CONSTRAINT `FKnxw95o16xcyxe3qaiy1tyarnc` FOREIGN KEY (`project_id`) REFERENCES `projects` (`project_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employee_projects`
--

LOCK TABLES `employee_projects` WRITE;
/*!40000 ALTER TABLE `employee_projects` DISABLE KEYS */;
INSERT INTO `employee_projects` VALUES (1,'2026-07-01','ACTIVE',2,1,60);
/*!40000 ALTER TABLE `employee_projects` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employee_skills`
--

DROP TABLE IF EXISTS `employee_skills`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employee_skills` (
  `employee_skill_id` bigint NOT NULL AUTO_INCREMENT,
  `certified` bit(1) NOT NULL,
  `proficiency` varchar(255) NOT NULL,
  `years_of_experience` double NOT NULL,
  `employee_id` bigint DEFAULT NULL,
  `skill_id` bigint DEFAULT NULL,
  PRIMARY KEY (`employee_skill_id`),
  KEY `FKf1412wfxc2xjq9gbfm6v0op0` (`employee_id`),
  KEY `FK8anwsnenk9d8nirjuov0ywinb` (`skill_id`),
  CONSTRAINT `FK8anwsnenk9d8nirjuov0ywinb` FOREIGN KEY (`skill_id`) REFERENCES `skills` (`skill_id`),
  CONSTRAINT `FKf1412wfxc2xjq9gbfm6v0op0` FOREIGN KEY (`employee_id`) REFERENCES `employees` (`employee_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employee_skills`
--

LOCK TABLES `employee_skills` WRITE;
/*!40000 ALTER TABLE `employee_skills` DISABLE KEYS */;
INSERT INTO `employee_skills` VALUES (1,_binary '','ADVANCED',2.5,2,2),(2,_binary '','Advanced',3,2,2);
/*!40000 ALTER TABLE `employee_skills` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employees`
--

DROP TABLE IF EXISTS `employees`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employees` (
  `employee_id` bigint NOT NULL AUTO_INCREMENT,
  `department` varchar(255) NOT NULL,
  `designation` varchar(255) NOT NULL,
  `employee_code` varchar(255) NOT NULL,
  `employment_status` varchar(255) NOT NULL,
  `experience` double NOT NULL,
  `user_id` bigint DEFAULT NULL,
  PRIMARY KEY (`employee_id`),
  UNIQUE KEY `UKetqhw9qqnad1kyjq3ks1glw8x` (`employee_code`),
  UNIQUE KEY `UKj2dmgsma6pont6kf7nic9elpd` (`user_id`),
  CONSTRAINT `FK69x3vjuy1t5p18a5llb8h2fjx` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employees`
--

LOCK TABLES `employees` WRITE;
/*!40000 ALTER TABLE `employees` DISABLE KEYS */;
INSERT INTO `employees` VALUES (2,'Software','Senior Developer','EMP001','ACTIVE',5,1),(3,'Information Technology','Senior Java Developer','EMP101','ACTIVE',5,6),(5,'Artificial Intelligence','AI Engineer','EMP103','ACTIVE',2,10);
/*!40000 ALTER TABLE `employees` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `projects`
--

DROP TABLE IF EXISTS `projects`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `projects` (
  `project_id` bigint NOT NULL AUTO_INCREMENT,
  `client_name` varchar(255) NOT NULL,
  `description` varchar(255) NOT NULL,
  `end_date` date NOT NULL,
  `project_code` varchar(255) NOT NULL,
  `project_name` varchar(255) NOT NULL,
  `start_date` date NOT NULL,
  `status` varchar(255) NOT NULL,
  PRIMARY KEY (`project_id`),
  UNIQUE KEY `UK1batb7mq0elcfcs3d6maqo6sg` (`project_code`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `projects`
--

LOCK TABLES `projects` WRITE;
/*!40000 ALTER TABLE `projects` DISABLE KEYS */;
INSERT INTO `projects` VALUES (1,'HDFC','Internet Banking System','2026-12-31','PRJ001','Banking Portal','2026-07-01','ACTIVE'),(4,'Accenture','AI based employee resource allocation project','2027-03-31','PRJ003','AI Resource Allocation System','2026-07-10','ACTIVE'),(5,'SpaceX','AI Employee Allocation Project','2027-03-31','PRJ005','Employee Allocation','2026-07-10','ACTIVE');
/*!40000 ALTER TABLE `projects` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `resource_requests`
--

DROP TABLE IF EXISTS `resource_requests`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `resource_requests` (
  `request_id` bigint NOT NULL AUTO_INCREMENT,
  `minimum_experience` double NOT NULL,
  `request_status` varchar(255) NOT NULL,
  `required_employees` int NOT NULL,
  `project_id` bigint DEFAULT NULL,
  `skill_id` bigint DEFAULT NULL,
  PRIMARY KEY (`request_id`),
  KEY `FKtghqmt481tvabqx37bfp8ueoh` (`project_id`),
  KEY `FK6uh2r2dxvk0d56vu02tbusl7p` (`skill_id`),
  CONSTRAINT `FK6uh2r2dxvk0d56vu02tbusl7p` FOREIGN KEY (`skill_id`) REFERENCES `skills` (`skill_id`),
  CONSTRAINT `FKtghqmt481tvabqx37bfp8ueoh` FOREIGN KEY (`project_id`) REFERENCES `projects` (`project_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `resource_requests`
--

LOCK TABLES `resource_requests` WRITE;
/*!40000 ALTER TABLE `resource_requests` DISABLE KEYS */;
INSERT INTO `resource_requests` VALUES (1,2,'SUBMITTED',3,1,2);
/*!40000 ALTER TABLE `resource_requests` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `roles`
--

DROP TABLE IF EXISTS `roles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `roles` (
  `role_id` bigint NOT NULL AUTO_INCREMENT,
  `role_name` varchar(255) NOT NULL,
  PRIMARY KEY (`role_id`),
  UNIQUE KEY `UK716hgxp60ym1lifrdgp67xt5k` (`role_name`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `roles`
--

LOCK TABLES `roles` WRITE;
/*!40000 ALTER TABLE `roles` DISABLE KEYS */;
INSERT INTO `roles` VALUES (1,'ADMIN'),(5,'AUDITOR'),(3,'DELIVERY_MANAGER'),(2,'EMPLOYEE'),(4,'RESOURCE_MANAGER');
/*!40000 ALTER TABLE `roles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `skills`
--

DROP TABLE IF EXISTS `skills`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `skills` (
  `skill_id` bigint NOT NULL AUTO_INCREMENT,
  `description` varchar(500) DEFAULT NULL,
  `skill_category` varchar(255) NOT NULL,
  `skill_name` varchar(255) NOT NULL,
  `status` varchar(255) NOT NULL,
  PRIMARY KEY (`skill_id`),
  UNIQUE KEY `UKqdkr64bxreqdbn6b4k9vumvp3` (`skill_name`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `skills`
--

LOCK TABLES `skills` WRITE;
/*!40000 ALTER TABLE `skills` DISABLE KEYS */;
INSERT INTO `skills` VALUES (2,'Spring Boot Framework','Backend','Spring Boot','ACTIVE'),(4,'Core Java Development','Programming','Java','ACTIVE'),(5,'Frontend Development','Frontend','React','ACTIVE');
/*!40000 ALTER TABLE `skills` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `user_id` bigint NOT NULL AUTO_INCREMENT,
  `email` varchar(255) NOT NULL,
  `first_name` varchar(255) NOT NULL,
  `last_name` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `phone` varchar(255) NOT NULL,
  `status` varchar(255) NOT NULL,
  `role_id` bigint DEFAULT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `UK6dotkott2kjsp8vw4d0m25fb7` (`email`),
  KEY `FKp56c1712k691lhsyewcssf40f` (`role_id`),
  CONSTRAINT `FKp56c1712k691lhsyewcssf40f` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'raksha@gmail.com','Raksha','Krishna','password123','9876543210','ACTIVE',2),(2,'priya@gmail.com','Priya','Sharma','$2a$10$2mbQ7k7ogV5h9F4RNywL3eJQJN3vDE13q5UmaZK.ed9uEFhpw2/hm','9876543211','ACTIVE',3),(3,'admin@gmail.com','Admin','User','$2a$10$KPVjx9TwngPCcduhRoQgUeLJaX9EfW4b7uXZTlUEx2s4V1oDbnd52','9876543210','ACTIVE',1),(4,'karan.admin@erasm.com','Rohith','Sharma','$2a$10$nmQvC.8rQiWsMoB6DigOeuF9IHe0xrTqpD2mx1ZTeODkqa2UF7Kme','9876500001','ACTIVE',1),(5,'rohit.rm@erasm.com','Rohit','Verma','$2a$10$S/FG3GSznI12jlXfJYgsVu2n7/tJ6NXMa7GqLWHXFveSYxAl2Y7rS','9876500002','ACTIVE',2),(6,'sneha.dm@erasm.com','Sneha','Reddy','$2a$10$MRpRyb9TXGsvDj9ZrVrknOWHvXC7.v/yoE42zCZ3D6vMbPPfyjRXG','9876500003','ACTIVE',3),(7,'arjun.emp@erasm.com','Arjun','Patil','$2a$10$41VCLJTtgMNwM.VT5LTch.a1BpSM4NvR1eIxZXKx0kt/2LNOxBAYW','9876500004','ACTIVE',4),(8,'meera.audit@erasm.com','Meera','Nair','$2a$10$mwabwttdwpgQVBNkyRwXIutxt8OwjY8pwgY5eButRqiwWjvH5fbIy','9876500005','ACTIVE',5),(9,'akhil.emp@erasm.com','Akhil','Patel','$2a$10$6yS0U1l0PPeQOF0dkjQH8.7FjdPvOVUZ2BX5RXFxyJblHVYyGYWqK','9876500010','ACTIVE',4),(10,'rakesh.shetty@erasm.com','Rakesh','Shetty','$2a$10$e2AVyQOv0vEUuHcWFv4Qjefu7.vVKhWIk.yn1b4iM/A6WsoXaBrvq','9876500011','ACTIVE',2),(11,'karan.admin2@erasm.com','Karan','Admin','$2a$10$.D9akWn36KX0ou1sykhoFe5VInnedDZKvEWLYhAHLaj5FLPReWSGa','9876500099','ACTIVE',1);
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

-- Dump completed on 2026-07-06 18:04:00
