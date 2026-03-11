package com.shoutouthub.domain.campaign.service;

import com.shoutouthub.domain.campaign.dto.CampaignCreateRequest;
import com.shoutouthub.domain.campaign.dto.CampaignResponse;
import com.shoutouthub.domain.campaign.dto.CampaignUpdateRequest;
import com.shoutouthub.domain.campaign.entity.Campaign;
import com.shoutouthub.domain.campaign.entity.CampaignStatus;
import com.shoutouthub.domain.campaign.repository.CampaignRepository;
import com.shoutouthub.domain.category.entity.Category;
import com.shoutouthub.domain.category.repository.CategoryRepository;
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

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CampaignService {

    private final CampaignRepository campaignRepository;
    private final CategoryRepository categoryRepository;
    private final MemberService memberService;

    @Transactional
    public CampaignResponse createCampaign(Long memberId, CampaignCreateRequest request) {
        Member member = memberService.findMemberById(memberId);

        Campaign campaign = Campaign.builder()
                .brand(member)
                .title(request.getTitle())
                .description(request.getDescription())
                .productInfo(request.getProductInfo())
                .recruitCount(request.getRecruitCount())
                .recruitStartDate(request.getRecruitStartDate())
                .recruitEndDate(request.getRecruitEndDate())
                .build();

        if (request.getCategoryIds() != null && !request.getCategoryIds().isEmpty()) {
            List<Category> categories = categoryRepository.findAllByIdIn(request.getCategoryIds());
            campaign.updateCategories(new HashSet<>(categories));
        }

        Campaign saved = campaignRepository.save(campaign);
        return CampaignResponse.from(saved);
    }

    public Page<CampaignResponse> getCampaigns(CampaignStatus status, Long categoryId,
                                                 String keyword, Pageable pageable) {
        return campaignRepository.findWithFilters(status, categoryId, keyword, pageable)
                .map(CampaignResponse::from);
    }

    public CampaignResponse getCampaign(Long campaignId) {
        Campaign campaign = findCampaignById(campaignId);
        return CampaignResponse.from(campaign);
    }

    @Transactional
    public CampaignResponse updateCampaign(Long memberId, Long campaignId, CampaignUpdateRequest request) {
        Campaign campaign = findCampaignById(campaignId);
        validateOwnership(campaign, memberId);

        campaign.update(
                request.getTitle(),
                request.getDescription(),
                request.getProductInfo(),
                request.getRecruitCount(),
                request.getRecruitStartDate(),
                request.getRecruitEndDate()
        );

        if (request.getCategoryIds() != null) {
            List<Category> categories = categoryRepository.findAllByIdIn(request.getCategoryIds());
            campaign.updateCategories(new HashSet<>(categories));
        }

        return CampaignResponse.from(campaign);
    }

    @Transactional
    public void closeCampaign(Long memberId, Long campaignId) {
        Campaign campaign = findCampaignById(campaignId);
        validateOwnership(campaign, memberId);

        if (!campaign.isRecruiting()) {
            throw new BusinessException(ErrorCode.CAMPAIGN_NOT_RECRUITING);
        }

        campaign.close();
    }

    public Campaign findCampaignById(Long campaignId) {
        return campaignRepository.findById(campaignId)
                .orElseThrow(() -> new BusinessException(ErrorCode.CAMPAIGN_NOT_FOUND));
    }

    private void validateOwnership(Campaign campaign, Long memberId) {
        if (!campaign.isOwnedBy(memberId)) {
            throw new BusinessException(ErrorCode.CAMPAIGN_OWNER_MISMATCH);
        }
    }
}
