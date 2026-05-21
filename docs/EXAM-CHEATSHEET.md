# Final Exam Cheatsheet

Use these answers in English. Keep answers short, confident and connected to your project.

## Project Opening

```text
This is my Spring Boot University Management System. It has REST APIs for students, teachers, courses, enrollments, assignments, submissions and files. I used PostgreSQL, Spring Data JPA, DTOs, validation, exception handling, Spring Security with JWT, async processing, Swagger, Docker and tests.
```

## Spring Framework

**What is Spring Framework?**  
Spring is a Java framework that simplifies enterprise application development. It solves dependency management, object creation, configuration, web development, data access and security.

**Spring Framework vs Spring Boot**  
Spring Framework is the core framework. Spring Boot is built on top of Spring and provides auto-configuration, embedded server, starters and production-ready features.

**IoC and DI**  
IoC means Spring controls object creation. DI means Spring injects required dependencies into a class, usually through a constructor.

**Bean**  
A bean is an object managed by the Spring IoC container.

**Bean scopes**  
`singleton` creates one bean per Spring container. `prototype` creates a new instance each time it is requested.

**@Component, @Service, @Repository, @Controller**  
`@Component` is a generic Spring bean. `@Service` marks business logic. `@Repository` marks data access and translates database exceptions. `@Controller` handles web requests.

**@RestController**  
It combines `@Controller` and `@ResponseBody`, so methods return JSON/XML directly.

**@SpringBootApplication**  
It combines `@Configuration`, `@EnableAutoConfiguration` and `@ComponentScan`.

**Constructor injection vs field injection**  
Constructor injection is preferred because dependencies are explicit, immutable and easier to test.

**Starter dependency**  
A starter groups common dependencies. For example, `spring-boot-starter-web` includes Spring MVC, Jackson and an embedded server.

**application.yml**  
It stores external configuration such as datasource URL, JWT secret, ports and logging settings.

**Auto-configuration**  
Spring Boot automatically configures beans based on dependencies and properties.

## REST API

**REST API**  
REST is an architectural style where resources are accessed through HTTP methods and URLs.

**Common HTTP methods**  
`GET` reads data, `POST` creates data, `PUT` replaces or updates data, `PATCH` partially updates data, `DELETE` removes data.

**Common status codes**  
`200 OK`, `201 Created`, `204 No Content`, `400 Bad Request`, `401 Unauthorized`, `403 Forbidden`, `404 Not Found`, `500 Internal Server Error`.

**@PathVariable**  
It extracts a value from the URL path, for example `/courses/{id}`.

**@RequestParam**  
It extracts query parameters, for example `?page=0&size=10`.

**@RequestBody**  
It maps JSON request body to a Java object or DTO.

**ResponseEntity**  
It lets us control response body, status code and headers.

## DTO, Validation And Exceptions

**DTO**  
DTO means Data Transfer Object. It is used to transfer data between client and server without exposing entity internals.

**Entity vs DTO**  
An entity maps to a database table. A DTO maps to an API request or response.

**@Valid**  
It triggers validation on a request body.

**Validation annotations**  
`@NotNull` means value cannot be null. `@NotBlank` means string must contain text. `@Size` checks length. `@Email` checks email format.

**@ControllerAdvice**  
It handles exceptions globally for all controllers.

**@ExceptionHandler**  
It defines how a specific exception type is converted into an HTTP response.

## JPA And Hibernate

**JPA**  
JPA is a Java specification for ORM and persistence.

**Hibernate**  
Hibernate is an implementation of JPA.

**@Entity**  
It marks a class as a database table.

**@Id**  
It marks the primary key field.

**@GeneratedValue**  
It configures automatic primary key generation.

**One-to-Many**  
One object has many related objects. Example: one course has many assignments.

**Many-to-One**  
Many objects point to one parent. Example: many enrollments point to one course.

**Many-to-Many**  
Many objects relate to many objects. It is usually implemented with a join table.

**Lazy vs eager loading**  
Lazy loads related data only when needed. Eager loads related data immediately.

**JpaRepository**  
It provides CRUD methods, pagination, sorting and query method support.

**Derived query method**  
Spring Data builds a query from method name, such as `findByEmail`.

**@Query**  
It defines custom JPQL or native SQL queries.

**Pagination and sorting**  
Use `Pageable`, `PageRequest` and `Sort`. Repository returns `Page<T>`.

**@Transactional**  
It defines a database transaction boundary. If an exception happens, changes can be rolled back.

## Spring Security And JWT

**Spring Security**  
It provides authentication, authorization and protection for Spring applications.

