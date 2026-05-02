package com.gym.membership.repository;

import com.gym.membership.entity.AlertLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlertLogRepository extends JpaRepository<AlertLog, Long> {

    List<AlertLog> findByMembershipId(Long membershipId);

    // Avoid duplicate alerts for the same membership + alert type on the same day
    boolean existsByMembershipIdAndAlertType(Long membershipId, String alertType);
}
