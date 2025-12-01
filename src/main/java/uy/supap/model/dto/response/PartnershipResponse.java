package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Partnership;

/**
 * Partnership response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartnershipResponse {

    private Long id;
    private Partnership.PartnershipCategory category;
    private String organizationName;
    private String logoUrl;
    private String websiteUrl;
    private Integer order;
    private Boolean active;

    /**
     * Convert Partnership entity to PartnershipResponse DTO.
     *
     * @param partnership the partnership entity
     * @return PartnershipResponse DTO
     */
    public static PartnershipResponse fromEntity(Partnership partnership) {
        return PartnershipResponse.builder()
                .id(partnership.getId())
                .category(partnership.getCategory())
                .organizationName(partnership.getOrganizationName())
                .logoUrl(partnership.getLogoUrl())
                .websiteUrl(partnership.getWebsiteUrl())
                .order(partnership.getOrder())
                .active(partnership.getActive())
                .build();
    }
}

