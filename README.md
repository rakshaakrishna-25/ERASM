# Enterprise Resource Allocation & Skill Management System (ERASM)

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![JWT](https://img.shields.io/badge/Security-JWT-red)
![License](https://img.shields.io/badge/License-Academic-lightgrey)

---

## 📖 Project Overview

The **Enterprise Resource Allocation & Skill Management System (ERASM)** is a Spring Boot based web application developed to automate employee resource planning within an organization.

The system enables administrators and managers to manage employees, projects, skills, certifications, and resource allocation while ensuring secure authentication using JWT-based authorization.

---

# ✨ Features

### 🔐 Authentication & Security
- User Registration
- User Login
- JWT Token Authentication
- Role-Based Authorization
- Password Change
- Logout

### 👨‍💼 Employee Management
- Add Employee
- Update Employee
- Delete Employee
- View Employee Details

### 📁 Project Management
- Create Project
- Update Project
- Delete Project
- View Project Details

### 🧠 Skill Management
- Add Skills
- Update Skills
- Delete Skills
- Employee Skill Mapping

### 🏆 Certification Management
- Add Certifications
- Update Certifications
- Delete Certifications

### 📊 Resource Allocation
- Allocate Employees to Projects
- Reallocate Employees
- Release Employees
- Allocation Percentage Validation
- Prevent Duplicate Allocation

### 📑 Resource Request Management
- Create Resource Requests
- Submit Requests
- Approve Requests
- Reject Requests
- Allocate Requests
- Complete Requests

### 📝 Audit Logging
- Automatic Activity Logging
- User Action Tracking
- Timestamp Recording

### ✅ Testing
- REST API Testing using Postman
- JUnit & Mockito Unit Testing

---

# 🛠️ Technology Stack

| Technology | Version |
|------------|---------|
| Java | 21 |
| Spring Boot | 4.x |
| Spring Security | Latest |
| Spring Data JPA | Latest |
| Hibernate | Latest |
| MySQL | 8.0 |
| JWT | JJWT |
| Maven | Latest |
| Eclipse IDE | 2026-06 |
| Postman | API Testing |

---

# 📂 Repository Structure

```text
ERASM
│
├── src/
│
├── reports/
│   ├── Performance_Report.pdf
│   └── Testing_Report.pdf
│
├── sql/
│   ├── erasm_db.sql
│   └── queries.sql
│
├── postman/
│   └── ERASM_API_Collection.json
│
├── pom.xml
├── README.md
└── HELP.md
```

---

# 🗄️ Database Modules

- Users
- Roles
- Employees
- Projects
- Skills
- Employee Skills
- Certifications
- Employee Allocation
- Resource Requests
- Audit Logs

---

# 🔑 API Modules

## Authentication APIs

- Register
- Login
- Logout
- Change Password

## Employee APIs

- Create Employee
- Get Employee
- Update Employee
- Delete Employee

## Project APIs

- Create Project
- Get Project
- Update Project
- Delete Project

## Allocation APIs

- Allocate Employee
- Reallocate Employee
- Release Employee
- Delete Allocation

---

# 🧪 Testing

The project includes:

- Unit Testing using JUnit 5
- Mockito-based Service Testing
- Postman API Testing
- Exception Handling Testing

---

# 🚀 How to Run the Project

## 1. Clone Repository

```bash
git clone https://github.com/your-username/ERASM.git
```

---

## 2. Open Project

Import as an **Existing Maven Project** in Eclipse.

---

## 3. Configure Database

Create a MySQL database.

Example:

```sql
CREATE DATABASE erasm_db;
```

Run:

```
sql/erasm_db.sql
```

---

## 4. Configure application.properties

Update:

```properties
spring.datasource.url=
spring.datasource.username=
spring.datasource.password=
```

---

## 5. Run the Project

Run

```
ErasmApplication.java
```

---

## 6. Test APIs

Import

```
postman/ERASM_API_Collection.json
```

into Postman.

---

# 📈 Project Highlights

- JWT Authentication
- Role-Based Access Control
- RESTful APIs
- Exception Handling
- Logging using SLF4J
- Audit Trail
- Maven Build
- JUnit & Mockito Testing
- Postman Collection
- SQL Scripts Included

---

# 👨‍💻 Author

**Raksha Krishna**

Information Science & Engineering

Vidyavardhaka College of Engineering

---

# 📄 Academic Purpose

This repository has been developed as part of an academic project for learning Enterprise Java, Spring Boot, REST APIs, JWT Authentication, Database Management, and Software Engineering best practices.