package com.shoutouthub.domain.member.repository;

import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.domain.member.entity.OAuthProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    Optional<Member> findByProviderAndProviderId(OAuthProvider provider, String providerId);

    Optional<Member> findByEmail(String email);

    boolean existsByProviderAndProviderId(OAuthProvider provider, String providerId);
}
