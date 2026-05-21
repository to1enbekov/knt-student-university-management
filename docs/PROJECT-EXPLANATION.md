# Project Explanation For Defense

## Short Presentation

This project is a University Management System backend built with Spring Boot. It provides REST APIs for students, teachers, courses, enrollments, assignments, submissions and files. The application uses PostgreSQL, Spring Data JPA, DTOs, validation, global exception handling, Spring Security with JWT, asynchronous processing, Swagger documentation and Docker.

## Architecture

The application uses layered architecture:

- Controller layer receives HTTP requests and returns HTTP responses.
- Service layer contains business logic and transaction boundaries.
- Repository layer communicates with PostgreSQL using Spring Data JPA.
- Entity layer represents database tables.
- DTO layer represents API request and response models.
- Mapper layer converts entities to DTOs and DTOs to entities.
- Security layer validates JWT tokens and configures authorization rules.

## Main Entities

`KntStudentUser` stores login information, password hash and role.

`KntStudentStudent` stores student profile data such as name, email, group, year and GPA.

`KntStudentTeacher` stores teacher profile data and department.

`KntStudentCourse` stores course code, title, credits, status and teacher relation.

`KntStudentEnrollment` connects a student and a course. This is a many-to-one relation from enrollment to student and course.

`KntStudentAssignment` belongs to a course and contains task information.

`KntStudentSubmission` belongs to a student and assignment. It can also link to an uploaded file.

`KntStudentStoredFile` stores metadata about uploaded files.

## Relationships

- One teacher can teach many courses.
- One course can have many enrollments.
- One student can have many enrollments.
- One course can have many assignments.
- One assignment can have many submissions.
- One student can have many submissions.
- One submission can reference one uploaded file.

## Security Flow

1. User sends username/email and password to `/api/v1/auth/login`.
2. Spring Security checks the password with `BCryptPasswordEncoder`.
3. `KntStudentJwtService` creates a signed JWT token.
4. Client sends `Authorization: Bearer <token>` with future requests.
5. `KntStudentJwtAuthenticationFilter` validates the token.
6. Role-based authorization is checked with `@PreAuthorize`.

## DTO And Validation

The project does not expose entities directly from controllers. Controllers receive request DTOs and return response DTOs. Validation annotations such as `@NotBlank`, `@Email`, `@Size`, `@Min`, `@Max`, `@Future` and `@Positive` protect the API from invalid input.

## Exception Handling

`KntStudentGlobalExceptionHandler` uses `@RestControllerAdvice` and `@ExceptionHandler` to return consistent error responses. It handles not found errors, bad requests, validation errors, authentication errors, upload size errors and unexpected errors.

## Pagination, Sorting, Searching And Filtering

The course endpoint supports all required operations:

```text
GET /api/v1/courses?search=spring&department=Computer Science&status=ACTIVE&teacherId=1&page=0&size=10&sortBy=title&direction=asc
```

Spring Data JPA receives a `Pageable` object. The repository uses JPQL filtering in `KntStudentCourseRepository`.

## File Upload And Download

`KntStudentFileStorageService` stores physical files in the configured upload directory. Metadata is saved in PostgreSQL. Download returns the file as a Spring `Resource` with a `Content-Disposition` header.

## Asynchronous Processing

The project contains three async examples:

- `sendWelcomeMessage` after registration.
- `recalculateCourseStats` after enrollment changes.
- `processUploadedFile` after file upload.

`recalculateCourseStats` returns `CompletableFuture<String>`, which is useful for explaining non-blocking background work.

## Docker

The Dockerfile uses a multi-stage build:

- Stage 1 uses JDK and Maven Wrapper to build the jar.
- Stage 2 uses a smaller JRE image to run the jar.

`docker-compose.yml` starts PostgreSQL and the Spring Boot API. Both services include health checks.

## What To Say If Asked About Your Own Contribution

Say this:

```text
I built the project with a standard layered Spring Boot architecture. I implemented JPA entities and relationships, DTO mapping, validation, global exception handling, JWT authentication, role-based authorization, file upload/download, async methods, Swagger documentation, Docker setup and tests.
```
