package uy.supap.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uy.supap.model.dto.request.EnrollmentRequest;
import uy.supap.model.dto.request.StudentProgressRequest;
import uy.supap.model.dto.response.EnrollmentResponse;
import uy.supap.model.dto.response.StudentProgressResponse;
import uy.supap.service.EnrollmentService;
import uy.supap.service.StudentProgressService;

import java.util.List;

/**
 * Enrollment controller.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/enrollments")
@RequiredArgsConstructor
@Tag(name = "Enrollments", description = "Course enrollment endpoints")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;
    private final StudentProgressService progressService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Enroll in course", description = "Enrolls the current user in a course")
    public ResponseEntity<EnrollmentResponse> enrollInCourse(@Valid @RequestBody EnrollmentRequest request) {
        log.info("Enrollment request for course: {}", request.getCourseId());
        EnrollmentResponse enrollment = enrollmentService.enrollInCourse(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollment);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get my enrollments", description = "Returns current user's enrollments")
    public ResponseEntity<Page<EnrollmentResponse>> getMyEnrollments(
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(enrollmentService.getMyEnrollments(pageable));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get enrollment by ID", description = "Returns enrollment details")
    public ResponseEntity<EnrollmentResponse> getEnrollmentById(@PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentById(id));
    }

    @GetMapping("/course/{courseId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'INSTRUCTOR')")
    @Operation(summary = "Get course enrollments", description = "Returns all enrollments for a course (Admin/Instructor)")
    public ResponseEntity<Page<EnrollmentResponse>> getCourseEnrollments(
            @PathVariable Long courseId,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(enrollmentService.getCourseEnrollments(courseId, pageable));
    }

    @PostMapping("/{enrollmentId}/progress")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Update progress", description = "Updates student progress for a lesson")
    public ResponseEntity<StudentProgressResponse> updateProgress(
            @PathVariable Long enrollmentId,
            @Valid @RequestBody StudentProgressRequest request) {
        return ResponseEntity.ok(progressService.updateProgress(enrollmentId, request));
    }

    @GetMapping("/{enrollmentId}/progress")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get progress", description = "Returns all progress for an enrollment")
    public ResponseEntity<List<StudentProgressResponse>> getProgress(
            @PathVariable Long enrollmentId) {
        return ResponseEntity.ok(progressService.getProgressByEnrollment(enrollmentId));
    }

    @PostMapping("/{enrollmentId}/lessons/{lessonId}/complete")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Mark lesson as complete", description = "Marks a lesson as completed")
    public ResponseEntity<StudentProgressResponse> markLessonComplete(
            @PathVariable Long enrollmentId,
            @PathVariable Long lessonId) {
        return ResponseEntity.ok(progressService.markLessonComplete(enrollmentId, lessonId));
    }

    @PostMapping("/{enrollmentId}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Activate enrollment", description = "Activates an enrollment (Admin only)")
    public ResponseEntity<EnrollmentResponse> activateEnrollment(@PathVariable Long enrollmentId) {
        return ResponseEntity.ok(enrollmentService.activateEnrollment(enrollmentId));
    }

    @PostMapping("/{enrollmentId}/complete")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Complete enrollment", description = "Marks an enrollment as completed (Admin only)")
    public ResponseEntity<EnrollmentResponse> completeEnrollment(@PathVariable Long enrollmentId) {
        return ResponseEntity.ok(enrollmentService.completeEnrollment(enrollmentId));
    }
}

