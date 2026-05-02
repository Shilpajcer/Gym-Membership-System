package com.gym.membership.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "memberships")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Membership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "plan_id", nullable = false)
    private Plan plan;

    @Column(nullable = false, updatable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MembershipStatus status;

    // Price at the time of purchase (plan price may change later)
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePaid;

    @PrePersist
    private void setDefaults() {
        if (this.startDate == null) this.startDate = LocalDate.now();
        if (this.status == null) this.status = MembershipStatus.ACTIVE;
    }

    public enum MembershipStatus {
        ACTIVE, EXPIRED, CANCELLED
    }
}
