package com.kntstudent.university.service;

import com.kntstudent.university.dto.KntStudentDtos.CourseRequest;
import com.kntstudent.university.dto.KntStudentDtos.CourseResponse;
import com.kntstudent.university.dto.KntStudentDtos.PageResponse;
import com.kntstudent.university.entity.KntStudentCourse;
import com.kntstudent.university.entity.KntStudentCourseStatus;
import com.kntstudent.university.entity.KntStudentTeacher;
import com.kntstudent.university.exception.KntStudentBadRequestException;
import com.kntstudent.university.exception.KntStudentResourceNotFoundException;
import com.kntstudent.university.mapper.KntStudentUniversityMapper;
import com.kntstudent.university.repository.KntStudentCourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KntStudentCourseService {

    private final KntStudentCourseRepository courseRepository;
    private final KntStudentTeacherService teacherService;
    private final KntStudentUniversityMapper mapper;

    @Transactional
    @CacheEvict(value = "courses", allEntries = true)
    public CourseResponse create(CourseRequest request) {
        if (courseRepository.existsByCode(request.code())) {
            throw new KntStudentBadRequestException("Course code already exists");
        }
        KntStudentTeacher teacher = request.teacherId() == null ? null : teacherService.findEntity(request.teacherId());
        KntStudentCourse saved = courseRepository.save(mapper.toCourse(request, teacher));
        return mapper.toCourseResponse(saved);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "courses", key = "#id")
    public CourseResponse get(Long id) {
        return mapper.toCourseResponse(findEntity(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<CourseResponse> search(
            String search,
            String department,
            KntStudentCourseStatus status,
            Long teacherId,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Pageable pageable = pageRequest(page, size, sortBy, direction);
        Page<KntStudentCourse> result = courseRepository.search(
                blankToNull(search),
                blankToNull(department),
                status,
                teacherId,
                pageable
        );
        return mapper.toPageResponse(result, mapper::toCourseResponse);
    }

    @Transactional
    @CacheEvict(value = "courses", allEntries = true)
    public CourseResponse update(Long id, CourseRequest request) {
        KntStudentCourse course = findEntity(id);
        courseRepository.findByCodeAndDeletedFalse(request.code())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new KntStudentBadRequestException("Course code already exists");
                });
        KntStudentTeacher teacher = request.teacherId() == null ? null : teacherService.findEntity(request.teacherId());
        mapper.updateCourse(course, request, teacher);
        return mapper.toCourseResponse(course);
    }

    @Transactional
    @CacheEvict(value = "courses", allEntries = true)
    public void softDelete(Long id) {
        KntStudentCourse course = findEntity(id);
        course.setDeleted(true);
    }

    public KntStudentCourse findEntity(Long id) {
        return courseRepository.findById(id)
                .filter(course -> !course.isDeleted())
                .orElseThrow(() -> new KntStudentResourceNotFoundException("Course not found: " + id));
    }

    private Pageable pageRequest(int page, int size, String sortBy, String direction) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.min(Math.max(size, 1), 100);
        String safeSortBy = sortBy == null || sortBy.isBlank() ? "id" : sortBy;
        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(safeSortBy).descending()
                : Sort.by(safeSortBy).ascending();
        return PageRequest.of(safePage, safeSize, sort);
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value;
    }
}
