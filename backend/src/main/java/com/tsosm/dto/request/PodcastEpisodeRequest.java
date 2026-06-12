package com.tsosm.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class PodcastEpisodeRequest {
    @NotBlank @Size(max = 500)
    private String title;

    @NotBlank
    private String youtubeVideoId;

    private String description;
    private String duration;
    private Integer episodeNumber;
    private Integer seasonNumber = 1;
    private String category;
    private Boolean isFeatured = false;
}
