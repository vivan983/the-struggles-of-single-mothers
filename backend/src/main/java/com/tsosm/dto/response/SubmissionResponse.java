package com.tsosm.dto.response;

import com.tsosm.model.enums.StoryCategory;
import com.tsosm.model.enums.SubmissionStatus;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter
@Builder
@NoArgsConstructor @AllArgsConstructor
public class SubmissionResponse {
    private Long id;
    private String storyId;
    private String fullName;
    private String email;
    private String country;
    private String city;
    private String ageRange;
    private String storyTitle;
    private String storyContent;
    private StoryCategory category;
    private String publishPreference;
    private String photoPaths;
    private String videoPath;
    private Boolean consentGiven;
    private Boolean allowEdits;
    private SubmissionStatus status;
    private String reviewerNotes;
    private Long reviewedBy;
    private LocalDateTime reviewedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
}
