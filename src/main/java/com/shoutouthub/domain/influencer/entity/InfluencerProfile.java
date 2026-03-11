package com.shoutouthub.domain.influencer.entity;

import com.shoutouthub.domain.category.entity.Category;
import com.shoutouthub.domain.member.entity.Member;
import com.shoutouthub.global.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "influencer_profiles")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class InfluencerProfile extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false, unique = true)
    private Member member;

    @Column(length = 1000)
    private String introduction;

    private Integer followerCount;

    @Enumerated(EnumType.STRING)
    private Platform mainPlatform;

    private String channelUrl;

    @ManyToMany
    @JoinTable(
            name = "influencer_categories",
            joinColumns = @JoinColumn(name = "influencer_profile_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories = new HashSet<>();

    @Builder
    public InfluencerProfile(Member member, String introduction, Integer followerCount,
                              Platform mainPlatform, String channelUrl) {
        this.member = member;
        this.introduction = introduction;
        this.followerCount = followerCount;
        this.mainPlatform = mainPlatform;
        this.channelUrl = channelUrl;
    }

    public void update(String introduction, Integer followerCount,
                       Platform mainPlatform, String channelUrl) {
        if (introduction != null) this.introduction = introduction;
        if (followerCount != null) this.followerCount = followerCount;
        if (mainPlatform != null) this.mainPlatform = mainPlatform;
        if (channelUrl != null) this.channelUrl = channelUrl;
    }

    public void updateCategories(Set<Category> categories) {
        this.categories.clear();
        this.categories.addAll(categories);
    }
}
