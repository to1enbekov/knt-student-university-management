package com.kntstudent.university.controller;

import com.kntstudent.university.dto.KntStudentDtos.SubmissionRequest;
import com.kntstudent.university.dto.KntStudentDtos.SubmissionResponse;
import com.kntstudent.university.service.KntStudentSubmissionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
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

@Tag(name = "Submissions")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/submissions")
public class KntStudentSubmissionController {

    private final KntStudentSubmissionService submissionService;

    @GetMapping("/{id}")
    public SubmissionResponse get(@PathVariable Long id) {
        return submissionService.get(id);
    }

    @GetMapping
    public List<SubmissionResponse> find(
            @RequestParam(required = false) Long assignmentId,
            @RequestParam(required = false) Long studentId
    ) {
        if (assignmentId != null) {
            return submissionService.byAssignment(assignmentId);
        }
        if (studentId != null) {
            return submissionService.byStudent(studentId);
        }
        throw new IllegalArgumentException("Use assignmentId or studentId query parameter");
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER','STUDENT')")
    public ResponseEntity<SubmissionResponse> create(@Valid @RequestBody SubmissionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(submissionService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER','STUDENT')")
    public SubmissionResponse update(@PathVariable Long id, @Valid @RequestBody SubmissionRequest request) {
        return submissionService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        submissionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
