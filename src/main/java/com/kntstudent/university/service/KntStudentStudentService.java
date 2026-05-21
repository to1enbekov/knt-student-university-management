package com.kntstudent.university.service;

import com.kntstudent.university.dto.KntStudentDtos.PageResponse;
import com.kntstudent.university.dto.KntStudentDtos.StudentRequest;
import com.kntstudent.university.dto.KntStudentDtos.StudentResponse;
import com.kntstudent.university.entity.KntStudentStudent;
import com.kntstudent.university.exception.KntStudentBadRequestException;
import com.kntstudent.university.exception.KntStudentResourceNotFoundException;
import com.kntstudent.university.mapper.KntStudentUniversityMapper;
import com.kntstudent.university.repository.KntStudentStudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KntStudentStudentService {

    private final KntStudentStudentRepository studentRepository;
    private final KntStudentUniversityMapper mapper;

    @Transactional
    public StudentResponse create(StudentRequest request) {
        if (studentRepository.existsByEmail(request.email())) {
            throw new KntStudentBadRequestException("Student email already exists");
        }
        return mapper.toStudentResponse(studentRepository.save(mapper.toStudent(request)));
    }

    @Transactional(readOnly = true)
    public StudentResponse get(Long id) {
        return mapper.toStudentResponse(findEntity(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<StudentResponse> search(
            String search,
            String groupName,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Pageable pageable = pageRequest(page, size, sortBy, direction);
        Page<KntStudentStudent> result = studentRepository.search(blankToNull(search), blankToNull(groupName), pageable);
        return mapper.toPageResponse(result, mapper::toStudentResponse);
    }

    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
        KntStudentStudent student = findEntity(id);
        studentRepository.findByEmail(request.email())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new KntStudentBadRequestException("Student email already exists");
                });
        mapper.updateStudent(student, request);
        return mapper.toStudentResponse(student);
    }

    @Transactional
    public void delete(Long id) {
        KntStudentStudent student = findEntity(id);
        studentRepository.delete(student);
    }

    public KntStudentStudent findEntity(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new KntStudentResourceNotFoundException("Student not found: " + id));
    }

    private Pageable pageRequest(int page, int size, String sortBy, String direction) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.min(Math.max(size, 1), 100);
        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy == null ? "id" : sortBy).descending()
                : Sort.by(sortBy == null ? "id" : sortBy).ascending();
        return PageRequest.of(safePage, safeSize, sort);
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value;
    }
}
