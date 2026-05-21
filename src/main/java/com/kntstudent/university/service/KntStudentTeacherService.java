package com.kntstudent.university.service;

import com.kntstudent.university.dto.KntStudentDtos.PageResponse;
import com.kntstudent.university.dto.KntStudentDtos.TeacherRequest;
import com.kntstudent.university.dto.KntStudentDtos.TeacherResponse;
import com.kntstudent.university.entity.KntStudentTeacher;
import com.kntstudent.university.exception.KntStudentBadRequestException;
import com.kntstudent.university.exception.KntStudentResourceNotFoundException;
import com.kntstudent.university.mapper.KntStudentUniversityMapper;
import com.kntstudent.university.repository.KntStudentTeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KntStudentTeacherService {

    private final KntStudentTeacherRepository teacherRepository;
    private final KntStudentUniversityMapper mapper;

    @Transactional
    public TeacherResponse create(TeacherRequest request) {
        if (teacherRepository.existsByEmail(request.email())) {
            throw new KntStudentBadRequestException("Teacher email already exists");
        }
        return mapper.toTeacherResponse(teacherRepository.save(mapper.toTeacher(request)));
    }

    @Transactional(readOnly = true)
    public TeacherResponse get(Long id) {
        return mapper.toTeacherResponse(findEntity(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<TeacherResponse> search(
            String search,
            String department,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Pageable pageable = pageRequest(page, size, sortBy, direction);
        Page<KntStudentTeacher> result = teacherRepository.search(blankToNull(search), blankToNull(department), pageable);
        return mapper.toPageResponse(result, mapper::toTeacherResponse);
    }

    @Transactional
    public TeacherResponse update(Long id, TeacherRequest request) {
        KntStudentTeacher teacher = findEntity(id);
        teacherRepository.findByEmail(request.email())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new KntStudentBadRequestException("Teacher email already exists");
                });
        mapper.updateTeacher(teacher, request);
        return mapper.toTeacherResponse(teacher);
    }

    @Transactional
    public void delete(Long id) {
        teacherRepository.delete(findEntity(id));
    }

    public KntStudentTeacher findEntity(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new KntStudentResourceNotFoundException("Teacher not found: " + id));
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
