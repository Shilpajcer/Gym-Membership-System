package com.gym.membership.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "alert_logs")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class AlertLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "membership_id", nullable = false)
    private Membership membership;

    @Column(nullable = false)
    private String alertType;  // e.g. "EXPIRY_7_DAYS", "EXPIRY_3_DAYS", "EXPIRY_1_DAY"

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(nullable = false, updatable = false)
    private LocalDateTime sentAt;

    @PrePersist
    private void setDefaults() {
        this.sentAt = LocalDateTime.now();
    }
}
