package com.gym.membership.controller;

import com.gym.membership.dto.ApiResponse;
import com.gym.membership.entity.AlertLog;
import com.gym.membership.service.AlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@RequiredArgsConstructor
public class AlertController {

    private final AlertService alertService;

    // GET /api/alerts/membership/{membershipId}   — view all alerts for a membership
    @GetMapping("/membership/{membershipId}")
    public ResponseEntity<ApiResponse<List<AlertLog>>> getAlerts(@PathVariable Long membershipId) {
        return ResponseEntity.ok(
                ApiResponse.success("Alerts fetched", alertService.getAlertsByMembershipId(membershipId)));
    }

    // POST /api/alerts/trigger   — manually run the scheduler (useful for testing in Postman)
    @PostMapping("/trigger")
    public ResponseEntity<ApiResponse<Void>> triggerAlerts() {
        alertService.sendExpiryAlerts();
        return ResponseEntity.ok(ApiResponse.success("Alert check completed", null));
    }
}
