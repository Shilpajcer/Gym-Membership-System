package com.gym.membership.serviceimpl;

import com.gym.membership.entity.AlertLog;
import com.gym.membership.entity.Membership;
import com.gym.membership.repository.AlertLogRepository;
import com.gym.membership.repository.MembershipRepository;
import com.gym.membership.service.AlertService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AlertServiceImpl implements AlertService {

    private final MembershipRepository membershipRepository;
    private final AlertLogRepository   alertLogRepository;

    @Value("${gym.alert.days-before-expiry:7}")
    private int daysBeforeExpiry;

    /**
     * Checks for memberships expiring within the next N days
     * and logs an alert for each one (simulates sending an email/SMS).
     *
     * In a production system you would inject JavaMailSender or
     * an SMS gateway here and send real notifications.
     */
    @Override
    @Transactional
    public void sendExpiryAlerts() {
        LocalDate today = LocalDate.now();
        LocalDate alertWindow = today.plusDays(daysBeforeExpiry);

        List<Membership> expiringSoon =
                membershipRepository.findActiveExpiringSoon(today, alertWindow);

        log.info("Alert check: {} memberships expiring within {} days", expiringSoon.size(), daysBeforeExpiry);

        for (Membership membership : expiringSoon) {
            long daysLeft = today.until(membership.getEndDate()).getDays();
            String alertType = "EXPIRY_" + daysLeft + "_DAYS";

            // Avoid sending the same alert type twice for the same membership
            if (alertLogRepository.existsByMembershipIdAndAlertType(membership.getId(), alertType)) {
                continue;
            }

            String message = buildAlertMessage(membership, daysLeft);

            AlertLog alertLog = AlertLog.builder()
                    .membership(membership)
                    .alertType(alertType)
                    .message(message)
                    .build();

            alertLogRepository.save(alertLog);

            // TODO: Replace this log with actual email/SMS sending
            log.warn("ALERT SENT → Member: {} | Email: {} | Plan: {} | Expires in {} days",
                    membership.getMember().getFullName(),
                    membership.getMember().getEmail(),
                    membership.getPlan().getName(),
                    daysLeft);
        }
    }

    @Override
    public List<AlertLog> getAlertsByMembershipId(Long membershipId) {
        return alertLogRepository.findByMembershipId(membershipId);
    }

    // ── Helper ──────────────────────────────────────────────────────────────
    private String buildAlertMessage(Membership membership, long daysLeft) {
        return String.format(
                "Dear %s, your '%s' gym membership expires on %s (%d day(s) remaining). " +
                "Please renew to continue enjoying uninterrupted access.",
                membership.getMember().getFullName(),
                membership.getPlan().getName(),
                membership.getEndDate(),
                daysLeft
        );
    }
}
