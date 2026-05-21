# Requirements Checklist

| Requirement | Implemented |
| --- | --- |
| Backend application with 5-6 entities minimum | Yes: User, Student, Teacher, Course, Enrollment, Assignment, Submission, StoredFile |
| Controller, service, repository layers | Yes |
| RESTful GET, POST, PUT, DELETE | Yes |
| Path parameters | Yes, for example `/api/v1/courses/{id}` |
| Query parameters | Yes, for example course search filters |
| PostgreSQL | Yes, configured in `application.yml` and `docker-compose.yml` |
| DTO classes | Yes, `KntStudentAuthDtos` and `KntStudentDtos` |
| Mapping | Yes, `KntStudentUniversityMapper` |
| Validation | Yes, Jakarta Bean Validation annotations and `@Valid` |
| Error handling | Yes, `KntStudentGlobalExceptionHandler` |
| Pagination | Yes, students, teachers and courses |
| Sorting | Yes, `sortBy` and `direction` query parameters |
| Search | Yes, `search` query parameter |
| Filtering | Yes, by department, status, teacher, group |
| Spring Security | Yes |
| Registration | Yes, `/api/v1/auth/register` |
| Authentication | Yes, `/api/v1/auth/login` |
| Authorization | Yes, role-based access with `@PreAuthorize` |
| JWT tokens | Yes, `KntStudentJwtService` and `KntStudentJwtAuthenticationFilter` |
| Protected endpoints | Yes, all main APIs except auth, Swagger, health and utility |
| Upload files | Yes, `POST /api/v1/files` |
| Download files | Yes, `GET /api/v1/files/{id}/download` |
| Async process 1 | Welcome notification after registration |
| Async process 2 | Course statistics recalculation |
| Async process 3 | Uploaded file processing |
| CompletableFuture | Yes, course async report endpoint |
| Swagger UI | Yes, `/swagger-ui.html` |
| Request logging | Yes, `KntStudentRequestLoggingFilter` |
| Error logging | Yes, global exception handler logs unexpected errors |
| Important action logging | Yes, async and initializer logs |
| Dockerfile | Yes |
| Docker Compose | Yes |
| Multi-stage build | Yes, build stage and runtime stage |
| Health check | Yes, Dockerfile and Compose use `/actuator/health` |
| Logs | Yes, `logback-spring.xml` and `logs/university-final.log` |
| Tests | Yes, Spring context test and utility service tests |

## Files To Show During Defense

- `src/main/java/com/kntstudent/university/controller/KntStudentCourseController.java`
- `src/main/java/com/kntstudent/university/service/KntStudentCourseService.java`
- `src/main/java/com/kntstudent/university/repository/KntStudentCourseRepository.java`
- `src/main/java/com/kntstudent/university/entity/KntStudentCourse.java`
- `src/main/java/com/kntstudent/university/security/KntStudentJwtService.java`
- `src/main/java/com/kntstudent/university/config/KntStudentSecurityConfig.java`
- `src/main/java/com/kntstudent/university/exception/KntStudentGlobalExceptionHandler.java`
- `Dockerfile`
- `docker-compose.yml`
