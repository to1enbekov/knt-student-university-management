package com.kntstudent.university.repository;

import com.kntstudent.university.entity.KntStudentCourse;
import com.kntstudent.university.entity.KntStudentCourseStatus;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface KntStudentCourseRepository extends JpaRepository<KntStudentCourse, Long> {

    Optional<KntStudentCourse> findByCodeAndDeletedFalse(String code);

    boolean existsByCode(String code);

    @Query("""
            select c from KntStudentCourse c
            left join c.teacher t
            where c.deleted = false
              and (:search is null or lower(c.code) like lower(concat('%', cast(:search as string), '%'))
                   or lower(c.title) like lower(concat('%', cast(:search as string), '%'))
                   or lower(c.description) like lower(concat('%', cast(:search as string), '%')))
              and (:department is null or lower(c.department) = lower(cast(:department as string)))
              and (:status is null or c.status = :status)
              and (:teacherId is null or t.id = :teacherId)
            """)
    Page<KntStudentCourse> search(
            @Param("search") String search,
            @Param("department") String department,
            @Param("status") KntStudentCourseStatus status,
            @Param("teacherId") Long teacherId,
            Pageable pageable
    );
}
