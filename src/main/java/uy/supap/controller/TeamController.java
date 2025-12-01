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
import uy.supap.model.dto.request.TeamCommissionRequest;
import uy.supap.model.dto.request.TeamMemberRequest;
import uy.supap.model.dto.response.TeamCommissionResponse;
import uy.supap.model.dto.response.TeamMemberResponse;
import uy.supap.service.TeamService;

import java.util.List;

/**
 * Team controller.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/team")
@RequiredArgsConstructor
@Tag(name = "Team", description = "Team management endpoints")
public class TeamController {

    private final TeamService teamService;

    // Commission endpoints
    @GetMapping("/commissions")
    @Operation(summary = "Get all active commissions", description = "Returns list of active commissions")
    public ResponseEntity<List<TeamCommissionResponse>> getAllCommissions() {
        return ResponseEntity.ok(teamService.getAllActiveCommissions());
    }

    @GetMapping("/commissions/{id}")
    @Operation(summary = "Get commission by ID", description = "Returns commission details")
    public ResponseEntity<TeamCommissionResponse> getCommissionById(@PathVariable Long id) {
        return ResponseEntity.ok(teamService.getCommissionById(id));
    }

    @PostMapping("/commissions")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create commission", description = "Creates a new commission (Admin only)")
    public ResponseEntity<TeamCommissionResponse> createCommission(@Valid @RequestBody TeamCommissionRequest request) {
        TeamCommissionResponse commission = teamService.createCommission(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(commission);
    }

    @PutMapping("/commissions/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update commission", description = "Updates an existing commission (Admin only)")
    public ResponseEntity<TeamCommissionResponse> updateCommission(
            @PathVariable Long id,
            @Valid @RequestBody TeamCommissionRequest request) {
        return ResponseEntity.ok(teamService.updateCommission(id, request));
    }

    @DeleteMapping("/commissions/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete commission", description = "Deletes a commission (Admin only)")
    public ResponseEntity<Void> deleteCommission(@PathVariable Long id) {
        teamService.deleteCommission(id);
        return ResponseEntity.noContent().build();
    }

    // Member endpoints
    @GetMapping("/members")
    @Operation(summary = "Get all active members", description = "Returns list of active team members")
    public ResponseEntity<List<TeamMemberResponse>> getAllMembers() {
        return ResponseEntity.ok(teamService.getAllActiveMembers());
    }

    @GetMapping("/members/commission/{commissionId}")
    @Operation(summary = "Get members by commission", description = "Returns members of a specific commission")
    public ResponseEntity<List<TeamMemberResponse>> getMembersByCommission(@PathVariable Long commissionId) {
        return ResponseEntity.ok(teamService.getMembersByCommission(commissionId));
    }

    @GetMapping("/members/{id}")
    @Operation(summary = "Get member by ID", description = "Returns member details")
    public ResponseEntity<TeamMemberResponse> getMemberById(@PathVariable Long id) {
        return ResponseEntity.ok(teamService.getMemberById(id));
    }

    @PostMapping("/members")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create member", description = "Creates a new team member (Admin only)")
    public ResponseEntity<TeamMemberResponse> createMember(@Valid @RequestBody TeamMemberRequest request) {
        TeamMemberResponse member = teamService.createMember(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(member);
    }

    @PutMapping("/members/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update member", description = "Updates an existing team member (Admin only)")
    public ResponseEntity<TeamMemberResponse> updateMember(
            @PathVariable Long id,
            @Valid @RequestBody TeamMemberRequest request) {
        return ResponseEntity.ok(teamService.updateMember(id, request));
    }

    @DeleteMapping("/members/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete member", description = "Deletes a team member (Admin only)")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id) {
        teamService.deleteMember(id);
        return ResponseEntity.noContent().build();
    }
}

