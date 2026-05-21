package com.kntstudent.university.mapper;

import com.kntstudent.university.dto.KntStudentDtos.AssignmentRequest;
import com.kntstudent.university.dto.KntStudentDtos.AssignmentResponse;
import com.kntstudent.university.dto.KntStudentDtos.CourseRequest;
import com.kntstudent.university.dto.KntStudentDtos.CourseResponse;
import com.kntstudent.university.dto.KntStudentDtos.EnrollmentResponse;
import com.kntstudent.university.dto.KntStudentDtos.FileResponse;
import com.kntstudent.university.dto.KntStudentDtos.PageResponse;
import com.kntstudent.university.dto.KntStudentDtos.StudentRequest;
import com.kntstudent.university.dto.KntStudentDtos.StudentResponse;
import com.kntstudent.university.dto.KntStudentDtos.SubmissionResponse;
import com.kntstudent.university.dto.KntStudentDtos.TeacherRequest;
import com.kntstudent.university.dto.KntStudentDtos.TeacherResponse;
import com.kntstudent.university.entity.KntStudentAssignment;
import com.kntstudent.university.entity.KntStudentCourse;
import com.kntstudent.university.entity.KntStudentCourseStatus;
import com.kntstudent.university.entity.KntStudentEnrollment;
import com.kntstudent.university.entity.KntStudentStoredFile;
import com.kntstudent.university.entity.KntStudentStudent;
import com.kntstudent.university.entity.KntStudentSubmission;
import com.kntstudent.university.entity.KntStudentTeacher;
import java.util.function.Function;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class KntStudentUniversityMapper {

    public KntStudentStudent toStudent(StudentRequest request) {
        return KntStudentStudent.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .groupName(request.groupName())
                .yearOfStudy(request.yearOfStudy())
                .gpa(request.gpa())
                .build();
    }

    public void updateStudent(KntStudentStudent student, StudentRequest request) {
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setGroupName(request.groupName());
        student.setYearOfStudy(request.yearOfStudy());
        student.setGpa(request.gpa());
    }

    public StudentResponse toStudentResponse(KntStudentStudent student) {
        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getGroupName(),
                student.getYearOfStudy(),
                student.getGpa(),
                student.getCreatedAt()
        );
    }

    public KntStudentTeacher toTeacher(TeacherRequest request) {
        return KntStudentTeacher.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .department(request.department())
                .officeNumber(request.officeNumber())
                .build();
    }

    public void updateTeacher(KntStudentTeacher teacher, TeacherRequest request) {
        teacher.setFirstName(request.firstName());
        teacher.setLastName(request.lastName());
        teacher.setEmail(request.email());
        teacher.setDepartment(request.department());
        teacher.setOfficeNumber(request.officeNumber());
    }

    public TeacherResponse toTeacherResponse(KntStudentTeacher teacher) {
        return new TeacherResponse(
                teacher.getId(),
                teacher.getFirstName(),
                teacher.getLastName(),
                teacher.getEmail(),
                teacher.getDepartment(),
                teacher.getOfficeNumber()
        );
    }

    public KntStudentCourse toCourse(CourseRequest request, KntStudentTeacher teacher) {
        return KntStudentCourse.builder()
                .code(request.code())
                .title(request.title())
                .department(request.department())
                .credits(request.credits())
                .description(request.description())
                .status(request.status() == null ? KntStudentCourseStatus.ACTIVE : request.status())
                .teacher(teacher)
                .deleted(false)
                .build();
    }

    public void updateCourse(KntStudentCourse course, CourseRequest request, KntStudentTeacher teacher) {
        course.setCode(request.code());
        course.setTitle(request.title());
        course.setDepartment(request.department());
        course.setCredits(request.credits());
        course.setDescription(request.description());
        course.setStatus(request.status() == null ? KntStudentCourseStatus.ACTIVE : request.status());
        course.setTeacher(teacher);
    }

    public CourseResponse toCourseResponse(KntStudentCourse course) {
        KntStudentTeacher teacher = course.getTeacher();
        return new CourseResponse(
                course.getId(),
                course.getCode(),
                course.getTitle(),
                course.getDepartment(),
                course.getCredits(),
                course.getDescription(),
                course.getStatus(),
                teacher == null ? null : teacher.getId(),
                teacher == null ? null : teacher.getFirstName() + " " + teacher.getLastName(),
                course.getVersion()
        );
    }

    public EnrollmentResponse toEnrollmentResponse(KntStudentEnrollment enrollment) {
        KntStudentStudent student = enrollment.getStudent();
        KntStudentCourse course = enrollment.getCourse();
        return new EnrollmentResponse(
                enrollment.getId(),
                student.getId(),
                student.getFirstName() + " " + student.getLastName(),
                course.getId(),
                course.getCode(),
                enrollment.getEnrollmentDate(),
                enrollment.getStatus(),
                enrollment.getFinalGrade()
        );
    }

    public KntStudentAssignment toAssignment(AssignmentRequest request, KntStudentCourse course) {
        return KntStudentAssignment.builder()
                .course(course)
                .title(request.title())
                .description(request.description())
                .dueDate(request.dueDate())
                .maxScore(request.maxScore())
                .build();
    }

    public void updateAssignment(KntStudentAssignment assignment, AssignmentRequest request, KntStudentCourse course) {
        assignment.setCourse(course);
        assignment.setTitle(request.title());
        assignment.setDescription(request.description());
        assignment.setDueDate(request.dueDate());
        assignment.setMaxScore(request.maxScore());
    }

    public AssignmentResponse toAssignmentResponse(KntStudentAssignment assignment) {
        KntStudentCourse course = assignment.getCourse();
        return new AssignmentResponse(
                assignment.getId(),
                course.getId(),
                course.getCode(),
                assignment.getTitle(),
                assignment.getDescription(),
                assignment.getDueDate(),
                assignment.getMaxScore()
        );
    }

    public SubmissionResponse toSubmissionResponse(KntStudentSubmission submission) {
        KntStudentAssignment assignment = submission.getAssignment();
        KntStudentStudent student = submission.getStudent();
        KntStudentStoredFile file = submission.getFile();
        return new SubmissionResponse(
                submission.getId(),
                assignment.getId(),
                assignment.getTitle(),
                student.getId(),
                student.getFirstName() + " " + student.getLastName(),
                submission.getAnswerText(),
                submission.getSubmittedAt(),
                submission.getScore(),
                file == null ? null : file.getId()
        );
    }

    public FileResponse toFileResponse(KntStudentStoredFile file) {
        return new FileResponse(
                file.getId(),
                file.getOriginalFileName(),
                file.getStoredFileName(),
                file.getContentType(),
                file.getSize(),
                file.getUploadedAt(),
                "/api/v1/files/" + file.getId() + "/download"
        );
    }

    public <E, D> PageResponse<D> toPageResponse(Page<E> page, Function<E, D> converter) {
        return new PageResponse<>(
                page.getContent().stream().map(converter).toList(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isLast()
        );
    }
}
