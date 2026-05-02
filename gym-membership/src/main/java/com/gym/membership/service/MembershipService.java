package com.gym.membership.service;

import com.gym.membership.dto.MembershipRequest;
import com.gym.membership.dto.MembershipResponse;

import java.util.List;

public interface MembershipService {

    MembershipResponse assignMembership(MembershipRequest request);

    MembershipResponse getMembershipById(Long id);

    List<MembershipResponse> getMembershipsByMemberId(Long memberId);

    List<MembershipResponse> getAllActiveMemberships();

    MembershipResponse renewMembership(Long membershipId, Long newPlanId);

    void cancelMembership(Long membershipId);

    // Called by the scheduler to auto-expire memberships past their end date
    void expireOverdueMemberships();
}
