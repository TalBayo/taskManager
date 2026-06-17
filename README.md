# Task Manager API

A Spring Boot-based Task Manager application with authentication, task tracking, and category support.

---

## Getting Started

### Reference Documentation

For further reference, consider the official Spring Boot documentation:

- [Maven Documentation](https://maven.apache.org/guides/index.html)
- [Spring Boot Maven Plugin](https://docs.spring.io/spring-boot/4.0.6/maven-plugin)
- [Spring Web](https://docs.spring.io/spring-boot/4.0.6/reference/web/servlet.html)
- [Spring Data JPA](https://docs.spring.io/spring-boot/4.0.6/reference/data/sql.html#data.sql.jpa-and-spring-data)
- [Validation](https://docs.spring.io/spring-boot/4.0.6/reference/io/validation.html)
- [Spring Security](https://docs.spring.io/spring-boot/4.0.6/reference/web/spring-security.html)

### Useful Guides

- [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
- [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
- [Building REST services](https://spring.io/guides/tutorials/rest/)
- [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)
- [Validating Form Input](https://spring.io/guides/gs/validating-form-input/)
- [Securing a Web Application](https://spring.io/guides/gs/securing-web/)

---

## Features

- User registration and login
- Session-based authentication (Spring Security)
- Create, update, delete tasks
- Mark tasks as completed
- Task categories (WORK, PERSONAL, etc.)
- Centralized exception handling
- Unified API response structure

---

## Tech Stack

- Java 17+
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Maven
- MySQL / H2 Database

---

## API Endpoints

### Authentication

- `POST /api/auth/register` – Register a new user
- `POST /api/auth/login` – Login user

### Tasks

- `GET /api/tasks` – Get all tasks
- `GET /api/tasks/{id}` – Get task by ID
- `POST /api/tasks` – Create new task
- `PUT /api/tasks/{id}` – Update task
- `DELETE /api/tasks/{id}` – Delete task
- `PATCH /api/tasks/{id}/complete` – Mark task as completed

---

## Database Configuration

Example `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskdb
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true