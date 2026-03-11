package com.shoutouthub.domain.influencer.repository;

import com.shoutouthub.domain.influencer.entity.InfluencerProfile;
import com.shoutouthub.domain.influencer.entity.Platform;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface InfluencerProfileRepository extends JpaRepository<InfluencerProfile, Long> {

    Optional<InfluencerProfile> findByMemberId(Long memberId);

    boolean existsByMemberId(Long memberId);

    @Query("SELECT ip FROM InfluencerProfile ip JOIN FETCH ip.member " +
            "LEFT JOIN ip.categories c " +
            "WHERE (:platform IS NULL OR ip.mainPlatform = :platform) " +
            "AND (:minFollowers IS NULL OR ip.followerCount >= :minFollowers) " +
            "AND (:categoryId IS NULL OR c.id = :categoryId)")
    Page<InfluencerProfile> findWithFilters(
            @Param("platform") Platform platform,
            @Param("minFollowers") Integer minFollowers,
            @Param("categoryId") Long categoryId,
            Pageable pageable
    );
}
