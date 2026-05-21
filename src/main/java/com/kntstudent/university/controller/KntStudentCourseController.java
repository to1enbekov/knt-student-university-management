package com.kntstudent.university.controller;

import com.kntstudent.university.dto.KntStudentDtos.CourseRequest;
import com.kntstudent.university.dto.KntStudentDtos.CourseResponse;
import com.kntstudent.university.dto.KntStudentDtos.PageResponse;
import com.kntstudent.university.entity.KntStudentCourseStatus;
import com.kntstudent.university.service.KntStudentAsyncService;
import com.kntstudent.university.service.KntStudentCourseService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Courses")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/courses")
public class KntStudentCourseController {

    private final KntStudentCourseService courseService;
    private final KntStudentAsyncService asyncService;

    @GetMapping
    public PageResponse<CourseResponse> search(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) KntStudentCourseStatus status,
            @RequestParam(required = false) Long teacherId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return courseService.search(search, department, status, teacherId, page, size, sortBy, direction);
    }

    @GetMapping("/{id}")
    public CourseResponse get(@PathVariable Long id) {
        return courseService.get(id);
    }

    @GetMapping("/{id}/async-report")
    public CompletableFuture<String> asyncReport(@PathVariable Long id) {
        courseService.get(id);
        return asyncService.recalculateCourseStats(id);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<CourseResponse> create(@Valid @RequestBody CourseRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public CourseResponse update(@PathVariable Long id, @Valid @RequestBody CourseRequest request) {
        return courseService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.softDelete(id);
        return ResponseEntity.noContent().build();
    }
}
