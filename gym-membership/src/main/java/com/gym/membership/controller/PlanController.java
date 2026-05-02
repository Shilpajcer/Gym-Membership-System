package com.gym.membership.controller;

import com.gym.membership.dto.ApiResponse;
import com.gym.membership.dto.PlanRequest;
import com.gym.membership.dto.PlanResponse;
import com.gym.membership.service.PlanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
@RequiredArgsConstructor
public class PlanController {

    private final PlanService planService;

    // POST /api/plans
    @PostMapping
    public ResponseEntity<ApiResponse<PlanResponse>> createPlan(
            @Valid @RequestBody PlanRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Plan created successfully", planService.createPlan(request)));
    }

    // GET /api/plans
    @GetMapping
    public ResponseEntity<ApiResponse<List<PlanResponse>>> getAllPlans() {
        return ResponseEntity.ok(
                ApiResponse.success("Plans fetched successfully", planService.getAllPlans()));
    }

    // GET /api/plans/active
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<PlanResponse>>> getActivePlans() {
        return ResponseEntity.ok(
                ApiResponse.success("Active plans fetched", planService.getActivePlans()));
    }

    // GET /api/plans/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PlanResponse>> getPlanById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success("Plan fetched successfully", planService.getPlanById(id)));
    }

    // PUT /api/plans/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PlanResponse>> updatePlan(
            @PathVariable Long id, @Valid @RequestBody PlanRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success("Plan updated successfully", planService.updatePlan(id, request)));
    }

    // PATCH /api/plans/{id}/deactivate
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivatePlan(@PathVariable Long id) {
        planService.deactivatePlan(id);
        return ResponseEntity.ok(ApiResponse.success("Plan deactivated", null));
    }
}
