package com.shoutouthub.domain.application.entity;

import com.shoutouthub.domain.campaign.entity.Campaign;
import com.shoutouthub.domain.influencer.entity.InfluencerProfile;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "campaign_applications", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"campaign_id", "influencer_id"})
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CampaignApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "campaign_id", nullable = false)
    private Campaign campaign;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "influencer_id", nullable = false)
    private InfluencerProfile influencer;

    @Column(length = 1000)
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApplicationStatus status;

    private LocalDateTime appliedAt;

    private LocalDateTime processedAt;

    @Builder
    public CampaignApplication(Campaign campaign, InfluencerProfile influencer, String message) {
        this.campaign = campaign;
        this.influencer = influencer;
        this.message = message;
        this.status = ApplicationStatus.PENDING;
        this.appliedAt = LocalDateTime.now();
    }

    public void accept() {
        this.status = ApplicationStatus.ACCEPTED;
        this.processedAt = LocalDateTime.now();
    }

    public void reject() {
        this.status = ApplicationStatus.REJECTED;
        this.processedAt = LocalDateTime.now();
    }

    public boolean isPending() {
        return this.status == ApplicationStatus.PENDING;
    }
}
