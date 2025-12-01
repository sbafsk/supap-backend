package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.TeamCommissionRequest;
import uy.supap.model.dto.request.TeamMemberRequest;
import uy.supap.model.dto.response.TeamCommissionResponse;
import uy.supap.model.dto.response.TeamMemberResponse;
import uy.supap.model.entity.TeamCommission;
import uy.supap.model.entity.TeamMember;
import uy.supap.repository.TeamCommissionRepository;
import uy.supap.repository.TeamMemberRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing team commissions and members.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamCommissionRepository commissionRepository;
    private final TeamMemberRepository memberRepository;

    // Commission methods
    @Transactional(readOnly = true)
    public List<TeamCommissionResponse> getAllActiveCommissions() {
        log.debug("Fetching all active commissions");
        return commissionRepository.findByActiveTrueOrderByOrderAsc().stream()
                .map(TeamCommissionResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TeamCommissionResponse getCommissionById(Long id) {
        log.debug("Fetching commission by id: {}", id);
        TeamCommission commission = commissionRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Commission not found: {}", id);
                    return new ResourceNotFoundException("Commission not found with id: " + id);
                });
        return TeamCommissionResponse.fromEntity(commission);
    }

    @Transactional
    public TeamCommissionResponse createCommission(TeamCommissionRequest request) {
        log.info("Creating new commission: {}", request.getName());
        TeamCommission commission = TeamCommission.builder()
                .name(request.getName())
                .description(request.getDescription())
                .iconName(request.getIconName())
                .colorGradient(request.getColorGradient())
                .iconColor(request.getIconColor())
                .order(request.getOrder() != null ? request.getOrder() : 0)
                .active(request.getActive() != null ? request.getActive() : true)
                .members(new ArrayList<>())
                .build();
        TeamCommission savedCommission = commissionRepository.save(commission);

        // Add members if provided
        if (request.getMembers() != null && !request.getMembers().isEmpty()) {
            List<TeamMember> members = request.getMembers().stream()
                    .map(memberRequest -> createMemberFromRequest(memberRequest, savedCommission))
                    .toList();
            savedCommission.getMembers().addAll(members);
            commissionRepository.save(savedCommission);
        }

        log.info("Commission created successfully with id: {}", savedCommission.getId());
        return TeamCommissionResponse.fromEntity(savedCommission);
    }

    @Transactional
    public TeamCommissionResponse updateCommission(Long id, TeamCommissionRequest request) {
        log.info("Updating commission: {}", id);
        TeamCommission commission = commissionRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Commission not found for update: {}", id);
                    return new ResourceNotFoundException("Commission not found with id: " + id);
                });
        commission.setName(request.getName());
        commission.setDescription(request.getDescription());
        commission.setIconName(request.getIconName());
        commission.setColorGradient(request.getColorGradient());
        commission.setIconColor(request.getIconColor());
        if (request.getOrder() != null) {
            commission.setOrder(request.getOrder());
        }
        if (request.getActive() != null) {
            commission.setActive(request.getActive());
        }

        // Update members if provided
        if (request.getMembers() != null) {
            commission.getMembers().clear();
            List<TeamMember> members = request.getMembers().stream()
                    .map(memberRequest -> createMemberFromRequest(memberRequest, commission))
                    .toList();
            commission.getMembers().addAll(members);
        }

        TeamCommission updatedCommission = commissionRepository.save(commission);
        log.info("Commission updated successfully: {}", id);
        return TeamCommissionResponse.fromEntity(updatedCommission);
    }

    @Transactional
    public void deleteCommission(Long id) {
        log.info("Deleting commission: {}", id);
        if (!commissionRepository.existsById(id)) {
            log.warn("Commission not found for deletion: {}", id);
            throw new ResourceNotFoundException("Commission not found with id: " + id);
        }
        commissionRepository.deleteById(id);
        log.info("Commission deleted successfully: {}", id);
    }

    // Member methods
    @Transactional(readOnly = true)
    public List<TeamMemberResponse> getAllActiveMembers() {
        log.debug("Fetching all active members");
        return memberRepository.findByActiveTrueOrderByOrderAsc().stream()
                .map(TeamMemberResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TeamMemberResponse> getMembersByCommission(Long commissionId) {
        log.debug("Fetching members for commission: {}", commissionId);
        return memberRepository.findByCommissionIdAndActiveTrueOrderByOrderAsc(commissionId).stream()
                .map(TeamMemberResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TeamMemberResponse getMemberById(Long id) {
        log.debug("Fetching member by id: {}", id);
        TeamMember member = memberRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Member not found: {}", id);
                    return new ResourceNotFoundException("Member not found with id: " + id);
                });
        return TeamMemberResponse.fromEntity(member);
    }

    @Transactional
    public TeamMemberResponse createMember(TeamMemberRequest request) {
        log.info("Creating new member: {} {}", request.getFirstName(), request.getLastName());
        TeamCommission commission = null;
        if (request.getCommissionId() != null) {
            commission = commissionRepository.findById(request.getCommissionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Commission not found with id: " + request.getCommissionId()));
        }
        TeamMember member = createMemberFromRequest(request, commission);
        TeamMember savedMember = memberRepository.save(member);
        log.info("Member created successfully with id: {}", savedMember.getId());
        return TeamMemberResponse.fromEntity(savedMember);
    }

    @Transactional
    public TeamMemberResponse updateMember(Long id, TeamMemberRequest request) {
        log.info("Updating member: {}", id);
        TeamMember member = memberRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Member not found for update: {}", id);
                    return new ResourceNotFoundException("Member not found with id: " + id);
                });
        member.setFirstName(request.getFirstName());
        member.setLastName(request.getLastName());
        member.setTitle(request.getTitle());
        member.setPosition(request.getPosition());
        member.setRole(request.getRole());
        member.setBio(request.getBio());
        member.setPhotoUrl(request.getPhotoUrl());
        member.setEmail(request.getEmail());
        member.setLinkedin(request.getLinkedin());
        if (request.getOrder() != null) {
            member.setOrder(request.getOrder());
        }
        if (request.getActive() != null) {
            member.setActive(request.getActive());
        }
        if (request.getCommissionId() != null) {
            TeamCommission commission = commissionRepository.findById(request.getCommissionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Commission not found with id: " + request.getCommissionId()));
            member.setCommission(commission);
        }
        TeamMember updatedMember = memberRepository.save(member);
        log.info("Member updated successfully: {}", id);
        return TeamMemberResponse.fromEntity(updatedMember);
    }

    @Transactional
    public void deleteMember(Long id) {
        log.info("Deleting member: {}", id);
        if (!memberRepository.existsById(id)) {
            log.warn("Member not found for deletion: {}", id);
            throw new ResourceNotFoundException("Member not found with id: " + id);
        }
        memberRepository.deleteById(id);
        log.info("Member deleted successfully: {}", id);
    }

    private TeamMember createMemberFromRequest(TeamMemberRequest request, TeamCommission commission) {
        return TeamMember.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .title(request.getTitle())
                .position(request.getPosition())
                .commission(commission)
                .role(request.getRole())
                .bio(request.getBio())
                .photoUrl(request.getPhotoUrl())
                .email(request.getEmail())
                .linkedin(request.getLinkedin())
                .order(request.getOrder() != null ? request.getOrder() : 0)
                .active(request.getActive() != null ? request.getActive() : true)
                .build();
    }
}

