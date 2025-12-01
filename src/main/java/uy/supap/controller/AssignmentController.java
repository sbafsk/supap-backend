package uy.supap.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uy.supap.model.dto.request.AssignmentRequest;
import uy.supap.model.dto.request.GradeSubmissionRequest;
import uy.supap.model.dto.request.SubmissionRequest;
import uy.supap.model.dto.response.AssignmentResponse;
import uy.supap.model.dto.response.SubmissionResponse;
import uy.supap.model.entity.Submission;
import uy.supap.service.AssignmentService;
import uy.supap.service.SubmissionService;

import java.util.List;

/**
 * Assignment controller.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/assignments")
@RequiredArgsConstructor
@Tag(name = "Assignments", description = "Assignment management endpoints")
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final SubmissionService submissionService;

    @GetMapping("/lesson/{lessonId}")
    @Operation(summary = "Get assignments by lesson", description = "Returns all assignments for a lesson")
    public ResponseEntity<List<AssignmentResponse>> getAssignmentsByLesson(@PathVariable Long lessonId) {
        return ResponseEntity.ok(assignmentService.getAssignmentsByLesson(lessonId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get assignment by ID", description = "Returns assignment details")
    public ResponseEntity<AssignmentResponse> getAssignmentById(@PathVariable Long id) {
        return ResponseEntity.ok(assignmentService.getAssignmentById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'INSTRUCTOR')")
    @Operation(summary = "Create assignment", description = "Creates a new assignment (Admin/Instructor)")
    public ResponseEntity<AssignmentResponse> createAssignment(@Valid @RequestBody AssignmentRequest request) {
        log.info("Creating assignment: {}", request.getTitle());
        AssignmentResponse assignment = assignmentService.createAssignment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(assignment);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'INSTRUCTOR')")
    @Operation(summary = "Update assignment", description = "Updates an existing assignment (Admin/Instructor)")
    public ResponseEntity<AssignmentResponse> updateAssignment(
            @PathVariable Long id,
            @Valid @RequestBody AssignmentRequest request) {
        log.info("Updating assignment: {}", id);
        return ResponseEntity.ok(assignmentService.updateAssignment(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'INSTRUCTOR')")
    @Operation(summary = "Delete assignment", description = "Deletes an assignment (Admin/Instructor)")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        log.info("Deleting assignment: {}", id);
        assignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }

    // Submission endpoints
    @PostMapping("/submissions")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Create or update submission", description = "Creates or updates a submission (User)")
    public ResponseEntity<SubmissionResponse> createOrUpdateSubmission(@Valid @RequestBody SubmissionRequest request) {
        SubmissionResponse submission = submissionService.createOrUpdateSubmission(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(submission);
    }

    @PostMapping("/submissions/{id}/submit")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Submit assignment", description = "Submits an assignment (User)")
    public ResponseEntity<SubmissionResponse> submitAssignment(@PathVariable Long id) {
        return ResponseEntity.ok(submissionService.submitAssignment(id));
    }

    @GetMapping("/submissions/my")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get my submissions", description = "Returns current user's submissions")
    public ResponseEntity<List<SubmissionResponse>> getMySubmissions() {
        return ResponseEntity.ok(submissionService.getMySubmissions(org.springframework.data.domain.Pageable.unpaged())
                .getContent());
    }

    @GetMapping("/submissions/{id}")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get submission by ID", description = "Returns submission details")
    public ResponseEntity<SubmissionResponse> getSubmissionById(@PathVariable Long id) {
        return ResponseEntity.ok(submissionService.getSubmissionById(id));
    }

    @GetMapping("/{assignmentId}/submissions")
    @PreAuthorize("hasAnyRole('ADMIN', 'INSTRUCTOR')")
    @Operation(summary = "Get submissions for assignment", description = "Returns all submissions for an assignment (Admin/Instructor)")
    public ResponseEntity<List<SubmissionResponse>> getSubmissionsByAssignment(@PathVariable Long assignmentId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByAssignment(
                assignmentId,
                org.springframework.data.domain.Pageable.unpaged())
                .getContent());
    }

    @PostMapping("/submissions/{id}/grade")
    @PreAuthorize("hasAnyRole('ADMIN', 'INSTRUCTOR')")
    @Operation(summary = "Grade submission", description = "Grades a submission (Admin/Instructor)")
    public ResponseEntity<SubmissionResponse> gradeSubmission(
            @PathVariable Long id,
            @Valid @RequestBody GradeSubmissionRequest request) {
        return ResponseEntity.ok(submissionService.gradeSubmission(id, request));
    }
}

