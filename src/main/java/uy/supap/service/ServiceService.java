package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.ServiceRequest;
import uy.supap.model.dto.response.ServiceResponse;
import uy.supap.repository.ServiceRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing services.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceService {

    private final ServiceRepository serviceRepository;

    @Transactional(readOnly = true)
    public List<ServiceResponse> getAllActiveServices() {
        log.debug("Fetching all active services");
        return serviceRepository.findByActiveTrueOrderByOrderAsc().stream()
                .map(ServiceResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ServiceResponse getServiceById(Long id) {
        log.debug("Fetching service by id: {}", id);
        uy.supap.model.entity.Service service = serviceRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Service not found: {}", id);
                    return new ResourceNotFoundException("Service not found with id: " + id);
                });
        return ServiceResponse.fromEntity(service);
    }

    @Transactional
    public ServiceResponse createService(ServiceRequest request) {
        log.info("Creating new service: {}", request.getTitle());
        uy.supap.model.entity.Service service = uy.supap.model.entity.Service.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .iconName(request.getIconName())
                .details(request.getDetails())
                .order(request.getOrder() != null ? request.getOrder() : 0)
                .active(request.getActive() != null ? request.getActive() : true)
                .build();
        uy.supap.model.entity.Service savedService = serviceRepository.save(service);
        log.info("Service created successfully with id: {}", savedService.getId());
        return ServiceResponse.fromEntity(savedService);
    }

    @Transactional
    public ServiceResponse updateService(Long id, ServiceRequest request) {
        log.info("Updating service: {}", id);
        uy.supap.model.entity.Service service = serviceRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Service not found for update: {}", id);
                    return new ResourceNotFoundException("Service not found with id: " + id);
                });
        service.setTitle(request.getTitle());
        service.setDescription(request.getDescription());
        service.setIconName(request.getIconName());
        service.setDetails(request.getDetails());
        if (request.getOrder() != null) {
            service.setOrder(request.getOrder());
        }
        if (request.getActive() != null) {
            service.setActive(request.getActive());
        }
        uy.supap.model.entity.Service updatedService = serviceRepository.save(service);
        log.info("Service updated successfully: {}", id);
        return ServiceResponse.fromEntity(updatedService);
    }

    @Transactional
    public void deleteService(Long id) {
        log.info("Deleting service: {}", id);
        if (!serviceRepository.existsById(id)) {
            log.warn("Service not found for deletion: {}", id);
            throw new ResourceNotFoundException("Service not found with id: " + id);
        }
        serviceRepository.deleteById(id);
        log.info("Service deleted successfully: {}", id);
    }
}

