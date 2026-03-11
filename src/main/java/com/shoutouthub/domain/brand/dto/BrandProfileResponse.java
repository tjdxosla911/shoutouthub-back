package com.shoutouthub.domain.brand.dto;

import com.shoutouthub.domain.brand.entity.BrandProfile;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BrandProfileResponse {
    private Long id;
    private Long memberId;
    private String companyName;
    private String businessNumber;
    private String description;
    private String websiteUrl;
    private String contactPhone;

    public static BrandProfileResponse from(BrandProfile profile) {
        return BrandProfileResponse.builder()
                .id(profile.getId())
                .memberId(profile.getMember().getId())
                .companyName(profile.getCompanyName())
                .businessNumber(profile.getBusinessNumber())
                .description(profile.getDescription())
                .websiteUrl(profile.getWebsiteUrl())
                .contactPhone(profile.getContactPhone())
                .build();
    }
}
