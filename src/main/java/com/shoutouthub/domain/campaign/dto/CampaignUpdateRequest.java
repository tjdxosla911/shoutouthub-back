package com.shoutouthub.domain.campaign.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Getter
@NoArgsConstructor
public class CampaignUpdateRequest {

    private String title;
    private String description;
    private String productInfo;
    private Integer recruitCount;
    private LocalDate recruitStartDate;
    private LocalDate recruitEndDate;
    private List<Long> categoryIds;
}
