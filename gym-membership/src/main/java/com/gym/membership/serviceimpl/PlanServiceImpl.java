package com.gym.membership.serviceimpl;

import com.gym.membership.dto.PlanRequest;
import com.gym.membership.dto.PlanResponse;
import com.gym.membership.entity.Plan;
import com.gym.membership.exception.BusinessException;
import com.gym.membership.exception.ResourceNotFoundException;
import com.gym.membership.repository.PlanRepository;
import com.gym.membership.service.PlanService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PlanServiceImpl implements PlanService {

    private final PlanRepository planRepository;

    @Override
    @Transactional
    public PlanResponse createPlan(PlanRequest request) {
        if (planRepository.existsByName(request.getName())) {
            throw new BusinessException("Plan with name '" + request.getName() + "' already exists");
        }

        Plan plan = Plan.builder()
                .name(request.getName())
                .description(request.getDescription())
                .durationMonths(request.getDurationMonths())
                .price(request.getPrice())
                .active(true)
                .build();

        return PlanResponse.from(planRepository.save(plan));
    }

    @Override
    @Transactional(readOnly = true)
    public PlanResponse getPlanById(Long id) {
        return PlanResponse.from(findPlanOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlanResponse> getAllPlans() {
        return planRepository.findAll().stream()
                .map(PlanResponse::from)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlanResponse> getActivePlans() {
        return planRepository.findByActiveTrue().stream()
                .map(PlanResponse::from)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PlanResponse updatePlan(Long id, PlanRequest request) {
        Plan plan = findPlanOrThrow(id);
        plan.setName(request.getName());
        plan.setDescription(request.getDescription());
        plan.setDurationMonths(request.getDurationMonths());
        plan.setPrice(request.getPrice());
        return PlanResponse.from(planRepository.save(plan));
    }

    @Override
    @Transactional
    public void deactivatePlan(Long id) {
        Plan plan = findPlanOrThrow(id);
        plan.setActive(false);
        planRepository.save(plan);
        log.info("Plan deactivated: ID {}", id);
    }

    private Plan findPlanOrThrow(Long id) {
        return planRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found with ID: " + id));
    }
}
