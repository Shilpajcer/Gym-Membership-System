package com.gym.membership.service;

import com.gym.membership.dto.PlanRequest;
import com.gym.membership.dto.PlanResponse;

import java.util.List;

public interface PlanService {

    PlanResponse createPlan(PlanRequest request);

    PlanResponse getPlanById(Long id);

    List<PlanResponse> getAllPlans();

    List<PlanResponse> getActivePlans();

    PlanResponse updatePlan(Long id, PlanRequest request);

    void deactivatePlan(Long id);
}
