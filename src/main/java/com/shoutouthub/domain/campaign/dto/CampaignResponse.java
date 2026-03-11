package com.shoutouthub.domain.campaign.dto;

import com.shoutouthub.domain.campaign.entity.Campaign;
import com.shoutouthub.domain.campaign.entity.CampaignStatus;
import com.shoutouthub.domain.category.dto.CategoryResponse;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class CampaignResponse {
    private Long id;
    private Long brandId;
    private String brandName;
    private String title;
    private String description;
    private String productInfo;
    private Integer recruitCount;
    private CampaignStatus status;
    private LocalDate recruitStartDate;
    private LocalDate recruitEndDate;
    private List<CategoryResponse> categories;
    private LocalDateTime createdAt;

    public static CampaignResponse from(Campaign campaign) {
        return CampaignResponse.builder()
                .id(campaign.getId())
                .brandId(campaign.getBrand().getId())
                .brandName(campaign.getBrand().getNickname())
                .title(campaign.getTitle())
                .description(campaign.getDescription())
                .productInfo(campaign.getProductInfo())
                .recruitCount(campaign.getRecruitCount())
                .status(campaign.getStatus())
                .recruitStartDate(campaign.getRecruitStartDate())
                .recruitEndDate(campaign.getRecruitEndDate())
                .categories(campaign.getCategories().stream()
                        .map(CategoryResponse::from)
                        .toList())
                .createdAt(campaign.getCreatedAt())
                .build();
    }
}
