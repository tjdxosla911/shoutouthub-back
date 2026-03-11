package com.shoutouthub.domain.campaign.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Getter
@NoArgsConstructor
public class CampaignCreateRequest {

    @NotBlank(message = "캠페인 제목을 입력해주세요.")
    private String title;

    private String description;
    private String productInfo;
    private Integer recruitCount;
    private LocalDate recruitStartDate;
    private LocalDate recruitEndDate;
    private List<Long> categoryIds;
}
