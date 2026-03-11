package com.shoutouthub.domain.campaign.entity;

import com.shoutouthub.domain.category.entity.Category;
import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.global.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "campaigns")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Campaign extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", nullable = false)
    private Member brand;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(length = 1000)
    private String productInfo;

    private Integer recruitCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CampaignStatus status;

    private LocalDate recruitStartDate;

    private LocalDate recruitEndDate;

    @ManyToMany
    @JoinTable(
            name = "campaign_categories",
            joinColumns = @JoinColumn(name = "campaign_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories = new HashSet<>();

    @Builder
    public Campaign(Member brand, String title, String description, String productInfo,
                    Integer recruitCount, LocalDate recruitStartDate, LocalDate recruitEndDate) {
        this.brand = brand;
        this.title = title;
        this.description = description;
        this.productInfo = productInfo;
        this.recruitCount = recruitCount;
        this.recruitStartDate = recruitStartDate;
        this.recruitEndDate = recruitEndDate;
        this.status = CampaignStatus.RECRUITING;
    }

    public void update(String title, String description, String productInfo,
                       Integer recruitCount, LocalDate recruitStartDate, LocalDate recruitEndDate) {
        if (title != null) this.title = title;
        if (description != null) this.description = description;
        if (productInfo != null) this.productInfo = productInfo;
        if (recruitCount != null) this.recruitCount = recruitCount;
        if (recruitStartDate != null) this.recruitStartDate = recruitStartDate;
        if (recruitEndDate != null) this.recruitEndDate = recruitEndDate;
    }

    public void updateCategories(Set<Category> categories) {
        this.categories.clear();
        this.categories.addAll(categories);
    }

    public void close() {
        this.status = CampaignStatus.CLOSED;
    }

    public void complete() {
        this.status = CampaignStatus.COMPLETED;
    }

    public boolean isOwnedBy(Long memberId) {
        return this.brand.getId().equals(memberId);
    }

    public boolean isRecruiting() {
        return this.status == CampaignStatus.RECRUITING;
    }
}
