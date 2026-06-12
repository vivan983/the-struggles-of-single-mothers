package com.tsosm.service;

import com.tsosm.dto.response.StoryResponse;
import com.tsosm.exception.ResourceNotFoundException;
import com.tsosm.model.Story;
import com.tsosm.model.StoryTranslation;
import com.tsosm.repository.StoryRepository;
import com.tsosm.repository.StoryTranslationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StoryTranslationService {

    private final StoryTranslationRepository storyTranslationRepository;
    private final StoryRepository storyRepository;
    private final StoryService storyService;

    /**
     * Get story content in the requested locale.
     * Falls back to the original story if no translation exists.
     */
    public StoryResponse getStoryInLocale(Long storyId, String locale) {
        // Try translation first
        var translation = storyTranslationRepository.findByStoryIdAndLocale(storyId, locale);
        if (translation.isPresent()) {
            return mapTranslationToResponse(translation.get());
        }
        // Fall back to original
        return storyService.getStoryById(storyId);
    }

    /**
     * Get story by slug in the requested locale.
     */
    public StoryResponse getStoryBySlugInLocale(String slug, String locale) {
        // Try translation slug first
        var translation = storyTranslationRepository.findByLocaleAndSlug(locale, slug);
        if (translation.isPresent()) {
            return mapTranslationToResponse(translation.get());
        }
        // Fall back to original slug
        return storyService.getStoryBySlug(slug);
    }

    public List<StoryTranslation> getTranslationsForStory(Long storyId) {
        return storyTranslationRepository.findByStoryId(storyId);
    }

    @Transactional
    public StoryTranslation saveStoryTranslation(Long storyId, String locale,
                                                   String title, String slug,
                                                   String content, String excerpt,
                                                   Long translatedBy) {
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", storyId));

        StoryTranslation translation = storyTranslationRepository
                .findByStoryIdAndLocale(storyId, locale)
                .orElse(StoryTranslation.builder()
                        .story(story)
                        .locale(locale)
                        .build());

        translation.setTitle(title);
        translation.setSlug(slug);
        translation.setContent(content);
        if (excerpt != null) translation.setExcerpt(excerpt);
        if (translatedBy != null) translation.setTranslatedBy(translatedBy);

        return storyTranslationRepository.save(translation);
    }

    @Transactional
    public void deleteStoryTranslation(Long storyId, String locale) {
        storyTranslationRepository.deleteByStoryIdAndLocale(storyId, locale);
        log.info("Deleted {} translation for story {}", locale, storyId);
    }

    private StoryResponse mapTranslationToResponse(StoryTranslation t) {
        Story story = t.getStory();
        return StoryResponse.builder()
                .id(story.getId())
                .storyId(story.getStoryId())
                .title(t.getTitle())
                .slug(t.getSlug())
                .content(t.getContent())
                .excerpt(t.getExcerpt() != null ? t.getExcerpt() : story.getExcerpt())
                .featuredImage(story.getFeaturedImage())
                .authorName(story.getAuthorName())
                .authorCountry(story.getAuthorCountry())
                .authorCity(story.getAuthorCity())
                .authorAgeRange(story.getAuthorAgeRange())
                .authorEmail(story.getPublishAnonymously() ? null : story.getAuthorEmail())
                .publishAnonymously(story.getPublishAnonymously())
                .category(story.getCategory())
                .status(story.getStatus())
                .isFeatured(story.getIsFeatured())
                .isSuccessStory(story.getIsSuccessStory())
                .pinnedToHomepage(story.getPinnedToHomepage())
                .reviewerNotes(story.getReviewerNotes())
                .viewsCount(story.getViewsCount())
                .originalLanguage(story.getOriginalLanguage())
                .publishedAt(story.getPublishedAt())
                .createdAt(story.getCreatedAt())
                .updatedAt(story.getUpdatedAt())
                .build();
    }
}
