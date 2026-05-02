package com.gym.membership.scheduler;

import com.gym.membership.service.AlertService;
import com.gym.membership.service.MembershipService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MembershipScheduler {

    private final AlertService     alertService;
    private final MembershipService membershipService;

    /**
     * Runs every day at 8:00 AM.
     * 1. Expires memberships past their end date.
     * 2. Sends expiry alerts for memberships expiring soon.
     *
     * Cron format: second  minute  hour  day  month  weekday
     */
    @Scheduled(cron = "0 0 8 * * *")
    public void runDailyMembershipTasks() {
        log.info("===== Daily Membership Scheduler Started =====");

        // Step 1: auto-expire overdue memberships
        membershipService.expireOverdueMemberships();

        // Step 2: send alerts for memberships expiring soon
        alertService.sendExpiryAlerts();

        log.info("===== Daily Membership Scheduler Finished =====");
    }
}
