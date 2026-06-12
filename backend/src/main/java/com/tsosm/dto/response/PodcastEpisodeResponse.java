package com.tsosm.dto.response;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter
@Builder
@NoArgsConstructor @AllArgsConstructor
public class PodcastEpisodeResponse {
    private Long id;
    private String title;
    private String slug;
    private String description;
    private String youtubeVideoId;
    private String thumbnailUrl;
    private String duration;
    private Integer episodeNumber;
    private Integer seasonNumber;
    private String category;
    private Boolean isFeatured;
    private LocalDateTime publishedAt;
    private LocalDateTime createdAt;
}
