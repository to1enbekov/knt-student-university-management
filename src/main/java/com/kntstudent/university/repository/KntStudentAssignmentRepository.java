package com.kntstudent.university.repository;

import com.kntstudent.university.entity.KntStudentAssignment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KntStudentAssignmentRepository extends JpaRepository<KntStudentAssignment, Long> {

    List<KntStudentAssignment> findByCourseId(Long courseId);
}