**Authentication vs authorization**  
Authentication checks who the user is. Authorization checks what the user can access.

**JWT**  
JWT means JSON Web Token. It is a signed token that carries claims such as username and role.

**Password encoding**  
Passwords must not be stored as plain text. BCrypt stores a secure hash.

**Stateless authentication**  
The server does not store session state. Every request sends a JWT token.

**CORS**  
CORS controls which frontend origins can call the API from a browser.

**@PreAuthorize**  
It protects methods based on roles or expressions.

## Async, Cache, Scheduling, Swagger, Actuator

**@Async**  
It runs a method in another thread without blocking the request thread.

**CompletableFuture**  
It represents a result that will be available later.

**@Scheduled**  
It runs a method periodically.

**@Cacheable**  
It stores method result in cache and returns cached value for the same input.

**Swagger/OpenAPI**  
It documents REST endpoints and allows testing them in a browser.

**Actuator**  
It exposes production endpoints like health and metrics.

## Java Core

**JVM, JDK, JRE**  
JVM runs bytecode. JRE contains JVM and runtime libraries. JDK contains JRE plus compiler and development tools.

**OOP principles**  
Encapsulation hides data. Inheritance reuses parent behavior. Polymorphism allows multiple forms. Abstraction hides implementation details.

**extends vs implements**  
`extends` inherits a class. `implements` implements an interface.

**final**  
For variables it prevents reassignment. For methods it prevents overriding. For classes it prevents inheritance.

**static**  
It belongs to the class, not to an object instance.

**this and super**  
`this` refers to the current object. `super` refers to the parent class.

**Overloading vs overriding**  
Overloading means same method name with different parameters. Overriding means subclass changes parent method implementation.

**ArrayList vs LinkedList**  
ArrayList is backed by an array and fast for random access. LinkedList is node-based and fast for insert/delete in the middle when node is known.

**Set**  
A collection that stores unique elements.

**Map**  
A key-value collection.

**HashMap**  
Stores key-value pairs and does not guarantee order.

**Exception hierarchy**  
`Throwable` is the parent. `Exception` is for recoverable problems. `RuntimeException` is unchecked.

**Checked vs unchecked exceptions**  
Checked exceptions must be handled or declared. Unchecked exceptions extend `RuntimeException`.

**Stream API**  
It processes collections in a functional style using methods like `filter`, `map`, `collect` and `reduce`.

**Lambda**  
A short function expression introduced in Java 8.

**Optional**  
A container that may contain a value or be empty. It helps avoid null checks.

**String vs StringBuilder**  
String is immutable. StringBuilder is mutable and efficient for repeated changes.

## Git Commands

```bash
git init
git clone <url>
git status
git add .
git commit -m "message"
git log --oneline
git branch feature-name
git checkout feature-name
git checkout -b feature-name
git merge feature-name
git push origin main
git pull origin main
git fetch
git remote -v
git remote add origin <url>
git stash
git stash pop
git diff
git branch -d feature-name
git push origin --delete feature-name
git reset --soft HEAD~1
```

## Docker Commands

```bash
docker --version
docker info
docker pull postgres:16-alpine
docker images
docker rmi <image>
docker run --name my-postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 postgres:16-alpine
docker run -d --name app my-image
docker ps
docker ps -a
docker stop <container>
docker start <container>
docker restart <container>
docker rm <container>
docker logs <container>
docker exec -it <container> sh
docker build -t university-api .
docker tag university-api username/university-api:1.0
docker push username/university-api:1.0
docker system prune
docker inspect <container>
docker network ls
docker network create my-network
docker volume ls
docker volume create my-volume
docker compose up
docker compose up --build
docker compose down
docker compose logs -f
docker compose exec app sh
```

## Abbreviations

| Term | Meaning |
| --- | --- |
| API | Application Programming Interface |
| REST | Representational State Transfer |
| DTO | Data Transfer Object |
| POJO | Plain Old Java Object |
| ORM | Object Relational Mapping |
| JPA | Java Persistence API |
| SQL | Structured Query Language |
| JWT | JSON Web Token |
| CRUD | Create, Read, Update, Delete |
| JVM | Java Virtual Machine |
| JDK | Java Development Kit |
| JRE | Java Runtime Environment |
| JDBC | Java Database Connectivity |
| IoC | Inversion of Control |
| DI | Dependency Injection |
| CI/CD | Continuous Integration and Continuous Delivery |
| VCS | Version Control System |
| DVCS | Distributed Version Control System |
| OCI | Open Container Initiative |
| VM | Virtual Machine |
