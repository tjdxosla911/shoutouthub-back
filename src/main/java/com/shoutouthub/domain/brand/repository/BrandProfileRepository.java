package com.shoutouthub.domain.brand.repository;

import com.shoutouthub.domain.brand.entity.BrandProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BrandProfileRepository extends JpaRepository<BrandProfile, Long> {

    Optional<BrandProfile> findByMemberId(Long memberId);

    boolean existsByMemberId(Long memberId);
}
