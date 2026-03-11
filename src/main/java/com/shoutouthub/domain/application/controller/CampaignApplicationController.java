package com.shoutouthub.domain.application.controller;

import com.shoutouthub.domain.application.dto.ApplicationCreateRequest;
import com.shoutouthub.domain.application.dto.ApplicationResponse;
import com.shoutouthub.domain.application.service.CampaignApplicationService;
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

@Tag(name = "Application", description = "캠페인 신청/매칭 API")
@RestController
@RequiredArgsConstructor
public class CampaignApplicationController {

    private final CampaignApplicationService applicationService;

    @Operation(summary = "캠페인 신청 (인플루언서)")
    @PreAuthorize("hasRole('INFLUENCER')")
    @PostMapping("/api/campaigns/{campaignId}/applications")
    public ApiResponse<ApplicationResponse> apply(@AuthenticationPrincipal Member member,
                                                   @PathVariable Long campaignId,
                                                   @Valid @RequestBody ApplicationCreateRequest request) {
        return ApiResponse.ok(applicationService.apply(member.getId(), campaignId, request));
    }

    @Operation(summary = "캠페인 신청 목록 조회 (브랜드)")
    @PreAuthorize("hasRole('BRAND')")
    @GetMapping("/api/campaigns/{campaignId}/applications")
    public ApiResponse<PageResponse<ApplicationResponse>> getApplicationsByCampaign(
            @AuthenticationPrincipal Member member,
            @PathVariable Long campaignId,
            @PageableDefault(size = 20, sort = "appliedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return ApiResponse.ok(PageResponse.from(
                applicationService.getApplicationsByCampaign(member.getId(), campaignId, pageable)));
    }

    @Operation(summary = "내 신청 목록 조회 (인플루언서)")
    @PreAuthorize("hasRole('INFLUENCER')")
    @GetMapping("/api/influencer/applications")
    public ApiResponse<PageResponse<ApplicationResponse>> getMyApplications(
            @AuthenticationPrincipal Member member,
            @PageableDefault(size = 20, sort = "appliedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return ApiResponse.ok(PageResponse.from(
                applicationService.getMyApplications(member.getId(), pageable)));
    }

    @Operation(summary = "신청 수락 (브랜드)")
    @PreAuthorize("hasRole('BRAND')")
    @PatchMapping("/api/applications/{applicationId}/accept")
    public ApiResponse<ApplicationResponse> acceptApplication(@AuthenticationPrincipal Member member,
                                                               @PathVariable Long applicationId) {
        return ApiResponse.ok(applicationService.acceptApplication(member.getId(), applicationId));
    }

    @Operation(summary = "신청 거절 (브랜드)")
    @PreAuthorize("hasRole('BRAND')")
    @PatchMapping("/api/applications/{applicationId}/reject")
    public ApiResponse<ApplicationResponse> rejectApplication(@AuthenticationPrincipal Member member,
                                                               @PathVariable Long applicationId) {
        return ApiResponse.ok(applicationService.rejectApplication(member.getId(), applicationId));
    }
}
