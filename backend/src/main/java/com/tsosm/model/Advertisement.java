package com.tsosm.model;

import com.tsosm.model.enums.AdPlacement;
import com.tsosm.model.enums.AdStatus;
import com.tsosm.model.enums.AdType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "advertisements")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Advertisement {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(name = "campaign_name", length = 255)
    private String campaignName;

    @Enumerated(EnumType.STRING)
    @Column(name = "ad_type", nullable = false, length = 50)
    @Builder.Default
    private AdType adType = AdType.SIDEBAR_BANNER;

    @Column(length = 500)
    private String headline;

    @Column(length = 500)
    private String subheadline;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "cta_text", length = 255)
    private String ctaText;

    @Column(name = "image_url", nullable = false, length = 500)
    private String imageUrl;

    @Column(name = "target_url", length = 500)
    private String targetUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private com.tsosm.model.enums.AdPosition position = com.tsosm.model.enums.AdPosition.SIDEBAR;

    @Column(length = 100)
    @Builder.Default
    private String placement = "SIDEBAR";

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private AdStatus status = AdStatus.ACTIVE;

    @Column(name = "sponsor_name", length = 255)
    private String sponsorName;

    @Column(name = "sponsor_logo", length = 500)
    private String sponsorLogo;

    @Column(name = "sponsor_website", length = 500)
    private String sponsorWebsite;

    @Column(name = "sponsor_notes", columnDefinition = "TEXT")
    private String sponsorNotes;

    @Column(name = "clicks_count")
    @Builder.Default
    private Long clicksCount = 0L;

    @Column(name = "impressions_count")
    @Builder.Default
    private Long impressionsCount = 0L;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist void onCreate() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate void onUpdate() { updatedAt = LocalDateTime.now(); }
}
