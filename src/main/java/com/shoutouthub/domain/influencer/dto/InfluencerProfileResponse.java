package com.shoutouthub.domain.influencer.dto;

import com.shoutouthub.domain.category.dto.CategoryResponse;
import com.shoutouthub.domain.influencer.entity.InfluencerProfile;
import com.shoutouthub.domain.influencer.entity.Platform;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class InfluencerProfileResponse {
    private Long id;
    private Long memberId;
    private String nickname;
    private String profileImageUrl;
    private String introduction;
    private Integer followerCount;
    private Platform mainPlatform;
    private String channelUrl;
    private List<CategoryResponse> categories;

    public static InfluencerProfileResponse from(InfluencerProfile profile) {
        return InfluencerProfileResponse.builder()
                .id(profile.getId())
                .memberId(profile.getMember().getId())
                .nickname(profile.getMember().getNickname())
                .profileImageUrl(profile.getMember().getProfileImageUrl())
                .introduction(profile.getIntroduction())
                .followerCount(profile.getFollowerCount())
                .mainPlatform(profile.getMainPlatform())
                .channelUrl(profile.getChannelUrl())
                .categories(profile.getCategories().stream()
                        .map(CategoryResponse::from)
                        .toList())
                .build();
    }
}
