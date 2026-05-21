package com.kntstudent.university.service;

import com.kntstudent.university.dto.KntStudentDtos.AssignmentRequest;
import com.kntstudent.university.dto.KntStudentDtos.AssignmentResponse;
import com.kntstudent.university.entity.KntStudentAssignment;
import com.kntstudent.university.entity.KntStudentCourse;
import com.kntstudent.university.exception.KntStudentResourceNotFoundException;
import com.kntstudent.university.mapper.KntStudentUniversityMapper;
import com.kntstudent.university.repository.KntStudentAssignmentRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KntStudentAssignmentService {

    private final KntStudentAssignmentRepository assignmentRepository;
    private final KntStudentCourseService courseService;
    private final KntStudentUniversityMapper mapper;

    @Transactional
    public AssignmentResponse create(AssignmentRequest request) {
        KntStudentCourse course = courseService.findEntity(request.courseId());
        return mapper.toAssignmentResponse(assignmentRepository.save(mapper.toAssignment(request, course)));
    }

    @Transactional(readOnly = true)
    public AssignmentResponse get(Long id) {
        return mapper.toAssignmentResponse(findEntity(id));
    }

    @Transactional(readOnly = true)
    public List<AssignmentResponse> byCourse(Long courseId) {
        return assignmentRepository.findByCourseId(courseId).stream()
                .map(mapper::toAssignmentResponse)
                .toList();
    }

    @Transactional
    public AssignmentResponse update(Long id, AssignmentRequest request) {
        KntStudentAssignment assignment = findEntity(id);
        KntStudentCourse course = courseService.findEntity(request.courseId());
        mapper.updateAssignment(assignment, request, course);
        return mapper.toAssignmentResponse(assignment);
    }

    @Transactional
    public void delete(Long id) {
        assignmentRepository.delete(findEntity(id));
    }

    public KntStudentAssignment findEntity(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new KntStudentResourceNotFoundException("Assignment not found: " + id));
    }
}
