package com.kntstudent.university.repository;

import com.kntstudent.university.entity.KntStudentEnrollment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KntStudentEnrollmentRepository extends JpaRepository<KntStudentEnrollment, Long> {

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    List<KntStudentEnrollment> findByStudentId(Long studentId);

    List<KntStudentEnrollment> findByCourseId(Long courseId);
}
