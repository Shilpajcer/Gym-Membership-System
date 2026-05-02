package com.gym.membership.service;

import com.gym.membership.dto.MemberRequest;
import com.gym.membership.dto.MemberResponse;

import java.util.List;

public interface MemberService {

    MemberResponse createMember(MemberRequest request);

    MemberResponse getMemberById(Long id);

    List<MemberResponse> getAllMembers();

    MemberResponse updateMember(Long id, MemberRequest request);

    void deleteMember(Long id);
}
