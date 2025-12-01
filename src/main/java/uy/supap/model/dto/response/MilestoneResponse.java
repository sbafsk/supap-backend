package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Milestone;

/**
 * Milestone response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MilestoneResponse {

    private Long id;
    private String year;
    private String title;
    private String description;
    private Integer order;

    /**
     * Convert Milestone entity to MilestoneResponse DTO.
     *
     * @param milestone the milestone entity
     * @return MilestoneResponse DTO
     */
    public static MilestoneResponse fromEntity(Milestone milestone) {
        return MilestoneResponse.builder()
                .id(milestone.getId())
                .year(milestone.getYear())
                .title(milestone.getTitle())
                .description(milestone.getDescription())
                .order(milestone.getOrder())
                .build();
    }
}

