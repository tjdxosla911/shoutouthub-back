package com.shoutouthub.domain.brand.entity;

import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.global.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "brand_profiles")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BrandProfile extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false, unique = true)
    private Member member;

    @Column(nullable = false)
    private String companyName;

    private String businessNumber;

    @Column(length = 1000)
    private String description;

    private String websiteUrl;

    private String contactPhone;

    @Builder
    public BrandProfile(Member member, String companyName, String businessNumber,
                         String description, String websiteUrl, String contactPhone) {
        this.member = member;
        this.companyName = companyName;
        this.businessNumber = businessNumber;
        this.description = description;
        this.websiteUrl = websiteUrl;
        this.contactPhone = contactPhone;
    }

    public void update(String companyName, String businessNumber, String description,
                       String websiteUrl, String contactPhone) {
        if (companyName != null) this.companyName = companyName;
        if (businessNumber != null) this.businessNumber = businessNumber;
        if (description != null) this.description = description;
        if (websiteUrl != null) this.websiteUrl = websiteUrl;
        if (contactPhone != null) this.contactPhone = contactPhone;
    }
}
