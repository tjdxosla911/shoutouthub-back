package com.shoutouthub.domain.influencer.service;

import com.shoutouthub.domain.category.entity.Category;
import com.shoutouthub.domain.category.repository.CategoryRepository;
import com.shoutouthub.domain.influencer.dto.InfluencerProfileRequest;
import com.shoutouthub.domain.influencer.dto.InfluencerProfileResponse;
import com.shoutouthub.domain.influencer.entity.InfluencerProfile;
import com.shoutouthub.domain.influencer.entity.Platform;
import com.shoutouthub.domain.influencer.repository.InfluencerProfileRepository;
import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.domain.member.service.MemberService;
import com.shoutouthub.global.exception.BusinessException;
import com.shoutouthub.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InfluencerProfileService {

    private final InfluencerProfileRepository influencerProfileRepository;
    private final CategoryRepository categoryRepository;
    private final MemberService memberService;

    public InfluencerProfileResponse getProfile(Long memberId) {
        InfluencerProfile profile = influencerProfileRepository.findByMemberId(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.INFLUENCER_PROFILE_NOT_FOUND));
        return InfluencerProfileResponse.from(profile);
    }

    @Transactional
    public InfluencerProfileResponse createOrUpdateProfile(Long memberId, InfluencerProfileRequest request) {
        Member member = memberService.findMemberById(memberId);

        InfluencerProfile profile = influencerProfileRepository.findByMemberId(memberId)
                .map(existing -> {
                    existing.update(
                            request.getIntroduction(),
                            request.getFollowerCount(),
                            request.getMainPlatform(),
                            request.getChannelUrl()
                    );
                    return existing;
                })
                .orElseGet(() -> InfluencerProfile.builder()
                        .member(member)
                        .introduction(request.getIntroduction())
                        .followerCount(request.getFollowerCount())
                        .mainPlatform(request.getMainPlatform())
                        .channelUrl(request.getChannelUrl())
                        .build());

        if (request.getCategoryIds() != null && !request.getCategoryIds().isEmpty()) {
            List<Category> categories = categoryRepository.findAllByIdIn(request.getCategoryIds());
            profile.updateCategories(new HashSet<>(categories));
        }

        InfluencerProfile saved = influencerProfileRepository.save(profile);
        return InfluencerProfileResponse.from(saved);
    }

    public Page<InfluencerProfileResponse> getInfluencerList(Platform platform,
                                                              Integer minFollowers,
                                                              Long categoryId,
                                                              Pageable pageable) {
        return influencerProfileRepository.findWithFilters(platform, minFollowers, categoryId, pageable)
                .map(InfluencerProfileResponse::from);
    }

    public InfluencerProfile findByMemberId(Long memberId) {
        return influencerProfileRepository.findByMemberId(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.INFLUENCER_PROFILE_NOT_FOUND));
    }
}
