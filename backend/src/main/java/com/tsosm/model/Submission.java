package com.tsosm.model;

import com.tsosm.model.enums.StoryCategory;
import com.tsosm.model.enums.SubmissionStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "submissions")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Submission {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "story_id", unique = true, length = 20)
    private String storyId;

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(length = 100)
    private String country;

    @Column(length = 100)
    private String city;

    @Column(name = "age_range", length = 20)
    private String ageRange;

    @Column(name = "story_title", nullable = false, length = 500)
    private String storyTitle;

    @Column(name = "story_content", nullable = false, columnDefinition = "LONGTEXT")
    private String storyContent;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private StoryCategory category;

    @Column(name = "publish_preference", length = 20)
    @Builder.Default
    private String publishPreference = "full";

    @Column(name = "original_language", length = 10)
    @Builder.Default
    private String originalLanguage = "en";

    @Column(name = "photo_paths", columnDefinition = "JSON")
    private String photoPaths;

    @Column(name = "video_path", length = 500)
    private String videoPath;

    @Column(name = "consent_given")
    @Builder.Default
    private Boolean consentGiven = false;

    @Column(name = "allow_edits")
    @Builder.Default
    private Boolean allowEdits = true;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private SubmissionStatus status = SubmissionStatus.PENDING_REVIEW;

    @Column(name = "reviewer_notes", columnDefinition = "TEXT")
    private String reviewerNotes;

    @Column(name = "reviewed_by")
    private Long reviewedBy;

    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "deleted_by")
    private Long deletedBy;

    @PrePersist void onCreate() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate void onUpdate() { updatedAt = LocalDateTime.now(); }

    public boolean isDeleted() {
        return deletedAt != null;
    }
}
