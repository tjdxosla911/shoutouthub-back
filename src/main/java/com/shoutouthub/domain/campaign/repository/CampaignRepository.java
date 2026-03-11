package com.shoutouthub.domain.campaign.repository;

import com.shoutouthub.domain.campaign.entity.Campaign;
import com.shoutouthub.domain.campaign.entity.CampaignStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CampaignRepository extends JpaRepository<Campaign, Long> {

    @Query("SELECT c FROM Campaign c JOIN FETCH c.brand " +
            "LEFT JOIN c.categories cat " +
            "WHERE (:status IS NULL OR c.status = :status) " +
            "AND (:categoryId IS NULL OR cat.id = :categoryId) " +
            "AND (:keyword IS NULL OR c.title LIKE %:keyword% OR c.description LIKE %:keyword%)")
    Page<Campaign> findWithFilters(
            @Param("status") CampaignStatus status,
            @Param("categoryId") Long categoryId,
            @Param("keyword") String keyword,
            Pageable pageable
    );

    Page<Campaign> findByBrandId(Long brandId, Pageable pageable);
}
