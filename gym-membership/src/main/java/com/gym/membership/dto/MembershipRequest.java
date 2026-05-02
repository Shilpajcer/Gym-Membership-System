package com.gym.membership.dto;

import com.gym.membership.entity.Membership;
import com.gym.membership.entity.Membership.MembershipStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

// ── Request ──────────────────────────────────────────────────────────────────
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MembershipRequest {

    @NotNull(message = "Member ID is required")
    private Long memberId;

    @NotNull(message = "Plan ID is required")
    private Long planId;

    // Optional: override start date; defaults to today if null
    private LocalDate startDate;
}
