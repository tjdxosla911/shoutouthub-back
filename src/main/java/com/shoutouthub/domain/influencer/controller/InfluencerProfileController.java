package com.shoutouthub.domain.influencer.controller;

import com.shoutouthub.domain.influencer.dto.InfluencerProfileRequest;
import com.shoutouthub.domain.influencer.dto.InfluencerProfileResponse;
import com.shoutouthub.domain.influencer.entity.Platform;
import com.shoutouthub.domain.influencer.service.InfluencerProfileService;
import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.global.common.ApiResponse;
import com.shoutouthub.global.common.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Influencer", description = "인플루언서 API")
@RestController
@RequiredArgsConstructor
public class InfluencerProfileController {

    private final InfluencerProfileService influencerProfileService;

    @Operation(summary = "인플루언서 프로필 조회")
    @PreAuthorize("hasRole('INFLUENCER')")
    @GetMapping("/api/influencer/profile")
    public ApiResponse<InfluencerProfileResponse> getProfile(@AuthenticationPrincipal Member member) {
        return ApiResponse.ok(influencerProfileService.getProfile(member.getId()));
    }

    @Operation(summary = "인플루언서 프로필 등록/수정")
    @PreAuthorize("hasRole('INFLUENCER')")
    @PutMapping("/api/influencer/profile")
    public ApiResponse<InfluencerProfileResponse> updateProfile(@AuthenticationPrincipal Member member,
                                                                 @Valid @RequestBody InfluencerProfileRequest request) {
        return ApiResponse.ok(influencerProfileService.createOrUpdateProfile(member.getId(), request));
    }

    @Operation(summary = "인플루언서 목록 조회 (필터)")
    @GetMapping("/api/influencers")
    public ApiResponse<PageResponse<InfluencerProfileResponse>> getInfluencers(
            @RequestParam(required = false) Platform platform,
            @RequestParam(required = false) Integer minFollowers,
            @RequestParam(required = false) Long categoryId,
            @PageableDefault(size = 20, sort = "followerCount", direction = Sort.Direction.DESC) Pageable pageable) {
        return ApiResponse.ok(PageResponse.from(
                influencerProfileService.getInfluencerList(platform, minFollowers, categoryId, pageable)));
    }
}
