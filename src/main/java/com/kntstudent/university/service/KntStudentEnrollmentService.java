package com.kntstudent.university.service;

import com.kntstudent.university.dto.KntStudentDtos.EnrollmentRequest;
import com.kntstudent.university.dto.KntStudentDtos.EnrollmentResponse;
import com.kntstudent.university.entity.KntStudentCourse;
import com.kntstudent.university.entity.KntStudentEnrollment;
import com.kntstudent.university.entity.KntStudentEnrollmentStatus;
import com.kntstudent.university.entity.KntStudentStudent;
import com.kntstudent.university.exception.KntStudentBadRequestException;
import com.kntstudent.university.exception.KntStudentResourceNotFoundException;
import com.kntstudent.university.mapper.KntStudentUniversityMapper;
import com.kntstudent.university.repository.KntStudentEnrollmentRepository;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KntStudentEnrollmentService {

    private final KntStudentEnrollmentRepository enrollmentRepository;
    private final KntStudentStudentService studentService;
    private final KntStudentCourseService courseService;
    private final KntStudentUniversityMapper mapper;
    private final KntStudentAsyncService asyncService;

    @Transactional
    public EnrollmentResponse create(EnrollmentRequest request) {
        if (enrollmentRepository.existsByStudentIdAndCourseId(request.studentId(), request.courseId())) {
            throw new KntStudentBadRequestException("Student is already enrolled in this course");
        }
        KntStudentStudent student = studentService.findEntity(request.studentId());
        KntStudentCourse course = courseService.findEntity(request.courseId());
        KntStudentEnrollment enrollment = KntStudentEnrollment.builder()
                .student(student)
                .course(course)
                .enrollmentDate(LocalDate.now())
                .status(request.status() == null ? KntStudentEnrollmentStatus.ENROLLED : request.status())
                .finalGrade(request.finalGrade())
                .build();
        KntStudentEnrollment saved = enrollmentRepository.save(enrollment);
        asyncService.recalculateCourseStats(course.getId());
        return mapper.toEnrollmentResponse(saved);
    }

    @Transactional(readOnly = true)
    public EnrollmentResponse get(Long id) {
        return mapper.toEnrollmentResponse(findEntity(id));
    }

    @Transactional(readOnly = true)
    public List<EnrollmentResponse> byStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId).stream()
                .map(mapper::toEnrollmentResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<EnrollmentResponse> byCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId).stream()
                .map(mapper::toEnrollmentResponse)
                .toList();
    }

    @Transactional
    public EnrollmentResponse update(Long id, EnrollmentRequest request) {
        KntStudentEnrollment enrollment = findEntity(id);
        KntStudentStudent student = studentService.findEntity(request.studentId());
        KntStudentCourse course = courseService.findEntity(request.courseId());
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setStatus(request.status() == null ? enrollment.getStatus() : request.status());
        enrollment.setFinalGrade(request.finalGrade());
        asyncService.recalculateCourseStats(course.getId());
        return mapper.toEnrollmentResponse(enrollment);
    }

    @Transactional
    public void delete(Long id) {
        enrollmentRepository.delete(findEntity(id));
    }

    public KntStudentEnrollment findEntity(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new KntStudentResourceNotFoundException("Enrollment not found: " + id));
    }
}
