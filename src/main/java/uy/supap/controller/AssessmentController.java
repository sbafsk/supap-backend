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
import uy.supap.model.dto.request.AssessmentAttemptRequest;
import uy.supap.model.dto.request.AssessmentRequest;
import uy.supap.model.dto.response.AssessmentAttemptResponse;
import uy.supap.model.dto.response.AssessmentResponse;
import uy.supap.service.AssessmentService;

import java.util.List;

/**
 * Assessment controller.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/assessments")
@RequiredArgsConstructor
@Tag(name = "Assessments", description = "Assessment management endpoints")
public class AssessmentController {

    private final AssessmentService assessmentService;

    @GetMapping("/lesson/{lessonId}")
    @Operation(summary = "Get assessments by lesson", description = "Returns all assessments for a lesson")
    public ResponseEntity<List<AssessmentResponse>> getAssessmentsByLesson(@PathVariable Long lessonId) {
        return ResponseEntity.ok(assessmentService.getAssessmentsByLesson(lessonId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get assessment by ID", description = "Returns assessment details")
    public ResponseEntity<AssessmentResponse> getAssessmentById(@PathVariable Long id) {
        return ResponseEntity.ok(assessmentService.getAssessmentById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'INSTRUCTOR')")
    @Operation(summary = "Create assessment", description = "Creates a new assessment (Admin/Instructor)")
    public ResponseEntity<AssessmentResponse> createAssessment(@Valid @RequestBody AssessmentRequest request) {
        log.info("Creating assessment: {}", request.getTitle());
        AssessmentResponse assessment = assessmentService.createAssessment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(assessment);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'INSTRUCTOR')")
    @Operation(summary = "Update assessment", description = "Updates an existing assessment (Admin/Instructor)")
    public ResponseEntity<AssessmentResponse> updateAssessment(
            @PathVariable Long id,
            @Valid @RequestBody AssessmentRequest request) {
        log.info("Updating assessment: {}", id);
        return ResponseEntity.ok(assessmentService.updateAssessment(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'INSTRUCTOR')")
    @Operation(summary = "Delete assessment", description = "Deletes an assessment (Admin/Instructor)")
    public ResponseEntity<Void> deleteAssessment(@PathVariable Long id) {
        log.info("Deleting assessment: {}", id);
        assessmentService.deleteAssessment(id);
        return ResponseEntity.noContent().build();
    }

    // Assessment attempt endpoints
    @PostMapping("/attempts/start")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Start assessment attempt", description = "Starts a new assessment attempt (User)")
    public ResponseEntity<AssessmentAttemptResponse> startAttempt(@Valid @RequestBody AssessmentAttemptRequest request) {
        AssessmentAttemptResponse attempt = assessmentService.startAttempt(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(attempt);
    }

    @PostMapping("/attempts/{id}/submit")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Submit assessment attempt", description = "Submits an assessment attempt (User)")
    public ResponseEntity<AssessmentAttemptResponse> submitAttempt(
            @PathVariable Long id,
            @Valid @RequestBody AssessmentAttemptRequest request) {
        return ResponseEntity.ok(assessmentService.submitAttempt(id, request));
    }

    @GetMapping("/{assessmentId}/attempts/my")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get my attempts", description = "Returns current user's attempts for an assessment")
    public ResponseEntity<List<AssessmentAttemptResponse>> getMyAttempts(@PathVariable Long assessmentId) {
        return ResponseEntity.ok(assessmentService.getMyAttempts(assessmentId));
    }

    @GetMapping("/{assessmentId}/attempts")
    @PreAuthorize("hasAnyRole('ADMIN', 'INSTRUCTOR')")
    @Operation(summary = "Get all attempts", description = "Returns all attempts for an assessment (Admin/Instructor)")
    public ResponseEntity<List<AssessmentAttemptResponse>> getAssessmentAttempts(@PathVariable Long assessmentId) {
        return ResponseEntity.ok(assessmentService.getAssessmentAttempts(assessmentId));
    }
}

