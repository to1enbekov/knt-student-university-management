# KntStudent University Management System

Final exam Spring Boot backend project. The system manages students, teachers, courses, enrollments, assignments, submissions and uploaded files.

## Main Requirements Covered

- Layered architecture: controller, service, repository, mapper, DTO.
- REST endpoints: GET, POST, PUT, DELETE.
- Path parameters: examples like `GET /api/v1/courses/{id}`.
- Query parameters: examples like `GET /api/v1/courses?search=spring&department=Computer Science&page=0&size=10&sortBy=title&direction=asc`.
- PostgreSQL configuration in `application.yml`.
- DTO classes, manual mapping, validation and global exception handling.
- Pagination, sorting, searching and filtering on course, student and teacher APIs.
- Spring Security with registration, login, authorization and JWT Bearer tokens.
- File upload and download with local storage.
- Async processes with `@Async` and `CompletableFuture`.
- Swagger UI / OpenAPI documentation.
- Request logging, error logging and rolling file logs.
- Dockerfile with multi-stage build and health check.
- `docker-compose.yml` with Spring Boot and PostgreSQL.
- Tests with JUnit, Spring Boot Test, H2 test database and service-level unit tests.

## How To Run Locally

Run tests:

```bash
./mvnw test
```

Run with Docker Compose:

```bash
docker compose up --build
```

Run without Docker after PostgreSQL is available:

```bash
./mvnw spring-boot:run
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

Health check:

```text
http://localhost:8080/actuator/health
```

## Demo Users

The app creates demo users automatically on first startup:

| Username | Password | Role |
| --- | --- | --- |
| `admin` | `admin1234` | `ADMIN` |
| `teacher` | `teacher1234` | `TEACHER` |
| `student` | `student1234` | `STUDENT` |

Login request:

```http
POST /api/v1/auth/login
Content-Type: application/json

{
  "usernameOrEmail": "admin",
  "password": "admin1234"
}
```

Use the returned token:

```http
Authorization: Bearer <accessToken>
```

## Important API Examples

Course search with pagination, sorting and filtering:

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

Upload a file:

```http
POST /api/v1/files
Authorization: Bearer <token>
Content-Type: multipart/form-data

file=<your-file>
```

Live coding utility example:

```http
GET /api/v1/utility/factorial?number=5
```

## Project Structure

```text
src/main/java/com/kntstudent/university
  config       - security, async, OpenAPI, properties, demo data
  controller   - REST controllers
  dto          - request and response DTO records
  entity       - JPA entities and enums
  exception    - custom exceptions and global handler
  logging      - request logging filter
  mapper       - manual Entity to DTO mapping
  repository   - Spring Data JPA repositories
  security     - JWT service, JWT filter, UserDetailsService
  service      - business logic
```

## Defense Tip

Start your project explanation with this sentence:

```text
This is a Spring Boot University Management System. I used layered architecture: controllers handle HTTP requests, services contain business logic, repositories work with PostgreSQL through Spring Data JPA, DTOs separate API models from entities, and Spring Security protects endpoints with JWT tokens.
```
