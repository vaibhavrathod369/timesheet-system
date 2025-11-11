📖 Table of Contents
1. Overview
2. Features
3. Tech Stack
4. Architecture
5. Setup & Installation
6. API Endpoints
7. Author

🧩 Overview

This project simulates a real-world ERP backend module where:
1. Employees log daily work hours on assigned projects
2. Managers approve submitted timesheets
3. The system calculates total billable amount per project using hourly rates
It demonstrates a complete Controller–Service–Repository architecture and REST API design with database integration.

🚀 Features
🧾 Log employee working hours by project
✅ Approve or reject submitted timesheets
💰 Auto-calculate total billing per project
📊 RESTful APIs built using Spring Boot
🗄 Data persistence with MySQL + JPA
🧩 Follows clean layered architecture for scalability

🧱 Tech Stack

| Layer        | Technology        |
| ------------ | ----------------- |
| Language     | Java 17           |
| Framework    | Spring Boot 3.3.5 |
| Database     | MySQL 8           |
| ORM          | Spring Data JPA   |
| Build Tool   | Maven             |
| Testing Tool | Postman           |
| IDE          | IntelliJ IDEA     |

🏗 Architecture

Controller → Service → Repository → Database

Each layer has a clear role:
Controller → handles REST API requests
Service → contains business logic
Repository → performs database operations

⚙️ Setup & Installation

1. Create MySQL Database:
   CREATE DATABASE timesheetdb;
   CREATE USER 'timesheetuser'@'localhost' IDENTIFIED BY 'timesheetpass';
  GRANT ALL PRIVILEGES ON timesheetdb.* TO 'timesheetuser'@'localhost';
  FLUSH PRIVILEGES;

2. Configure application.properties:
   
  path -  src/main/resources/application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/timesheetdb?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=timesheetuser
spring.datasource.password=timesheetpass
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
server.port=8081

📡 API Endpoints

| Method | Endpoint                              | Description               |
| ------ | ------------------------------------- | ------------------------- |
| POST   | `/api/employees`                      | Create employee           |
| POST   | `/api/projects`                       | Create project            |
| POST   | `/api/timesheets/{empId}/{projectId}` | Log work hours            |
| PUT    | `/api/timesheets/{id}/approve`        | Approve a timesheet       |
| GET    | `/api/timesheets`                     | Fetch all timesheets      |
| GET    | `/api/timesheets/billing/{projectId}` | Calculate project billing |

👨‍💻 Author

Vaibhav Rathod
Backend Developer | Java | ERP Systems | Databases
