package com.kntstudent.university.config;

import com.kntstudent.university.entity.KntStudentAssignment;
import com.kntstudent.university.entity.KntStudentCourse;
import com.kntstudent.university.entity.KntStudentCourseStatus;
import com.kntstudent.university.entity.KntStudentEnrollment;
import com.kntstudent.university.entity.KntStudentEnrollmentStatus;
import com.kntstudent.university.entity.KntStudentRole;
import com.kntstudent.university.entity.KntStudentStudent;
import com.kntstudent.university.entity.KntStudentTeacher;
import com.kntstudent.university.entity.KntStudentUser;
import com.kntstudent.university.repository.KntStudentAssignmentRepository;
import com.kntstudent.university.repository.KntStudentCourseRepository;
import com.kntstudent.university.repository.KntStudentEnrollmentRepository;
import com.kntstudent.university.repository.KntStudentStudentRepository;
import com.kntstudent.university.repository.KntStudentTeacherRepository;
import com.kntstudent.university.repository.KntStudentUserRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class KntStudentDataInitializer implements CommandLineRunner {

    private final KntStudentUserRepository userRepository;
    private final KntStudentTeacherRepository teacherRepository;
    private final KntStudentStudentRepository studentRepository;
    private final KntStudentCourseRepository courseRepository;
    private final KntStudentEnrollmentRepository enrollmentRepository;
    private final KntStudentAssignmentRepository assignmentRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        createUsers();
        if (teacherRepository.count() == 0 && studentRepository.count() == 0 && courseRepository.count() == 0) {
            KntStudentTeacher teacher = teacherRepository.save(KntStudentTeacher.builder()
                    .firstName("Dana")
                    .lastName("Saparova")
                    .email("dana.teacher@example.com")
                    .department("Computer Science")
                    .officeNumber("B-214")
                    .build());

            KntStudentStudent student = studentRepository.save(KntStudentStudent.builder()
                    .firstName("Ayan")
                    .lastName("Nurlan")
                    .email("ayan.student@example.com")
                    .groupName("CS-301")
                    .yearOfStudy(3)
                    .gpa(new BigDecimal("3.70"))
                    .build());

            KntStudentCourse course = courseRepository.save(KntStudentCourse.builder()
                    .code("CS-401")
                    .title("Spring Boot Backend Development")
                    .department("Computer Science")
                    .credits(5)
                    .description("REST API, Spring Security, JPA and Docker practice.")
                    .status(KntStudentCourseStatus.ACTIVE)
                    .teacher(teacher)
                    .deleted(false)
                    .build());

            enrollmentRepository.save(KntStudentEnrollment.builder()
                    .student(student)
                    .course(course)
                    .enrollmentDate(LocalDate.now())
                    .status(KntStudentEnrollmentStatus.ENROLLED)
                    .build());

            assignmentRepository.save(KntStudentAssignment.builder()
                    .course(course)
                    .title("Build a layered REST API")
                    .description("Create controllers, services, repositories, DTOs and validation.")
                    .dueDate(LocalDateTime.now().plusDays(7))
                    .maxScore(new BigDecimal("100.00"))
                    .build());
            log.info("Demo university data was initialized");
        }
    }

    private void createUsers() {
        createUserIfMissing("admin", "admin@example.com", "Admin User", "admin1234", KntStudentRole.ADMIN);
        createUserIfMissing("teacher", "teacher@example.com", "Teacher User", "teacher1234", KntStudentRole.TEACHER);
        createUserIfMissing("student", "student@example.com", "Student User", "student1234", KntStudentRole.STUDENT);
    }

    private void createUserIfMissing(
            String username,
            String email,
            String fullName,
            String rawPassword,
            KntStudentRole role
    ) {
        if (userRepository.existsByUsername(username)) {
            return;
        }
        userRepository.save(KntStudentUser.builder()
                .username(username)
                .email(email)
                .fullName(fullName)
                .password(passwordEncoder.encode(rawPassword))
                .role(role)
                .enabled(true)
                .build());
    }
}
