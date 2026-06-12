package com.tsosm.repository;

import com.tsosm.model.StoryTranslation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StoryTranslationRepository extends JpaRepository<StoryTranslation, Long> {
    Optional<StoryTranslation> findByStoryIdAndLocale(Long storyId, String locale);
    List<StoryTranslation> findByStoryId(Long storyId);
    Optional<StoryTranslation> findByLocaleAndSlug(String locale, String slug);
    List<StoryTranslation> findByLocale(String locale);
    void deleteByStoryIdAndLocale(Long storyId, String locale);
}
