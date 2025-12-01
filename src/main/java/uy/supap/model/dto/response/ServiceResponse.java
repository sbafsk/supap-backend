package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceResponse {

    private Long id;
    private String title;
    private String description;
    private String iconName;
    private List<String> details;
    private Integer order;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Convert Service entity to ServiceResponse DTO.
     *
     * @param service the service entity
     * @return ServiceResponse DTO
     */
    public static ServiceResponse fromEntity(Service service) {
        return ServiceResponse.builder()
                .id(service.getId())
                .title(service.getTitle())
                .description(service.getDescription())
                .iconName(service.getIconName())
                .details(service.getDetails())
                .order(service.getOrder())
                .active(service.getActive())
                .createdAt(service.getCreatedAt())
                .updatedAt(service.getUpdatedAt())
                .build();
    }
}

