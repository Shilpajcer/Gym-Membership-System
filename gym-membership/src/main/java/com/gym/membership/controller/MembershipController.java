package com.gym.membership.controller;

import com.gym.membership.dto.ApiResponse;
import com.gym.membership.dto.MembershipRequest;
import com.gym.membership.dto.MembershipResponse;
import com.gym.membership.service.MembershipService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memberships")
@RequiredArgsConstructor
public class MembershipController {

    private final MembershipService membershipService;

    // POST /api/memberships   — assign a plan to a member
    @PostMapping
    public ResponseEntity<ApiResponse<MembershipResponse>> assignMembership(
            @Valid @RequestBody MembershipRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Membership assigned successfully",
                        membershipService.assignMembership(request)));
    }

    // GET /api/memberships/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MembershipResponse>> getMembershipById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success("Membership fetched", membershipService.getMembershipById(id)));
    }

    // GET /api/memberships/member/{memberId}   — history for one member
    @GetMapping("/member/{memberId}")
    public ResponseEntity<ApiResponse<List<MembershipResponse>>> getMembershipsByMember(
            @PathVariable Long memberId) {
        return ResponseEntity.ok(
                ApiResponse.success("Member's memberships fetched",
                        membershipService.getMembershipsByMemberId(memberId)));
    }

    // GET /api/memberships/active   — all currently active
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<MembershipResponse>>> getAllActive() {
        return ResponseEntity.ok(
                ApiResponse.success("Active memberships fetched",
                        membershipService.getAllActiveMemberships()));
    }

    // POST /api/memberships/{id}/renew?planId={planId}
    @PostMapping("/{id}/renew")
    public ResponseEntity<ApiResponse<MembershipResponse>> renewMembership(
            @PathVariable Long id, @RequestParam Long planId) {
        return ResponseEntity.ok(
                ApiResponse.success("Membership renewed successfully",
                        membershipService.renewMembership(id, planId)));
    }

    // PATCH /api/memberships/{id}/cancel
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<Void>> cancelMembership(@PathVariable Long id) {
        membershipService.cancelMembership(id);
        return ResponseEntity.ok(ApiResponse.success("Membership cancelled", null));
    }
}
