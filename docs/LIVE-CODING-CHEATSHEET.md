# Live Coding Cheatsheet

Use these snippets when the teacher asks you to write code quickly.

## Simple Spring Boot App

```java
@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

## REST Controller

```java
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public UserDto get(@PathVariable Long id) {
        return userService.get(id);
    }

    @GetMapping
    public List<UserDto> search(@RequestParam String username) {
        return userService.search(username);
    }

    @PostMapping
    public ResponseEntity<UserDto> create(@Valid @RequestBody UserDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(dto));
    }

    @PutMapping("/{id}")
    public UserDto update(@PathVariable Long id, @Valid @RequestBody UserDto dto) {
        return userService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
```

## DTO With Validation

```java
public record UserDto(
        Long id,
        @NotBlank String username,
        @Email String email,
        @Size(min = 8) String password
) {}
```

## Entity

```java
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Email
    @Column(nullable = false, unique = true)
    private String email;
}
```

## Repository

```java
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);

    @Query("select s from Student s where lower(s.name) like lower(concat('%', :name, '%'))")
    Page<Student> searchByName(@Param("name") String name, Pageable pageable);
}
```

## Service With Constructor Injection

```java
@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Student save(Student student) {
        return repository.save(student);
    }
}
```

## One-To-Many And Many-To-One

```java
@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Employee> employees = new ArrayList<>();
}

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Department department;
}
```

## Many-To-Many

```java
@Entity
public class Student {
    @ManyToMany
    @JoinTable(
            name = "student_courses",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses = new HashSet<>();
}
```

## Pagination And Sorting

```java
Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
Page<Student> result = studentRepository.findAll(pageable);
```

## Global Exception Handling

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
```

## Basic Security Config

```java
@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .anyRequest().authenticated())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
```

## Async Method

```java
@EnableAsync
@SpringBootApplication
public class App {}

@Service
public class EmailService {
    @Async
    public CompletableFuture<String> sendEmail(String email) {
        return CompletableFuture.completedFuture("Sent to " + email);
    }
}
```

## File Upload And Download

```java
@PostMapping("/upload")
public String upload(@RequestParam MultipartFile file) throws IOException {
    Path target = Paths.get("uploads").resolve(file.getOriginalFilename());
    Files.createDirectories(target.getParent());
    file.transferTo(target);
    return "uploaded";
}

@GetMapping("/download/{name}")
public ResponseEntity<Resource> download(@PathVariable String name) {
    Resource resource = new FileSystemResource(Paths.get("uploads").resolve(name));
    return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + name)
            .body(resource);
}
```

## Algorithms

```java
static long factorial(int n) {
    long result = 1;
    for (int i = 2; i <= n; i++) result *= i;
    return result;
}
```

```java
static boolean isPrime(int n) {
    if (n < 2) return false;
    for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) return false;
    }
    return true;
}
```

```java
static List<Integer> fibonacci(int count) {
    List<Integer> list = new ArrayList<>();
    int a = 0, b = 1;
    for (int i = 0; i < count; i++) {
        list.add(a);
        int next = a + b;
        a = b;
        b = next;
    }
    return list;
}
```

```java
static String reverse(String s) {
    return new StringBuilder(s).reverse().toString();
}
```

```java
static boolean palindrome(String s) {
    String clean = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
    return clean.equals(new StringBuilder(clean).reverse().toString());
}
```

```java
static long countVowels(String s) {
    return s.toLowerCase().chars()
            .filter(ch -> "aeiou".indexOf(ch) >= 0)
            .count();
}
```

```java
static Map<Character, Integer> frequency(String s) {
    Map<Character, Integer> map = new HashMap<>();
    for (char c : s.toCharArray()) {
        map.put(c, map.getOrDefault(c, 0) + 1);
    }
    return map;
}
```

```java
static boolean anagram(String a, String b) {
    char[] x = a.replaceAll("\\s+", "").toLowerCase().toCharArray();
    char[] y = b.replaceAll("\\s+", "").toLowerCase().toCharArray();
    Arrays.sort(x);
    Arrays.sort(y);
    return Arrays.equals(x, y);
}
```

```java
static int binarySearch(int[] arr, int target) {
    int left = 0, right = arr.length - 1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) left = mid + 1;
        else right = mid - 1;
    }
    return -1;
}
```

## PostgreSQL Configuration

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/mydb
    username: postgres
    password: postgres
  jpa:
    hibernate:
      ddl-auto: update
```

## Dockerfile

```dockerfile
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY . .
RUN ./mvnw -DskipTests package

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

## Docker Compose

```yaml
services:
  db:
    image: postgres:16-alpine
    environment:
      POSTGRES_DB: appdb
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
  app:
    build: .
    ports:
      - "8080:8080"
    depends_on:
      - db
```
