package com.kntstudent.university.repository;

import com.kntstudent.university.entity.KntStudentTeacher;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface KntStudentTeacherRepository extends JpaRepository<KntStudentTeacher, Long> {

    Optional<KntStudentTeacher> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("""
            select t from KntStudentTeacher t
            where (:search is null or lower(t.firstName) like lower(concat('%', cast(:search as string), '%'))
               or lower(t.lastName) like lower(concat('%', cast(:search as string), '%'))
               or lower(t.email) like lower(concat('%', cast(:search as string), '%')))
              and (:department is null or lower(t.department) = lower(cast(:department as string)))
            """)
    Page<KntStudentTeacher> search(
            @Param("search") String search,
            @Param("department") String department,
            Pageable pageable
    );
}
