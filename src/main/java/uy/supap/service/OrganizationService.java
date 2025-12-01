package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.MilestoneRequest;
import uy.supap.model.dto.request.PartnershipRequest;
import uy.supap.model.dto.response.MilestoneResponse;
import uy.supap.model.dto.response.PartnershipResponse;
import uy.supap.model.entity.Milestone;
import uy.supap.model.entity.Partnership;
import uy.supap.repository.MilestoneRepository;
import uy.supap.repository.PartnershipRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing organization information (milestones and partnerships).
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrganizationService {

    private final MilestoneRepository milestoneRepository;
    private final PartnershipRepository partnershipRepository;

    // Milestone methods
    @Transactional(readOnly = true)
    public List<MilestoneResponse> getAllMilestones() {
        log.debug("Fetching all milestones");
        return milestoneRepository.findAllByOrderByOrderAsc().stream()
                .map(MilestoneResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MilestoneResponse getMilestoneById(Long id) {
        log.debug("Fetching milestone by id: {}", id);
        Milestone milestone = milestoneRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Milestone not found: {}", id);
                    return new ResourceNotFoundException("Milestone not found with id: " + id);
                });
        return MilestoneResponse.fromEntity(milestone);
    }

    @Transactional
    public MilestoneResponse createMilestone(MilestoneRequest request) {
        log.info("Creating new milestone: {}", request.getTitle());
        Milestone milestone = Milestone.builder()
                .year(request.getYear())
                .title(request.getTitle())
                .description(request.getDescription())
                .order(request.getOrder() != null ? request.getOrder() : 0)
                .build();
        Milestone savedMilestone = milestoneRepository.save(milestone);
        log.info("Milestone created successfully with id: {}", savedMilestone.getId());
        return MilestoneResponse.fromEntity(savedMilestone);
    }

    @Transactional
    public MilestoneResponse updateMilestone(Long id, MilestoneRequest request) {
        log.info("Updating milestone: {}", id);
        Milestone milestone = milestoneRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Milestone not found for update: {}", id);
                    return new ResourceNotFoundException("Milestone not found with id: " + id);
                });
        milestone.setYear(request.getYear());
        milestone.setTitle(request.getTitle());
        milestone.setDescription(request.getDescription());
        if (request.getOrder() != null) {
            milestone.setOrder(request.getOrder());
        }
        Milestone updatedMilestone = milestoneRepository.save(milestone);
        log.info("Milestone updated successfully: {}", id);
        return MilestoneResponse.fromEntity(updatedMilestone);
    }

    @Transactional
    public void deleteMilestone(Long id) {
        log.info("Deleting milestone: {}", id);
        if (!milestoneRepository.existsById(id)) {
            log.warn("Milestone not found for deletion: {}", id);
            throw new ResourceNotFoundException("Milestone not found with id: " + id);
        }
        milestoneRepository.deleteById(id);
        log.info("Milestone deleted successfully: {}", id);
    }

    // Partnership methods
    @Transactional(readOnly = true)
    public List<PartnershipResponse> getAllActivePartnerships() {
        log.debug("Fetching all active partnerships");
        return partnershipRepository.findByActiveTrueOrderByOrderAsc().stream()
                .map(PartnershipResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PartnershipResponse> getPartnershipsByCategory(Partnership.PartnershipCategory category) {
        log.debug("Fetching partnerships by category: {}", category);
        return partnershipRepository.findByCategoryAndActiveTrueOrderByOrderAsc(category).stream()
                .map(PartnershipResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PartnershipResponse getPartnershipById(Long id) {
        log.debug("Fetching partnership by id: {}", id);
        Partnership partnership = partnershipRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Partnership not found: {}", id);
                    return new ResourceNotFoundException("Partnership not found with id: " + id);
                });
        return PartnershipResponse.fromEntity(partnership);
    }

    @Transactional
    public PartnershipResponse createPartnership(PartnershipRequest request) {
        log.info("Creating new partnership: {}", request.getOrganizationName());
        Partnership partnership = Partnership.builder()
                .category(request.getCategory())
                .organizationName(request.getOrganizationName())
                .logoUrl(request.getLogoUrl())
                .websiteUrl(request.getWebsiteUrl())
                .order(request.getOrder() != null ? request.getOrder() : 0)
                .active(request.getActive() != null ? request.getActive() : true)
                .build();
        Partnership savedPartnership = partnershipRepository.save(partnership);
        log.info("Partnership created successfully with id: {}", savedPartnership.getId());
        return PartnershipResponse.fromEntity(savedPartnership);
    }

    @Transactional
    public PartnershipResponse updatePartnership(Long id, PartnershipRequest request) {
        log.info("Updating partnership: {}", id);
        Partnership partnership = partnershipRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Partnership not found for update: {}", id);
                    return new ResourceNotFoundException("Partnership not found with id: " + id);
                });
        partnership.setCategory(request.getCategory());
        partnership.setOrganizationName(request.getOrganizationName());
        partnership.setLogoUrl(request.getLogoUrl());
        partnership.setWebsiteUrl(request.getWebsiteUrl());
        if (request.getOrder() != null) {
            partnership.setOrder(request.getOrder());
        }
        if (request.getActive() != null) {
            partnership.setActive(request.getActive());
        }
        Partnership updatedPartnership = partnershipRepository.save(partnership);
        log.info("Partnership updated successfully: {}", id);
        return PartnershipResponse.fromEntity(updatedPartnership);
    }

    @Transactional
    public void deletePartnership(Long id) {
        log.info("Deleting partnership: {}", id);
        if (!partnershipRepository.existsById(id)) {
            log.warn("Partnership not found for deletion: {}", id);
            throw new ResourceNotFoundException("Partnership not found with id: " + id);
        }
        partnershipRepository.deleteById(id);
        log.info("Partnership deleted successfully: {}", id);
    }
}

