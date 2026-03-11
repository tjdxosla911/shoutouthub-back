package com.shoutouthub.domain.application.dto;

import com.shoutouthub.domain.application.entity.ApplicationStatus;
import com.shoutouthub.domain.application.entity.CampaignApplication;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ApplicationResponse {
    private Long id;
    private Long campaignId;
    private String campaignTitle;
    private Long influencerId;
    private String influencerNickname;
    private String influencerProfileImageUrl;
    private String message;
    private ApplicationStatus status;
    private LocalDateTime appliedAt;
    private LocalDateTime processedAt;

    public static ApplicationResponse from(CampaignApplication application) {
        return ApplicationResponse.builder()
                .id(application.getId())
                .campaignId(application.getCampaign().getId())
                .campaignTitle(application.getCampaign().getTitle())
                .influencerId(application.getInfluencer().getId())
                .influencerNickname(application.getInfluencer().getMember().getNickname())
                .influencerProfileImageUrl(application.getInfluencer().getMember().getProfileImageUrl())
                .message(application.getMessage())
                .status(application.getStatus())
                .appliedAt(application.getAppliedAt())
                .processedAt(application.getProcessedAt())
                .build();
    }
}
