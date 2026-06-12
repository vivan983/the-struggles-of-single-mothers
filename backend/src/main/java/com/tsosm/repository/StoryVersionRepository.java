package com.tsosm.repository;

import com.tsosm.model.StoryVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StoryVersionRepository extends JpaRepository<StoryVersion, Long> {
    List<StoryVersion> findByStoryIdOrderByVersionNumberDesc(Long storyId);

    @Query("SELECT COALESCE(MAX(sv.versionNumber), 0) FROM StoryVersion sv WHERE sv.storyId = :storyId")
    int findMaxVersionNumber(@Param("storyId") Long storyId);

    Optional<StoryVersion> findByStoryIdAndVersionNumber(Long storyId, Integer versionNumber);
}
