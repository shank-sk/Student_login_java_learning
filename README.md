# StudentLogin

A basic web application built to practice **JSP + Servlet + JDBC**.

## What I learned

- Creating views using JSP pages
- Handling HTTP requests with Servlets
- Connecting Java application to MySQL using JDBC
- Register and Login flow with session handling
- Simple Maven WAR project structure

## Tech stack

- Java 17
- JSP / Servlet (Jakarta EE)
- JDBC
- MySQL
- Maven
- Embedded Tomcat (Cargo Maven plugin)

## Features

- User registration (`register.jsp` + `RegisterServlet`)
- User login (`login.jsp` + `LoginServlet`)
- Session-based dashboard access (`dashboard.jsp`)
- Logout (`LogoutServlet`)

## Database

Use MySQL database:

```sql
CREATE DATABASE studentapp;
USE studentapp;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Project structure

- `src/main/java/controller` → Servlets
- `src/main/java/dao` → Database queries
- `src/main/java/model` → Java model class
- `src/main/java/util` → JDBC connection utility
- `src/webapp` → JSP pages

## Run locally

1. Build project:

   ```bash
   mvn clean package -DskipTests
   ```

2. Start server:

   ```bash
   mvn cargo:run
   ```

3. Open in browser:

   - `http://localhost:8081/StudentLogin/register.jsp`
   - `http://localhost:8081/StudentLogin/login.jsp`

## Learning note

This project is for learning fundamentals of Java web development using JSP, Servlet, and JDBC.
