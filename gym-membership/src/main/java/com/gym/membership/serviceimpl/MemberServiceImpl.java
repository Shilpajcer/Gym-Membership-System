package com.gym.membership.serviceimpl;

import com.gym.membership.dto.MemberRequest;
import com.gym.membership.dto.MemberResponse;
import com.gym.membership.entity.Member;
import com.gym.membership.exception.BusinessException;
import com.gym.membership.exception.ResourceNotFoundException;
import com.gym.membership.repository.MemberRepository;
import com.gym.membership.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    @Override
    @Transactional
    public MemberResponse createMember(MemberRequest request) {
        log.info("Creating member with email: {}", request.getEmail());

        if (memberRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already registered: " + request.getEmail());
        }
        if (memberRepository.existsByPhone(request.getPhone())) {
            throw new BusinessException("Phone number already registered: " + request.getPhone());
        }

        Member member = Member.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .build();

        Member saved = memberRepository.save(member);
        log.info("Member created with ID: {}", saved.getId());
        return MemberResponse.from(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public MemberResponse getMemberById(Long id) {
        Member member = findMemberOrThrow(id);
        return MemberResponse.from(member);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MemberResponse> getAllMembers() {
        return memberRepository.findAll()
                .stream()
                .map(MemberResponse::from)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public MemberResponse updateMember(Long id, MemberRequest request) {
        Member member = findMemberOrThrow(id);

        // Check duplicate email only if it belongs to a DIFFERENT member
        memberRepository.findByEmail(request.getEmail()).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new BusinessException("Email already used by another member");
            }
        });

        member.setFullName(request.getFullName());
        member.setEmail(request.getEmail());
        member.setPhone(request.getPhone());
        member.setDateOfBirth(request.getDateOfBirth());
        member.setGender(request.getGender());

        return MemberResponse.from(memberRepository.save(member));
    }

    @Override
    @Transactional
    public void deleteMember(Long id) {
        Member member = findMemberOrThrow(id);
        memberRepository.delete(member);
        log.info("Member deleted: ID {}", id);
    }

    // ── Helper ──────────────────────────────────────────────────────────────
    private Member findMemberOrThrow(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with ID: " + id));
    }
}
