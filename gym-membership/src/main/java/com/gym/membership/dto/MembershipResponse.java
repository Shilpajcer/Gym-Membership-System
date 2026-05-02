package com.gym.membership.dto;

import com.gym.membership.entity.Membership;
import com.gym.membership.entity.Membership.MembershipStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MembershipResponse {

    private Long id;
    private Long memberId;
    private String memberName;
    private String memberEmail;
    private Long planId;
    private String planName;
    private Integer planDurationMonths;
    private LocalDate startDate;
    private LocalDate endDate;
    private MembershipStatus status;
    private BigDecimal pricePaid;
    private long daysUntilExpiry;

    public static MembershipResponse from(Membership m) {
        long days = LocalDate.now().until(m.getEndDate()).getDays();
        return MembershipResponse.builder()
                .id(m.getId())
                .memberId(m.getMember().getId())
                .memberName(m.getMember().getFullName())
                .memberEmail(m.getMember().getEmail())
                .planId(m.getPlan().getId())
                .planName(m.getPlan().getName())
                .planDurationMonths(m.getPlan().getDurationMonths())
                .startDate(m.getStartDate())
                .endDate(m.getEndDate())
                .status(m.getStatus())
                .pricePaid(m.getPricePaid())
                .daysUntilExpiry(days < 0 ? 0 : days)
                .build();
    }
}
