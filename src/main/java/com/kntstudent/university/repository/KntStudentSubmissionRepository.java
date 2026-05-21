package com.kntstudent.university.repository;

import com.kntstudent.university.entity.KntStudentSubmission;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KntStudentSubmissionRepository extends JpaRepository<KntStudentSubmission, Long> {

    List<KntStudentSubmission> findByAssignmentId(Long assignmentId);

    List<KntStudentSubmission> findByStudentId(Long studentId);

    boolean existsByAssignmentIdAndStudentId(Long assignmentId, Long studentId);
}
