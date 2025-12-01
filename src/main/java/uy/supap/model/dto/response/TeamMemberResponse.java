package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.TeamMember;

/**
 * Team member response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamMemberResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String title;
    private String position;
    private Long commissionId;
    private String commissionName;
    private TeamMember.MemberRole role;
    private String bio;
    private String photoUrl;
    private String email;
    private String linkedin;
    private Integer order;
    private Boolean active;

    /**
     * Convert TeamMember entity to TeamMemberResponse DTO.
     *
     * @param member the member entity
     * @return TeamMemberResponse DTO
     */
    public static TeamMemberResponse fromEntity(TeamMember member) {
        return TeamMemberResponse.builder()
                .id(member.getId())
                .firstName(member.getFirstName())
                .lastName(member.getLastName())
                .title(member.getTitle())
                .position(member.getPosition())
                .commissionId(member.getCommission() != null ? member.getCommission().getId() : null)
                .commissionName(member.getCommission() != null ? member.getCommission().getName() : null)
                .role(member.getRole())
                .bio(member.getBio())
                .photoUrl(member.getPhotoUrl())
                .email(member.getEmail())
                .linkedin(member.getLinkedin())
                .order(member.getOrder())
                .active(member.getActive())
                .build();
    }
}

