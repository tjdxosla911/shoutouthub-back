package com.shoutouthub.domain.campaign.controller;

import com.shoutouthub.domain.campaign.dto.CampaignCreateRequest;
import com.shoutouthub.domain.campaign.dto.CampaignResponse;
import com.shoutouthub.domain.campaign.dto.CampaignUpdateRequest;
import com.shoutouthub.domain.campaign.entity.CampaignStatus;
import com.shoutouthub.domain.campaign.service.CampaignService;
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

@Tag(name = "Campaign", description = "캠페인 API")
@RestController
@RequestMapping("/api/campaigns")
@RequiredArgsConstructor
public class CampaignController {

    private final CampaignService campaignService;

    @Operation(summary = "캠페인 생성")
    @PreAuthorize("hasRole('BRAND')")
    @PostMapping
    public ApiResponse<CampaignResponse> createCampaign(@AuthenticationPrincipal Member member,
                                                         @Valid @RequestBody CampaignCreateRequest request) {
        return ApiResponse.ok(campaignService.createCampaign(member.getId(), request));
    }

    @Operation(summary = "캠페인 목록 조회 (필터/페이징)")
    @GetMapping
    public ApiResponse<PageResponse<CampaignResponse>> getCampaigns(
            @RequestParam(required = false) CampaignStatus status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return ApiResponse.ok(PageResponse.from(
                campaignService.getCampaigns(status, categoryId, keyword, pageable)));
    }

    @Operation(summary = "캠페인 상세 조회")
    @GetMapping("/{id}")
    public ApiResponse<CampaignResponse> getCampaign(@PathVariable Long id) {
        return ApiResponse.ok(campaignService.getCampaign(id));
    }

    @Operation(summary = "캠페인 수정")
    @PreAuthorize("hasRole('BRAND')")
    @PutMapping("/{id}")
    public ApiResponse<CampaignResponse> updateCampaign(@AuthenticationPrincipal Member member,
                                                         @PathVariable Long id,
                                                         @Valid @RequestBody CampaignUpdateRequest request) {
        return ApiResponse.ok(campaignService.updateCampaign(member.getId(), id, request));
    }

    @Operation(summary = "캠페인 모집 마감")
    @PreAuthorize("hasRole('BRAND')")
    @PatchMapping("/{id}/close")
    public ApiResponse<Void> closeCampaign(@AuthenticationPrincipal Member member,
                                            @PathVariable Long id) {
        campaignService.closeCampaign(member.getId(), id);
        return ApiResponse.ok();
    }
}
