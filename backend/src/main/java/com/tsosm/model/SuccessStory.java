package com.tsosm.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tsosm.model.enums.AchievementType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "success_stories")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class SuccessStory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "story_id", nullable = false, unique = true)
    @JsonIgnore
    private Story story;

    @Enumerated(EnumType.STRING)
    @Column(name = "achievement_type", nullable = false)
    private AchievementType achievementType;

    @Column(name = "achievement_summary", columnDefinition = "TEXT")
    private String achievementSummary;

    @Column(name = "before_situation", columnDefinition = "TEXT")
    private String beforeSituation;

    @Column(name = "after_situation", columnDefinition = "TEXT")
    private String afterSituation;

    @Column(name = "key_takeaways", columnDefinition = "TEXT")
    private String keyTakeaways;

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
}
