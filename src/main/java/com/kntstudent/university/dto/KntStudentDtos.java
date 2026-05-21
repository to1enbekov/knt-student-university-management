package com.kntstudent.university.dto;

import com.kntstudent.university.entity.KntStudentCourseStatus;
import com.kntstudent.university.entity.KntStudentEnrollmentStatus;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public final class KntStudentDtos {

    private KntStudentDtos() {
    }

    public record StudentRequest(
            @NotBlank @Size(max = 80) String firstName,
            @NotBlank @Size(max = 80) String lastName,
            @NotBlank @Email String email,
            @NotBlank @Size(max = 40) String groupName,
            @NotNull @Min(1) @Max(6) Integer yearOfStudy,
            @DecimalMin("0.00") @DecimalMax("4.00") BigDecimal gpa
    ) {
    }

    public record StudentResponse(
            Long id,
            String firstName,
            String lastName,
            String email,
            String groupName,
            Integer yearOfStudy,
            BigDecimal gpa,
            LocalDateTime createdAt
    ) {
    }

    public record TeacherRequest(
            @NotBlank @Size(max = 80) String firstName,
            @NotBlank @Size(max = 80) String lastName,
            @NotBlank @Email String email,
            @NotBlank @Size(max = 80) String department,
            @Size(max = 40) String officeNumber
    ) {
    }

    public record TeacherResponse(
            Long id,
            String firstName,
            String lastName,
            String email,
            String department,
            String officeNumber
    ) {
    }

    public record CourseRequest(
            @NotBlank @Size(max = 30) String code,
            @NotBlank @Size(max = 160) String title,
            @NotBlank @Size(max = 80) String department,
            @NotNull @Min(1) @Max(10) Integer credits,
            @Size(max = 1000) String description,
            KntStudentCourseStatus status,
            Long teacherId
    ) {
    }

    public record CourseResponse(
            Long id,
            String code,
            String title,
            String department,
            Integer credits,
            String description,
            KntStudentCourseStatus status,
            Long teacherId,
            String teacherName,
            Long version
    ) {
    }

    public record EnrollmentRequest(
            @NotNull Long studentId,
            @NotNull Long courseId,
            KntStudentEnrollmentStatus status,
            BigDecimal finalGrade
    ) {
    }

    public record EnrollmentResponse(
            Long id,
            Long studentId,
            String studentName,
            Long courseId,
            String courseCode,
            LocalDate enrollmentDate,
            KntStudentEnrollmentStatus status,
            BigDecimal finalGrade
    ) {
    }

    public record AssignmentRequest(
            @NotNull Long courseId,
            @NotBlank @Size(max = 160) String title,
            @Size(max = 2000) String description,
            @NotNull @Future LocalDateTime dueDate,
            @NotNull @Positive BigDecimal maxScore
    ) {
    }

    public record AssignmentResponse(
            Long id,
            Long courseId,
            String courseCode,
            String title,
            String description,
            LocalDateTime dueDate,
            BigDecimal maxScore
    ) {
    }

    public record SubmissionRequest(
            @NotNull Long assignmentId,
            @NotNull Long studentId,
            @Size(max = 3000) String answerText,
            @PositiveOrZero BigDecimal score,
            Long fileId
    ) {
    }

    public record SubmissionResponse(
            Long id,
            Long assignmentId,
            String assignmentTitle,
            Long studentId,
            String studentName,
            String answerText,
            LocalDateTime submittedAt,
            BigDecimal score,
            Long fileId
    ) {
    }

    public record FileResponse(
            Long id,
            String originalFileName,
            String storedFileName,
            String contentType,
            Long size,
            LocalDateTime uploadedAt,
            String downloadUrl
    ) {
    }

    public record PageResponse<T>(
            List<T> content,
            int page,
            int size,
            long totalElements,
            int totalPages,
            boolean last
    ) {
    }

    public record ErrorResponse(
            LocalDateTime timestamp,
            int status,
            String error,
            String message,
            String path,
            Map<String, String> validationErrors
    ) {
    }

    public record NumberListRequest(List<Integer> numbers) {
    }

    public record StringRequest(@NotBlank String value) {
    }
}
