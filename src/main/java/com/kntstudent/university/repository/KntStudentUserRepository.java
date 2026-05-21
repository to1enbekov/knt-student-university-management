package com.kntstudent.university.repository;

import com.kntstudent.university.entity.KntStudentUser;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KntStudentUserRepository extends JpaRepository<KntStudentUser, Long> {

    Optional<KntStudentUser> findByUsername(String username);

    Optional<KntStudentUser> findByEmail(String email);

    Optional<KntStudentUser> findByUsernameOrEmail(String username, String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
