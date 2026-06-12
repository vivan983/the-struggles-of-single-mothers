package com.tsosm.dto.request;

import com.tsosm.model.enums.StoryCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class StoryRequest {
    @NotBlank @Size(max = 500)
    private String title;

    @NotBlank
    private String content;

    private String excerpt;
    private String featuredImage;

    @NotBlank(message = "Author name is required")
    private String authorName;
    private String authorCountry;
    private String authorCity;
    private String authorAgeRange;
    private String authorEmail;
    private Boolean publishAnonymously = false;
    private StoryCategory category = StoryCategory.PERSONAL_STORY;

    // Publishing mode: DRAFT, SUBMIT_FOR_REVIEW, PUBLISH_NOW
    private String publishMode = "SUBMIT_FOR_REVIEW";

    private Boolean isFeatured = false;
    private Boolean isSuccessStory = false;
    private Boolean pinnedToHomepage = false;
    private String reviewerNotes;
    private List<String> galleryImages;
}
