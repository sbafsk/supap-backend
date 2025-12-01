package uy.supap.model.dto.request;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.TeamMember;

/**
 * Team member creation/update request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamMemberRequest {

    @Size(max = 100, message = "First name must not exceed 100 characters")
    private String firstName;

    @Size(max = 100, message = "Last name must not exceed 100 characters")
    private String lastName;

    @Size(max = 50, message = "Title must not exceed 50 characters")
    private String title;

    @Size(max = 100, message = "Position must not exceed 100 characters")
    private String position;

    private Long commissionId;

    private TeamMember.MemberRole role;

    private String bio;

    @Size(max = 500, message = "Photo URL must not exceed 500 characters")
    private String photoUrl;

    @Size(max = 255, message = "Email must not exceed 255 characters")
    private String email;

    @Size(max = 255, message = "LinkedIn must not exceed 255 characters")
    private String linkedin;

    private Integer order;

    private Boolean active;
}

