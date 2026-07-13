# University Management System API

A production-minded REST backend for managing students, teachers, courses, enrollments, assignments, submissions, and uploaded files.

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-4169E1?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?logo=docker&logoColor=white)

## Highlights

- Layered architecture with controllers, services, repositories, DTOs, and mappers
- JWT authentication and role-based authorization for administrators, teachers, and students
- PostgreSQL persistence through Spring Data JPA
- Validation and centralized exception handling
- Search, filtering, pagination, and sorting
- File upload and download workflows
- Asynchronous processing with `CompletableFuture`
- OpenAPI documentation through Swagger UI
- Request logging, health checks, and rolling application logs
- Dockerfile and Docker Compose configuration
- Unit and integration tests with JUnit, Spring Boot Test, and H2

## Architecture

```text
HTTP client
    ↓
REST controllers
    ↓
Services + Spring Security
    ↓
Repositories / Spring Data JPA
    ↓
PostgreSQL
```

The API uses DTOs to keep transport models separate from persistence entities. Services own business rules, while repositories contain data-access concerns.

## Quick start

### Docker Compose

```bash
docker compose up --build
```

### Local development

Requirements: Java 21 and PostgreSQL.

```bash
./mvnw spring-boot:run
```

Run the test suite:

```bash
./mvnw test
```

After startup:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Health check: `http://localhost:8080/actuator/health`

## Demo access

Development demo users are created automatically on first startup.

| Username | Password | Role |
| --- | --- | --- |
| `admin` | `admin1234` | `ADMIN` |
| `teacher` | `teacher1234` | `TEACHER` |
| `student` | `student1234` | `STUDENT` |

These credentials are intended for local demonstration only.

## API examples

Authenticate:

```http
POST /api/v1/auth/login
Content-Type: application/json

{
  "usernameOrEmail": "admin",
  "password": "admin1234"
}
```

Search courses with filtering and pagination:

```http
GET /api/v1/courses?search=spring&department=Computer%20Science&status=ACTIVE&page=0&size=5&sortBy=title&direction=asc
Authorization: Bearer <token>
```

Create a student:

```http
POST /api/v1/students
Authorization: Bearer <admin-token>
Content-Type: application/json

{
  "firstName": "Ali",
  "lastName": "Karimov",
  "email": "ali.karimov@example.com",
  "groupName": "CS-302",
  "yearOfStudy": 3,
  "gpa": 3.65
}
```

## Project structure

```text
src/main/java/com/kntstudent/university
├── config       security, async, OpenAPI, and application configuration
├── controller   REST endpoints
├── dto          request and response contracts
├── entity       JPA entities and enums
├── exception    typed exceptions and global handling
├── logging      request logging
├── mapper       entity/DTO mapping
├── repository   Spring Data repositories
├── security     JWT and user-details infrastructure
└── service      business logic
```

Additional request examples are available in [`docs/API-REQUESTS.http`](docs/API-REQUESTS.http).
