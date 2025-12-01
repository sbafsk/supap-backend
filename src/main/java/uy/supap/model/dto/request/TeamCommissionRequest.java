package uy.supap.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Team commission creation/update request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamCommissionRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name must not exceed 255 characters")
    private String name;

    private String description;

    @Size(max = 100, message = "Icon name must not exceed 100 characters")
    private String iconName;

    @Size(max = 100, message = "Color gradient must not exceed 100 characters")
    private String colorGradient;

    @Size(max = 50, message = "Icon color must not exceed 50 characters")
    private String iconColor;

    private Integer order;

    private Boolean active;

    private List<TeamMemberRequest> members;
}

