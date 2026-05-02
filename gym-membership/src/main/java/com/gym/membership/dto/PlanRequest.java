package com.gym.membership.dto;

import com.gym.membership.entity.Plan;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

// ── Request ──────────────────────────────────────────────────────────────────
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PlanRequest {

    @NotBlank(message = "Plan name is required")
    private String name;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Duration in months is required")
    @Min(value = 1, message = "Duration must be at least 1 month")
    private Integer durationMonths;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be positive")
    private BigDecimal price;
}
