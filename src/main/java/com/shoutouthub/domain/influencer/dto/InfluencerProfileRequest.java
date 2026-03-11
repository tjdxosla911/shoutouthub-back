package com.shoutouthub.domain.influencer.dto;

import com.shoutouthub.domain.influencer.entity.Platform;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class InfluencerProfileRequest {

    @NotBlank(message = "자기소개를 입력해주세요.")
    private String introduction;

    private Integer followerCount;
    private Platform mainPlatform;
    private String channelUrl;
    private List<Long> categoryIds;
}
