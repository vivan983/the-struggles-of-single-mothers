package com.tsosm.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "story_versions")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class StoryVersion {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "story_id", nullable = false)
    private Long storyId;

    @Column(name = "version_number", nullable = false)
    private Integer versionNumber;

    @Column(nullable = false, length = 500)
    private String title;

    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String content;

    @Column(columnDefinition = "TEXT")
    private String excerpt;

    @Column(name = "modified_by")
    private Long modifiedBy;

    @Column(name = "modified_at", updatable = false)
    private LocalDateTime modifiedAt;

    @PrePersist void onCreate() { modifiedAt = LocalDateTime.now(); }
}
