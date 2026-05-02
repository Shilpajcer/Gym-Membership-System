package com.gym.membership.dto;

import com.gym.membership.entity.Plan;
import lombok.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PlanResponse {

    private Long id;
    private String name;
    private String description;
    private Integer durationMonths;
    private BigDecimal price;
    private boolean active;

    public static PlanResponse from(Plan plan) {
        return PlanResponse.builder()
                .id(plan.getId())
                .name(plan.getName())
                .description(plan.getDescription())
                .durationMonths(plan.getDurationMonths())
                .price(plan.getPrice())
                .active(plan.isActive())
                .build();
    }
}
