package com.tsosm.model;

import com.tsosm.model.enums.StoryCategory;
import com.tsosm.model.enums.StoryStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "stories")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Story {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "story_id", unique = true, length = 20)
    private String storyId;

    @Column(nullable = false, length = 500)
    private String title;

    @Column(nullable = false, unique = true, length = 500)
    private String slug;

    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String content;

    @Column(columnDefinition = "TEXT")
    private String excerpt;

    @Column(name = "featured_image", length = 500)
    private String featuredImage;

    @Column(name = "author_name", nullable = false, length = 150)
    private String authorName;

    @Column(name = "author_country", length = 100)
    private String authorCountry;

    @Column(name = "author_city", length = 100)
    private String authorCity;

    @Column(name = "author_age_range", length = 20)
    private String authorAgeRange;

    @Column(name = "author_email", length = 255)
    private String authorEmail;

    @Column(name = "publish_anonymously")
    @Builder.Default
    private Boolean publishAnonymously = false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StoryCategory category = StoryCategory.PERSONAL_STORY;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StoryStatus status = StoryStatus.PENDING_REVIEW;

    @Column(name = "is_featured")
    @Builder.Default
    private Boolean isFeatured = false;

    @Column(name = "is_success_story")
    @Builder.Default
    private Boolean isSuccessStory = false;

    @Column(name = "pinned_to_homepage")
    @Builder.Default
    private Boolean pinnedToHomepage = false;

    @Column(name = "original_language", length = 10)
    @Builder.Default
    private String originalLanguage = "en";

    @Column(name = "reviewer_notes", columnDefinition = "TEXT")
    private String reviewerNotes;

    @Column(name = "views_count")
    @Builder.Default
    private Long viewsCount = 0L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "story", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<StoryImage> images = new ArrayList<>();

    @OneToMany(mappedBy = "story", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<StoryVideo> videos = new ArrayList<>();

    @OneToMany(mappedBy = "story", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<StoryTranslation> translations = new ArrayList<>();

    @OneToOne(mappedBy = "story", cascade = CascadeType.ALL, orphanRemoval = true)
    private SuccessStory successStory;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "deleted_by")
    private Long deletedBy;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public boolean isDeleted() {
        return deletedAt != null;
    }
}
