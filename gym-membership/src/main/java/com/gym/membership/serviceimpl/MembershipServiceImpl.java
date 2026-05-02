package com.gym.membership.serviceimpl;

import com.gym.membership.dto.MembershipRequest;
import com.gym.membership.dto.MembershipResponse;
import com.gym.membership.entity.Member;
import com.gym.membership.entity.Membership;
import com.gym.membership.entity.Membership.MembershipStatus;
import com.gym.membership.entity.Plan;
import com.gym.membership.exception.BusinessException;
import com.gym.membership.exception.ResourceNotFoundException;
import com.gym.membership.repository.MemberRepository;
import com.gym.membership.repository.MembershipRepository;
import com.gym.membership.repository.PlanRepository;
import com.gym.membership.service.MembershipService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class MembershipServiceImpl implements MembershipService {

    private final MembershipRepository membershipRepository;
    private final MemberRepository     memberRepository;
    private final PlanRepository       planRepository;

    @Override
    @Transactional
    public MembershipResponse assignMembership(MembershipRequest request) {
        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("Member not found: " + request.getMemberId()));

        Plan plan = planRepository.findById(request.getPlanId())
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found: " + request.getPlanId()));

        if (!plan.isActive()) {
            throw new BusinessException("Cannot assign an inactive plan");
        }

        // A member can only have one ACTIVE membership at a time
        if (membershipRepository.existsByMemberIdAndStatus(member.getId(), MembershipStatus.ACTIVE)) {
            throw new BusinessException(
                    "Member already has an active membership. Please renew or cancel it first.");
        }

        LocalDate startDate = request.getStartDate() != null ? request.getStartDate() : LocalDate.now();
        LocalDate endDate   = startDate.plusMonths(plan.getDurationMonths());

        Membership membership = Membership.builder()
                .member(member)
                .plan(plan)
                .startDate(startDate)
                .endDate(endDate)
                .status(MembershipStatus.ACTIVE)
                .pricePaid(plan.getPrice())
                .build();

        Membership saved = membershipRepository.save(membership);
        log.info("Membership assigned: memberID={}, planID={}, expires={}", member.getId(), plan.getId(), endDate);
        return MembershipResponse.from(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public MembershipResponse getMembershipById(Long id) {
        return MembershipResponse.from(findMembershipOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MembershipResponse> getMembershipsByMemberId(Long memberId) {
        if (!memberRepository.existsById(memberId)) {
            throw new ResourceNotFoundException("Member not found: " + memberId);
        }
        return membershipRepository.findByMemberId(memberId)
                .stream().map(MembershipResponse::from).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MembershipResponse> getAllActiveMemberships() {
        return membershipRepository.findByStatus(MembershipStatus.ACTIVE)
                .stream().map(MembershipResponse::from).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public MembershipResponse renewMembership(Long membershipId, Long newPlanId) {
        Membership existing = findMembershipOrThrow(membershipId);

        // Cancel the current membership
        existing.setStatus(MembershipStatus.CANCELLED);
        membershipRepository.save(existing);

        Plan newPlan = planRepository.findById(newPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found: " + newPlanId));

        if (!newPlan.isActive()) {
            throw new BusinessException("Cannot renew with an inactive plan");
        }

        // Start renewal from today
        LocalDate startDate = LocalDate.now();
        LocalDate endDate   = startDate.plusMonths(newPlan.getDurationMonths());

        Membership renewal = Membership.builder()
                .member(existing.getMember())
                .plan(newPlan)
                .startDate(startDate)
                .endDate(endDate)
                .status(MembershipStatus.ACTIVE)
                .pricePaid(newPlan.getPrice())
                .build();

        Membership saved = membershipRepository.save(renewal);
        log.info("Membership renewed: memberID={}, newMembershipID={}", existing.getMember().getId(), saved.getId());
        return MembershipResponse.from(saved);
    }

    @Override
    @Transactional
    public void cancelMembership(Long membershipId) {
        Membership membership = findMembershipOrThrow(membershipId);
        if (membership.getStatus() != MembershipStatus.ACTIVE) {
            throw new BusinessException("Only active memberships can be cancelled");
        }
        membership.setStatus(MembershipStatus.CANCELLED);
        membershipRepository.save(membership);
        log.info("Membership cancelled: ID {}", membershipId);
    }

    @Override
    @Transactional
    public void expireOverdueMemberships() {
        // Called by scheduler — marks all ACTIVE memberships whose end date has passed as EXPIRED
        List<Membership> overdue = membershipRepository
                .findByStatus(MembershipStatus.ACTIVE)
                .stream()
                .filter(m -> m.getEndDate().isBefore(LocalDate.now()))
                .collect(Collectors.toList());

        overdue.forEach(m -> m.setStatus(MembershipStatus.EXPIRED));
        membershipRepository.saveAll(overdue);

        if (!overdue.isEmpty()) {
            log.info("Auto-expired {} memberships", overdue.size());
        }
    }

    private Membership findMembershipOrThrow(Long id) {
        return membershipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membership not found with ID: " + id));
    }
}
