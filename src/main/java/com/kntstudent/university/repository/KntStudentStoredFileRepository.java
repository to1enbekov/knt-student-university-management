package com.kntstudent.university.repository;

import com.kntstudent.university.entity.KntStudentStoredFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KntStudentStoredFileRepository extends JpaRepository<KntStudentStoredFile, Long> {
}
