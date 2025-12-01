package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.TeamCommission;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Team commission response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamCommissionResponse {

    private Long id;
    private String name;
    private String description;
    private String iconName;
    private String colorGradient;
    private String iconColor;
    private List<TeamMemberResponse> members;
    private Integer order;
    private Boolean active;

    /**
     * Convert TeamCommission entity to TeamCommissionResponse DTO.
     *
     * @param commission the commission entity
     * @return TeamCommissionResponse DTO
     */
    public static TeamCommissionResponse fromEntity(TeamCommission commission) {
        return TeamCommissionResponse.builder()
                .id(commission.getId())
                .name(commission.getName())
                .description(commission.getDescription())
                .iconName(commission.getIconName())
                .colorGradient(commission.getColorGradient())
                .iconColor(commission.getIconColor())
                .members(commission.getMembers() != null
                        ? commission.getMembers().stream()
                                .map(TeamMemberResponse::fromEntity)
                                .collect(Collectors.toList())
                        : null)
                .order(commission.getOrder())
                .active(commission.getActive())
                .build();
    }
}

