package com.tsosm.dto.response;

import com.tsosm.model.enums.StoryCategory;
import com.tsosm.model.enums.StoryStatus;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter
@Builder
@NoArgsConstructor @AllArgsConstructor
public class StoryResponse {
    private Long id;
    private String storyId;
    private String title;
    private String slug;
    private String content;
    private String excerpt;
    private String featuredImage;
    private String authorName;
    private String authorCountry;
    private String authorCity;
    private String authorAgeRange;
    private String authorEmail;
    private Boolean publishAnonymously;
    private StoryCategory category;
    private StoryStatus status;
    private Boolean isFeatured;
    private Boolean isSuccessStory;
    private Boolean pinnedToHomepage;
    private String reviewerNotes;
    private String originalLanguage;
    private List<TranslationSummary> translations;
    private Long viewsCount;
    private List<ImageResponse> images;
    private List<VideoResponse> videos;
    private SuccessStorySummaryResponse successStory;
    private LocalDateTime publishedAt;
    private LocalDateTime deletedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Getter @Setter @Builder
    @NoArgsConstructor @AllArgsConstructor
    public static class TranslationSummary {
        private Long id;
        private String locale;
        private String title;
        private String slug;
        private Boolean isAutoTranslated;
    }

    @Getter @Setter @Builder
    @NoArgsConstructor @AllArgsConstructor
    public static class ImageResponse {
        private Long id;
        private String imageUrl;
        private String altText;
        private Integer sortOrder;
    }

    @Getter @Setter @Builder
    @NoArgsConstructor @AllArgsConstructor
    public static class VideoResponse {
        private Long id;
        private String videoUrl;
        private String thumbnailUrl;
        private String title;
    }
}
