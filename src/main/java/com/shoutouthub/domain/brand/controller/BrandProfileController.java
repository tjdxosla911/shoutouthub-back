package com.shoutouthub.domain.brand.controller;

import com.shoutouthub.domain.brand.dto.BrandProfileRequest;
import com.shoutouthub.domain.brand.dto.BrandProfileResponse;
import com.shoutouthub.domain.brand.service.BrandProfileService;
import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.global.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Brand", description = "브랜드 프로필 API")
@RestController
@RequestMapping("/api/brand/profile")
@RequiredArgsConstructor
public class BrandProfileController {

    private final BrandProfileService brandProfileService;

    @Operation(summary = "브랜드 프로필 조회")
    @PreAuthorize("hasRole('BRAND')")
    @GetMapping
    public ApiResponse<BrandProfileResponse> getProfile(@AuthenticationPrincipal Member member) {
        return ApiResponse.ok(brandProfileService.getProfile(member.getId()));
    }

    @Operation(summary = "브랜드 프로필 등록/수정")
    @PreAuthorize("hasRole('BRAND')")
    @PutMapping
    public ApiResponse<BrandProfileResponse> updateProfile(@AuthenticationPrincipal Member member,
                                                            @Valid @RequestBody BrandProfileRequest request) {
        return ApiResponse.ok(brandProfileService.createOrUpdateProfile(member.getId(), request));
    }
}
