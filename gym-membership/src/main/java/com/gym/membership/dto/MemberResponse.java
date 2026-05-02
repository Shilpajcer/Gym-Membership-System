package com.gym.membership.dto;

import com.gym.membership.entity.Member;
import com.gym.membership.entity.Member.Gender;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MemberResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private LocalDate dateOfBirth;
    private Gender gender;
    private LocalDate joinedDate;

    // Static factory method — converts entity to DTO cleanly
    public static MemberResponse from(Member member) {
        return MemberResponse.builder()
                .id(member.getId())
                .fullName(member.getFullName())
                .email(member.getEmail())
                .phone(member.getPhone())
                .dateOfBirth(member.getDateOfBirth())
                .gender(member.getGender())
                .joinedDate(member.getJoinedDate())
                .build();
    }
}
