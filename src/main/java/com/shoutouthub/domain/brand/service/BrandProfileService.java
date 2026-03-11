package com.shoutouthub.domain.brand.service;

import com.shoutouthub.domain.brand.dto.BrandProfileRequest;
import com.shoutouthub.domain.brand.dto.BrandProfileResponse;
import com.shoutouthub.domain.brand.entity.BrandProfile;
import com.shoutouthub.domain.brand.repository.BrandProfileRepository;
import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.domain.member.service.MemberService;
import com.shoutouthub.global.exception.BusinessException;
import com.shoutouthub.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BrandProfileService {

    private final BrandProfileRepository brandProfileRepository;
    private final MemberService memberService;

    public BrandProfileResponse getProfile(Long memberId) {
        BrandProfile profile = brandProfileRepository.findByMemberId(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.BRAND_PROFILE_NOT_FOUND));
        return BrandProfileResponse.from(profile);
    }

    @Transactional
    public BrandProfileResponse createOrUpdateProfile(Long memberId, BrandProfileRequest request) {
        Member member = memberService.findMemberById(memberId);

        BrandProfile profile = brandProfileRepository.findByMemberId(memberId)
                .map(existing -> {
                    existing.update(
                            request.getCompanyName(),
                            request.getBusinessNumber(),
                            request.getDescription(),
                            request.getWebsiteUrl(),
                            request.getContactPhone()
                    );
                    return existing;
                })
                .orElseGet(() -> BrandProfile.builder()
                        .member(member)
                        .companyName(request.getCompanyName())
                        .businessNumber(request.getBusinessNumber())
                        .description(request.getDescription())
                        .websiteUrl(request.getWebsiteUrl())
                        .contactPhone(request.getContactPhone())
                        .build());

        BrandProfile saved = brandProfileRepository.save(profile);
        return BrandProfileResponse.from(saved);
    }

    public BrandProfile findByMemberId(Long memberId) {
        return brandProfileRepository.findByMemberId(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.BRAND_PROFILE_NOT_FOUND));
    }
}
