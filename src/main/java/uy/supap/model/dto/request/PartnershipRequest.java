package uy.supap.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Partnership;

/**
 * Partnership creation/update request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartnershipRequest {

    @NotNull(message = "Category is required")
    private Partnership.PartnershipCategory category;

    @NotBlank(message = "Organization name is required")
    @Size(max = 255, message = "Organization name must not exceed 255 characters")
    private String organizationName;

    @Size(max = 500, message = "Logo URL must not exceed 500 characters")
    private String logoUrl;

    @Size(max = 500, message = "Website URL must not exceed 500 characters")
    private String websiteUrl;

    private Integer order;

    private Boolean active;
}

