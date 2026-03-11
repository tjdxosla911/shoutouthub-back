package com.shoutouthub.domain.application.service;

import com.shoutouthub.domain.application.dto.ApplicationCreateRequest;
import com.shoutouthub.domain.application.dto.ApplicationResponse;
import com.shoutouthub.domain.application.entity.CampaignApplication;
import com.shoutouthub.domain.application.repository.CampaignApplicationRepository;
import com.shoutouthub.domain.campaign.entity.Campaign;
import com.shoutouthub.domain.campaign.service.CampaignService;
import com.shoutouthub.domain.influencer.entity.InfluencerProfile;
import com.shoutouthub.domain.influencer.service.InfluencerProfileService;
import com.shoutouthub.global.exception.BusinessException;
import com.shoutouthub.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CampaignApplicationService {

    private final CampaignApplicationRepository applicationRepository;
    private final CampaignService campaignService;
    private final InfluencerProfileService influencerProfileService;

    @Transactional
    public ApplicationResponse apply(Long memberId, Long campaignId, ApplicationCreateRequest request) {
        Campaign campaign = campaignService.findCampaignById(campaignId);

        if (!campaign.isRecruiting()) {
            throw new BusinessException(ErrorCode.CAMPAIGN_NOT_RECRUITING);
        }

        InfluencerProfile influencer = influencerProfileService.findByMemberId(memberId);

        if (applicationRepository.existsByCampaignIdAndInfluencerId(campaignId, influencer.getId())) {
            throw new BusinessException(ErrorCode.ALREADY_APPLIED);
        }

        CampaignApplication application = CampaignApplication.builder()
                .campaign(campaign)
                .influencer(influencer)
                .message(request.getMessage())
                .build();

        CampaignApplication saved = applicationRepository.save(application);
        return ApplicationResponse.from(saved);
    }

    public Page<ApplicationResponse> getApplicationsByCampaign(Long memberId, Long campaignId, Pageable pageable) {
        Campaign campaign = campaignService.findCampaignById(campaignId);

        if (!campaign.isOwnedBy(memberId)) {
            throw new BusinessException(ErrorCode.CAMPAIGN_OWNER_MISMATCH);
        }

        return applicationRepository.findByCampaignId(campaignId, pageable)
                .map(ApplicationResponse::from);
    }

    public Page<ApplicationResponse> getMyApplications(Long memberId, Pageable pageable) {
        InfluencerProfile influencer = influencerProfileService.findByMemberId(memberId);
        return applicationRepository.findByInfluencerId(influencer.getId(), pageable)
                .map(ApplicationResponse::from);
    }

    @Transactional
    public ApplicationResponse acceptApplication(Long memberId, Long applicationId) {
        CampaignApplication application = findApplicationById(applicationId);
        validateCampaignOwnership(application, memberId);
        validatePendingStatus(application);

        application.accept();
        return ApplicationResponse.from(application);
    }

    @Transactional
    public ApplicationResponse rejectApplication(Long memberId, Long applicationId) {
        CampaignApplication application = findApplicationById(applicationId);
        validateCampaignOwnership(application, memberId);
        validatePendingStatus(application);

        application.reject();
        return ApplicationResponse.from(application);
    }

    private CampaignApplication findApplicationById(Long applicationId) {
        return applicationRepository.findById(applicationId)
                .orElseThrow(() -> new BusinessException(ErrorCode.APPLICATION_NOT_FOUND));
    }

    private void validateCampaignOwnership(CampaignApplication application, Long memberId) {
        if (!application.getCampaign().isOwnedBy(memberId)) {
            throw new BusinessException(ErrorCode.CAMPAIGN_OWNER_MISMATCH);
        }
    }

    private void validatePendingStatus(CampaignApplication application) {
        if (!application.isPending()) {
            throw new BusinessException(ErrorCode.APPLICATION_NOT_PENDING);
        }
    }
}
