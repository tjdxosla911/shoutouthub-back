package com.shoutouthub.domain.member.dto;

import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.domain.member.entity.MemberRole;
import com.shoutouthub.domain.member.entity.OAuthProvider;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MemberResponse {
    private Long id;
    private String email;
    private String nickname;
    private String profileImageUrl;
    private OAuthProvider provider;
    private MemberRole role;

    public static MemberResponse from(Member member) {
        return MemberResponse.builder()
                .id(member.getId())
                .email(member.getEmail())
                .nickname(member.getNickname())
                .profileImageUrl(member.getProfileImageUrl())
                .provider(member.getProvider())
                .role(member.getRole())
                .build();
    }
}
