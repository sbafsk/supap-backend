package uy.supap.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uy.supap.model.dto.request.MilestoneRequest;
import uy.supap.model.dto.request.PartnershipRequest;
import uy.supap.model.dto.response.MilestoneResponse;
import uy.supap.model.dto.response.PartnershipResponse;
import uy.supap.model.entity.Partnership;
import uy.supap.service.OrganizationService;

import java.util.List;

/**
 * Organization controller.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/organization")
@RequiredArgsConstructor
@Tag(name = "Organization", description = "Organization information endpoints")
public class OrganizationController {

    private final OrganizationService organizationService;

    // Milestone endpoints
    @GetMapping("/milestones")
    @Operation(summary = "Get all milestones", description = "Returns list of milestones")
    public ResponseEntity<List<MilestoneResponse>> getAllMilestones() {
        return ResponseEntity.ok(organizationService.getAllMilestones());
    }

    @GetMapping("/milestones/{id}")
    @Operation(summary = "Get milestone by ID", description = "Returns milestone details")
    public ResponseEntity<MilestoneResponse> getMilestoneById(@PathVariable Long id) {
        return ResponseEntity.ok(organizationService.getMilestoneById(id));
    }

    @PostMapping("/milestones")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create milestone", description = "Creates a new milestone (Admin only)")
    public ResponseEntity<MilestoneResponse> createMilestone(@Valid @RequestBody MilestoneRequest request) {
        MilestoneResponse milestone = organizationService.createMilestone(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(milestone);
    }

    @PutMapping("/milestones/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update milestone", description = "Updates an existing milestone (Admin only)")
    public ResponseEntity<MilestoneResponse> updateMilestone(
            @PathVariable Long id,
            @Valid @RequestBody MilestoneRequest request) {
        return ResponseEntity.ok(organizationService.updateMilestone(id, request));
    }

    @DeleteMapping("/milestones/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete milestone", description = "Deletes a milestone (Admin only)")
    public ResponseEntity<Void> deleteMilestone(@PathVariable Long id) {
        organizationService.deleteMilestone(id);
        return ResponseEntity.noContent().build();
    }

    // Partnership endpoints
    @GetMapping("/partnerships")
    @Operation(summary = "Get all active partnerships", description = "Returns list of active partnerships")
    public ResponseEntity<List<PartnershipResponse>> getAllPartnerships(
            @RequestParam(required = false) Partnership.PartnershipCategory category) {
        if (category != null) {
            return ResponseEntity.ok(organizationService.getPartnershipsByCategory(category));
        }
        return ResponseEntity.ok(organizationService.getAllActivePartnerships());
    }

    @GetMapping("/partnerships/{id}")
    @Operation(summary = "Get partnership by ID", description = "Returns partnership details")
    public ResponseEntity<PartnershipResponse> getPartnershipById(@PathVariable Long id) {
        return ResponseEntity.ok(organizationService.getPartnershipById(id));
    }

    @PostMapping("/partnerships")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create partnership", description = "Creates a new partnership (Admin only)")
    public ResponseEntity<PartnershipResponse> createPartnership(@Valid @RequestBody PartnershipRequest request) {
        PartnershipResponse partnership = organizationService.createPartnership(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(partnership);
    }

    @PutMapping("/partnerships/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update partnership", description = "Updates an existing partnership (Admin only)")
    public ResponseEntity<PartnershipResponse> updatePartnership(
            @PathVariable Long id,
            @Valid @RequestBody PartnershipRequest request) {
        return ResponseEntity.ok(organizationService.updatePartnership(id, request));
    }

    @DeleteMapping("/partnerships/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete partnership", description = "Deletes a partnership (Admin only)")
    public ResponseEntity<Void> deletePartnership(@PathVariable Long id) {
        organizationService.deletePartnership(id);
        return ResponseEntity.noContent().build();
    }
}

