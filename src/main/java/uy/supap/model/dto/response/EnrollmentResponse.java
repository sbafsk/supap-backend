package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Enrollment;

import java.time.LocalDateTime;

/**
 * Enrollment response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentResponse {

    private Long id;
    private Long userId;
    private Long courseId;
    private String courseTitle;
    private String courseSlug;
    private Enrollment.EnrollmentStatus status;
    private LocalDateTime enrolledAt;
    private LocalDateTime completedAt;
    private LocalDateTime expiresAt;
    private Integer progressPercentage;
    private Long paymentId;

    /**
     * Convert Enrollment entity to EnrollmentResponse DTO.
     *
     * @param enrollment the enrollment entity
     * @return EnrollmentResponse DTO
     */
    public static EnrollmentResponse fromEntity(Enrollment enrollment) {
        return EnrollmentResponse.builder()
                .id(enrollment.getId())
                .userId(enrollment.getUser() != null ? enrollment.getUser().getId() : null)
                .courseId(enrollment.getCourse() != null ? enrollment.getCourse().getId() : null)
                .courseTitle(enrollment.getCourse() != null ? enrollment.getCourse().getTitle() : null)
                .courseSlug(enrollment.getCourse() != null ? enrollment.getCourse().getSlug() : null)
                .status(enrollment.getStatus())
                .enrolledAt(enrollment.getEnrolledAt())
                .completedAt(enrollment.getCompletedAt())
                .expiresAt(enrollment.getExpiresAt())
                .progressPercentage(enrollment.getProgressPercentage())
                .paymentId(enrollment.getPayment() != null ? enrollment.getPayment().getId() : null)
                .build();
    }
}

