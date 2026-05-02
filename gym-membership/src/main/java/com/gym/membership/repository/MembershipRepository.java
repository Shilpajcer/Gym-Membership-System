package com.gym.membership.repository;

import com.gym.membership.entity.Membership;
import com.gym.membership.entity.Membership.MembershipStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {

    List<Membership> findByMemberId(Long memberId);

    List<Membership> findByStatus(MembershipStatus status);

    // Find active memberships expiring between two dates (used by the alert scheduler)
    @Query("SELECT m FROM Membership m WHERE m.status = 'ACTIVE' " +
           "AND m.endDate BETWEEN :from AND :to")
    List<Membership> findActiveExpiringSoon(@Param("from") LocalDate from,
                                           @Param("to") LocalDate to);

    // Check if member already has an active membership
    boolean existsByMemberIdAndStatus(Long memberId, MembershipStatus status);
}
