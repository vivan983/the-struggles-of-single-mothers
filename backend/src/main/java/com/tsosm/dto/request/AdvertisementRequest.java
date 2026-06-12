package com.tsosm.dto.request;

import com.tsosm.model.enums.AdType;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class AdvertisementRequest {
    @NotBlank private String title;
    private String campaignName;
    private AdType adType = AdType.SIDEBAR_BANNER;
    private String headline;
    private String subheadline;
    private String description;
    private String ctaText;
    @NotBlank private String imageUrl;
    private String targetUrl;
    private String placement = "SIDEBAR";
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isActive = true;
    private String sponsorName;
    private String sponsorLogo;
    private String sponsorWebsite;
    private String sponsorNotes;
}
