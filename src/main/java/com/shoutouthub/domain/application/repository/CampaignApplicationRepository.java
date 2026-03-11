package com.shoutouthub.domain.application.repository;

import com.shoutouthub.domain.application.entity.CampaignApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CampaignApplicationRepository extends JpaRepository<CampaignApplication, Long> {

    boolean existsByCampaignIdAndInfluencerId(Long campaignId, Long influencerId);

    @Query("SELECT ca FROM CampaignApplication ca " +
            "JOIN FETCH ca.influencer ip " +
            "JOIN FETCH ip.member " +
            "WHERE ca.campaign.id = :campaignId")
    Page<CampaignApplication> findByCampaignId(@Param("campaignId") Long campaignId, Pageable pageable);

    @Query("SELECT ca FROM CampaignApplication ca " +
            "JOIN FETCH ca.campaign c " +
            "JOIN FETCH c.brand " +
            "WHERE ca.influencer.id = :influencerId")
    Page<CampaignApplication> findByInfluencerId(@Param("influencerId") Long influencerId, Pageable pageable);
}
