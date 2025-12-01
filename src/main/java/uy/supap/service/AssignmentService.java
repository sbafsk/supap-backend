package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.AssignmentRequest;
import uy.supap.model.dto.response.AssignmentResponse;
import uy.supap.model.entity.Assignment;
import uy.supap.model.entity.Lesson;
import uy.supap.repository.AssignmentRepository;
import uy.supap.repository.LessonRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing assignments.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final LessonRepository lessonRepository;

    @Transactional(readOnly = true)
    public List<AssignmentResponse> getAssignmentsByLesson(Long lessonId) {
        log.debug("Fetching assignments for lesson: {}", lessonId);
        return assignmentRepository.findByLessonId(lessonId).stream()
                .map(AssignmentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AssignmentResponse getAssignmentById(Long id) {
        log.debug("Fetching assignment by id: {}", id);
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Assignment not found: {}", id);
                    return new ResourceNotFoundException("Assignment not found with id: " + id);
                });
        return AssignmentResponse.fromEntity(assignment);
    }

    @Transactional
    public AssignmentResponse createAssignment(AssignmentRequest request) {
        log.info("Creating new assignment: {}", request.getTitle());

        Lesson lesson = null;
        if (request.getLessonId() != null) {
            lesson = lessonRepository.findById(request.getLessonId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lesson not found with id: " + request.getLessonId()));
        }

        Assignment assignment = Assignment.builder()
                .lesson(lesson)
                .title(request.getTitle())
                .instructions(request.getInstructions())
                .dueDate(request.getDueDate())
                .maxScore(request.getMaxScore())
                .build();

        Assignment savedAssignment = assignmentRepository.save(assignment);
        log.info("Assignment created successfully with id: {}", savedAssignment.getId());
        return AssignmentResponse.fromEntity(savedAssignment);
    }

    @Transactional
    public AssignmentResponse updateAssignment(Long id, AssignmentRequest request) {
        log.info("Updating assignment: {}", id);
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Assignment not found for update: {}", id);
                    return new ResourceNotFoundException("Assignment not found with id: " + id);
                });

        assignment.setTitle(request.getTitle());
        assignment.setInstructions(request.getInstructions());
        assignment.setDueDate(request.getDueDate());
        assignment.setMaxScore(request.getMaxScore());

        if (request.getLessonId() != null) {
            Lesson lesson = lessonRepository.findById(request.getLessonId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lesson not found with id: " + request.getLessonId()));
            assignment.setLesson(lesson);
        }

        Assignment updatedAssignment = assignmentRepository.save(assignment);
        log.info("Assignment updated successfully: {}", id);
        return AssignmentResponse.fromEntity(updatedAssignment);
    }

    @Transactional
    public void deleteAssignment(Long id) {
        log.info("Deleting assignment: {}", id);
        if (!assignmentRepository.existsById(id)) {
            log.warn("Assignment not found for deletion: {}", id);
            throw new ResourceNotFoundException("Assignment not found with id: " + id);
        }
        assignmentRepository.deleteById(id);
        log.info("Assignment deleted successfully: {}", id);
    }
}

