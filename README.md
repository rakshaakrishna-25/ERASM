
# Enterprise Resource Allocation & Skill Management System (ERASM)

The **Enterprise Resource Allocation & Skill Management System (ERASM)** is a modern enterprise backend application developed using **Spring Boot** and **MySQL** to streamline employee skill management, project allocation, resource planning, and authentication within an organization.

The application follows enterprise software development principles and modern Spring Boot architecture, utilizing **Spring Security**, **JWT Authentication**, **Spring Data JPA**, **Hibernate**, **REST APIs**, **SLF4J Logging**, **JUnit 5**, **Mockito**, and **Postman** for testing. The platform enables administrators and delivery managers to efficiently manage employees, projects, skills, certifications, allocations, and resource requests while maintaining audit logs for system activities.

---

# Technology Stack

* Java 21
* Spring Boot 4.x
* Spring Security
* JWT Authentication (JJWT)
* Spring Data JPA
* Hibernate ORM
* MySQL 8.0
* Maven
* Eclipse IDE
* Postman
* JUnit 5
* Mockito
* SLF4J Logging

---

# Features

## Authentication

* User Registration
* User Login
* JWT Authentication
* Role-Based Authorization
* Logout
* Password Encryption

---

## Employee Management

* Add Employee
* Update Employee
* Delete Employee
* View Employee Details
* Employee Search

---

## Project Management

* Create Project
* Update Project
* Delete Project
* View Project Details
* Project Status Management

---

## Skill Management

* Create Skill
* Update Skill
* Delete Skill
* View Available Skills
* Skill Categorization

---

## Employee Skill Management

* Assign Skills to Employees
* Update Employee Skills
* Remove Employee Skills
* Track Experience
* Certification Status

---

## Certification Management

* Add Certification
* Update Certification
* Delete Certification
* View Employee Certifications

---

## Employee Allocation

* Allocate Employee to Project
* Update Allocation
* Release Employee
* Reallocate Employee
* Allocation Percentage Validation
* Duplicate Allocation Prevention

---

## Resource Request Management

* Create Resource Request
* Submit Request
* Approve Request
* Reject Request
* Allocate Request
* Complete Request

---

## Audit Logging

* Track User Activities
* Store System Logs
* Record CRUD Operations
* Timestamped Audit Entries

---

# Project Structure

```text
src/
├── main/
│   ├── java/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── enums/
│   │   ├── exception/
│   │   ├── repository/
│   │   ├── security/
│   │   ├── service/
│   │   │   └── impl/
│   │   ├── util/
│   │   └── ErasmApplication.java
│   │
│   └── resources/
│       ├── application.properties
│       └── static/
│
└── test/
    └── java/
```

---

# Database Modules

The application consists of the following database modules:

* Users
* Roles
* Employees
* Projects
* Skills
* Employee Skills
* Certifications
* Employee Allocations
* Resource Requests
* Audit Logs

---

# REST API Modules

## Authentication APIs

* Register User
* Login User
* Logout User

---

## Employee APIs

* Get All Employees
* Get Employee By ID
* Add Employee
* Update Employee
* Delete Employee

---

## Project APIs

* Get All Projects
* Get Project By ID
* Create Project
* Update Project
* Delete Project

---

## Skill APIs

* Add Skill
* Update Skill
* Delete Skill
* View Skills

---

## Allocation APIs

* Allocate Employee
* Update Allocation
* Release Employee
* Reallocate Employee
* Delete Allocation

---

## Resource Request APIs

* Create Request
* Submit Request
* Approve Request
* Reject Request
* Complete Request

---

# Security

The application implements enterprise-level security using **Spring Security**.

Implemented features include:

* JWT Authentication
* Password Encryption
* Role-Based Authorization
* Protected REST Endpoints
* Authentication Filter
* Custom User Details Service

---

# Exception Handling

Implemented exception handling includes:

* Global Exception Handler
* Runtime Exception Handling
* Validation Exception Handling
* Project Not Found Exception
* Standard API Error Response

---

# Logging

Application logging is implemented using **SLF4J Logger**.

Logged operations include:

* Employee Operations
* Project Operations
* Skill Operations
* Certification Operations
* Allocation Operations
* Resource Request Operations
* Audit Log Entries

---

# Testing

Testing is implemented using:

* JUnit 5
* Mockito
* Postman

Covered service modules include:

* UserService
* EmployeeService
* ProjectService
* SkillService
* CertificationService
* EmployeeSkillService
* EmployeeProjectService
* ResourceRequestService
* AuditLogService

---

# Prerequisites

Before running the project, ensure the following software is installed:

* Java 21 or later
* Maven
* MySQL 8.0
* Eclipse IDE (or any Java IDE)
* Postman

---

# Installation

### Clone the repository

```bash
git clone https://github.com/<your-username>/ERASM.git
```

---

### Navigate to the project directory

```bash
cd ERASM
```

---

### Configure the database

Create a MySQL database:

```sql
CREATE DATABASE erasm_db;
```

Execute:

```
sql/erasm_db.sql
```

---

### Update application.properties

Configure:

* Database URL
* Username
* Password
* JWT Secret Key

---

### Install Maven Dependencies

```bash
mvn clean install
```

---

### Run the Application

```bash
mvn spring-boot:run
```

or run:

```
ErasmApplication.java
```

from Eclipse.

---

# API Testing

Import the provided Postman Collection:

```
postman/ERASM_API_Collection.json
```

Test all available REST endpoints using the configured JWT authentication.

---

# Project Deliverables

* Spring Boot Source Code
* GitHub Repository
* SQL Database Scripts
* SQL Query Scripts
* Postman API Collection
* Performance Testing Report
* API Testing Report
* Project Documentation
* Unit Testing (JUnit & Mockito)

---

# Future Enhancements

* Frontend Integration (React / Angular)
* Email Notifications
* Employee Dashboard
* Project Analytics
* AI-Based Resource Recommendation
* Real-Time Notifications
* Docker Deployment
* CI/CD Pipeline Integration
* Cloud Deployment (AWS / Azure)
* Swagger API Documentation

---

# Author

**Raksha Krishna**

Information Science & Engineering

Vidyavardhaka College of Engineering

---

# License

This project has been developed for **academic, educational, and demonstration purposes** as part of an Enterprise Application Development project.

---

