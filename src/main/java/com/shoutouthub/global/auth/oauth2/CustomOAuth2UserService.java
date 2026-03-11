package com.shoutouthub.global.auth.oauth2;

import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.domain.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final MemberRepository memberRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        String userNameAttributeName = userRequest.getClientRegistration()
                .getProviderDetails().getUserInfoEndpoint().getUserNameAttributeName();

        OAuth2UserInfo userInfo = OAuth2UserInfo.of(registrationId, oAuth2User.getAttributes());

        Member member = memberRepository.findByProviderAndProviderId(
                userInfo.getProvider(), userInfo.getProviderId()
        ).orElseGet(() -> createMember(userInfo));

        member.updateProfile(userInfo.getNickname(), userInfo.getProfileImageUrl());
        memberRepository.save(member);

        Map<String, Object> attributes = Map.of(
                "id", member.getId(),
                "email", member.getEmail() != null ? member.getEmail() : "",
                "nickname", member.getNickname(),
                "provider", member.getProvider().name()
        );

        return new DefaultOAuth2User(
                Collections.emptyList(),
                attributes,
                "id"
        );
    }

    private Member createMember(OAuth2UserInfo userInfo) {
        log.info("Creating new member: provider={}, providerId={}",
                userInfo.getProvider(), userInfo.getProviderId());

        return Member.builder()
                .email(userInfo.getEmail())
                .nickname(userInfo.getNickname())
                .profileImageUrl(userInfo.getProfileImageUrl())
                .provider(userInfo.getProvider())
                .providerId(userInfo.getProviderId())
                .build();
    }
}
