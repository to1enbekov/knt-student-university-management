package com.kntstudent.university.service;

import com.kntstudent.university.dto.KntStudentDtos.SubmissionRequest;
import com.kntstudent.university.dto.KntStudentDtos.SubmissionResponse;
import com.kntstudent.university.entity.KntStudentAssignment;
import com.kntstudent.university.entity.KntStudentStoredFile;
import com.kntstudent.university.entity.KntStudentStudent;
import com.kntstudent.university.entity.KntStudentSubmission;
import com.kntstudent.university.exception.KntStudentBadRequestException;
import com.kntstudent.university.exception.KntStudentResourceNotFoundException;
import com.kntstudent.university.mapper.KntStudentUniversityMapper;
import com.kntstudent.university.repository.KntStudentSubmissionRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KntStudentSubmissionService {

    private final KntStudentSubmissionRepository submissionRepository;
    private final KntStudentAssignmentService assignmentService;
    private final KntStudentStudentService studentService;
    private final KntStudentFileStorageService fileStorageService;
    private final KntStudentUniversityMapper mapper;

    @Transactional
    public SubmissionResponse create(SubmissionRequest request) {
        if (submissionRepository.existsByAssignmentIdAndStudentId(request.assignmentId(), request.studentId())) {
            throw new KntStudentBadRequestException("Student already submitted this assignment");
        }
        KntStudentAssignment assignment = assignmentService.findEntity(request.assignmentId());
        validateScore(request, assignment);
        KntStudentStudent student = studentService.findEntity(request.studentId());
        KntStudentStoredFile file = request.fileId() == null ? null : fileStorageService.findEntity(request.fileId());
        KntStudentSubmission submission = KntStudentSubmission.builder()
                .assignment(assignment)
                .student(student)
                .answerText(request.answerText())
                .score(request.score())
                .file(file)
                .submittedAt(LocalDateTime.now())
                .build();
        return mapper.toSubmissionResponse(submissionRepository.save(submission));
    }

    @Transactional(readOnly = true)
    public SubmissionResponse get(Long id) {
        return mapper.toSubmissionResponse(findEntity(id));
    }

    @Transactional(readOnly = true)
    public List<SubmissionResponse> byAssignment(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId).stream()
                .map(mapper::toSubmissionResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SubmissionResponse> byStudent(Long studentId) {
        return submissionRepository.findByStudentId(studentId).stream()
                .map(mapper::toSubmissionResponse)
                .toList();
    }

    @Transactional
    public SubmissionResponse update(Long id, SubmissionRequest request) {
        KntStudentSubmission submission = findEntity(id);
        KntStudentAssignment assignment = assignmentService.findEntity(request.assignmentId());
        validateScore(request, assignment);
        KntStudentStudent student = studentService.findEntity(request.studentId());
        KntStudentStoredFile file = request.fileId() == null ? null : fileStorageService.findEntity(request.fileId());
        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setAnswerText(request.answerText());
        submission.setScore(request.score());
        submission.setFile(file);
        submission.setSubmittedAt(LocalDateTime.now());
        return mapper.toSubmissionResponse(submission);
    }

    @Transactional
    public void delete(Long id) {
        submissionRepository.delete(findEntity(id));
    }

    public KntStudentSubmission findEntity(Long id) {
        return submissionRepository.findById(id)
                .orElseThrow(() -> new KntStudentResourceNotFoundException("Submission not found: " + id));
    }

    private void validateScore(SubmissionRequest request, KntStudentAssignment assignment) {
        if (request.score() != null && request.score().compareTo(assignment.getMaxScore()) > 0) {
            throw new KntStudentBadRequestException("Score cannot be greater than assignment max score");
        }
    }
}
