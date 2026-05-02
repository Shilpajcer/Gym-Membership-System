package com.gym.membership.service;

import com.gym.membership.dto.ApiResponse;
import com.gym.membership.entity.AlertLog;

import java.util.List;

public interface AlertService {

    // Called by scheduler — checks all memberships expiring soon and logs alerts
    void sendExpiryAlerts();

    List<AlertLog> getAlertsByMembershipId(Long membershipId);
}
