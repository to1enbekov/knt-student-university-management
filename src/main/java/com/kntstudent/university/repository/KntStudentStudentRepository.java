package com.kntstudent.university.repository;

import com.kntstudent.university.entity.KntStudentStudent;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface KntStudentStudentRepository extends JpaRepository<KntStudentStudent, Long> {

    Optional<KntStudentStudent> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("""
            select s from KntStudentStudent s
            where (:search is null or lower(s.firstName) like lower(concat('%', cast(:search as string), '%'))
               or lower(s.lastName) like lower(concat('%', cast(:search as string), '%'))
               or lower(s.email) like lower(concat('%', cast(:search as string), '%')))
              and (:groupName is null or lower(s.groupName) = lower(cast(:groupName as string)))
            """)
    Page<KntStudentStudent> search(
            @Param("search") String search,
            @Param("groupName") String groupName,
            Pageable pageable
    );
}
