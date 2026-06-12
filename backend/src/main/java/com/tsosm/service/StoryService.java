package com.tsosm.service;

import com.tsosm.dto.request.StoryRequest;
import com.tsosm.dto.response.PagedResponse;
import com.tsosm.dto.response.StoryResponse;
import com.tsosm.exception.BadRequestException;
import com.tsosm.exception.ResourceNotFoundException;
import com.tsosm.model.Story;
import com.tsosm.model.StoryImage;
import com.tsosm.model.StoryVersion;
import com.tsosm.model.User;
import com.tsosm.model.enums.StoryCategory;
import com.tsosm.model.enums.StoryStatus;
import com.tsosm.repository.StoryImageRepository;
import com.tsosm.repository.StoryRepository;
import com.tsosm.repository.StoryVersionRepository;
import com.tsosm.repository.UserRepository;
import com.tsosm.util.SlugUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class StoryService {

    private final StoryRepository storyRepository;
    private final StoryImageRepository storyImageRepository;
    private final UserRepository userRepository;
    private final StoryVersionRepository storyVersionRepository;
    private final NotificationService notificationService;
    private final FileStorageService fileStorageService;

    // ==================== Public Methods ====================

    @Transactional(readOnly = true)
    public PagedResponse<StoryResponse> getPublishedStories(int page, int size, String sortBy,
                                                              String category, String country, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        Page<Story> storyPage;

        if (search != null && !search.isEmpty()) {
            storyPage = storyRepository.searchPublished(search, pageable);
        } else if (category != null && !category.isEmpty()) {
            StoryCategory cat = StoryCategory.valueOf(category.toUpperCase());
            storyPage = storyRepository.findByStatusAndCategory(StoryStatus.PUBLISHED, cat, pageable);
        } else if (country != null && !country.isEmpty()) {
            storyPage = storyRepository.findByCountry(country, pageable);
        } else {
            storyPage = storyRepository.findByStatus(StoryStatus.PUBLISHED, pageable);
        }

        List<StoryResponse> stories = storyPage.getContent().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return PagedResponse.<StoryResponse>builder()
                .content(stories)
                .page(storyPage.getNumber())
                .size(storyPage.getSize())
                .totalElements(storyPage.getTotalElements())
                .totalPages(storyPage.getTotalPages())
                .last(storyPage.isLast())
                .first(storyPage.isFirst())
                .build();
    }

    @Transactional(readOnly = true)
    public StoryResponse getStoryBySlug(String slug) {
        Story story = storyRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "slug", slug));

        if (story.getStatus() != StoryStatus.PUBLISHED || story.isDeleted()) {
            throw new ResourceNotFoundException("Story", "slug", slug);
        }

        story.setViewsCount(story.getViewsCount() + 1);
        storyRepository.save(story);

        return mapToResponse(story);
    }

    @Transactional(readOnly = true)
    public StoryResponse getStoryById(Long id) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        return mapToResponse(story);
    }

    @Transactional(readOnly = true)
    public List<StoryResponse> getFeaturedStories() {
        return storyRepository.findByIsFeaturedAndStatus(true, StoryStatus.PUBLISHED)
                .stream().filter(s -> !s.isDeleted()).map(this::mapToResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<StoryResponse> getSuccessStories() {
        return storyRepository.findByIsSuccessStoryAndStatus(true, StoryStatus.PUBLISHED)
                .stream().filter(s -> !s.isDeleted()).map(this::mapToResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<StoryResponse> getPinnedStories() {
        return storyRepository.findByPinnedToHomepageAndStatus(true, StoryStatus.PUBLISHED)
                .stream().filter(s -> !s.isDeleted()).map(this::mapToResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Map<String, StoryResponse> getAdjacentStories(String slug) {
        Story current = storyRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "slug", slug));

        if (current.getStatus() != StoryStatus.PUBLISHED || current.isDeleted()) {
            throw new ResourceNotFoundException("Story", "slug", slug);
        }

        Map<String, StoryResponse> result = new HashMap<>();
        if (current.getPublishedAt() != null) {
            storyRepository.findPreviousStory(current.getPublishedAt())
                    .ifPresent(s -> result.put("previous", mapToResponse(s)));
            storyRepository.findNextStory(current.getPublishedAt())
                    .ifPresent(s -> result.put("next", mapToResponse(s)));
        }
        return result;
    }

    @Transactional(readOnly = true)
    public List<StoryResponse> getRelatedStoriesBySlug(String slug, int limit) {
        Story current = storyRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "slug", slug));

        if (current.getStatus() != StoryStatus.PUBLISHED || current.isDeleted()) {
            throw new ResourceNotFoundException("Story", "slug", slug);
        }

        return storyRepository.findRelatedByCategory(
                current.getCategory(), slug, PageRequest.of(0, limit))
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    // ==================== Admin Methods ====================

    @Transactional(readOnly = true)
    public PagedResponse<StoryResponse> getAllStories(int page, int size, String status, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Story> storyPage;

        StoryStatus statusEnum = null;
        if (status != null && !status.isEmpty() && !"TRASH".equals(status)) {
            try { statusEnum = StoryStatus.valueOf(status.toUpperCase()); } catch (IllegalArgumentException ignored) {}
        }

        if ("TRASH".equals(status)) {
            storyPage = storyRepository.findAllDeleted(pageable);
        } else if (search != null && !search.isEmpty()) {
            storyPage = storyRepository.searchAdmin(statusEnum, search, pageable);
        } else if (statusEnum != null) {
            storyPage = storyRepository.findByStatus(statusEnum, pageable);
        } else {
            storyPage = storyRepository.findAllActive(pageable);
        }

        return PagedResponse.<StoryResponse>builder()
                .content(storyPage.getContent().stream().map(this::mapToAdminResponse).collect(Collectors.toList()))
                .page(storyPage.getNumber())
                .size(storyPage.getSize())
                .totalElements(storyPage.getTotalElements())
                .totalPages(storyPage.getTotalPages())
                .last(storyPage.isLast())
                .first(storyPage.isFirst())
                .build();
    }

    @Transactional
    public StoryResponse createStory(StoryRequest request, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        String slug = SlugUtil.toUniqueSlug(request.getTitle(),
                s -> storyRepository.findBySlug(s).isPresent());

        // Auto-generate excerpt from content if empty
        String excerpt = request.getExcerpt();
        if (excerpt == null || excerpt.trim().isEmpty()) {
            excerpt = generateExcerpt(request.getContent());
        }

        // Determine publish mode and status
        String publishMode = request.getPublishMode() != null ? request.getPublishMode().toUpperCase() : "SUBMIT_FOR_REVIEW";
        StoryStatus status;
        LocalDateTime publishedAt = null;

        switch (publishMode) {
            case "PUBLISH_NOW":
                status = StoryStatus.PUBLISHED;
                publishedAt = LocalDateTime.now();
                break;
            case "DRAFT":
                status = StoryStatus.DRAFT;
                break;
            case "SUBMIT_FOR_REVIEW":
            default:
                status = StoryStatus.PENDING_REVIEW;
                break;
        }

        Story story = Story.builder()
                .title(request.getTitle())
                .slug(slug)
                .content(request.getContent())
                .excerpt(excerpt)
                .featuredImage(request.getFeaturedImage())
                .authorName(request.getAuthorName() != null ? request.getAuthorName() : user.getName())
                .authorCountry(request.getAuthorCountry())
                .authorCity(request.getAuthorCity())
                .authorAgeRange(request.getAuthorAgeRange())
                .authorEmail(request.getAuthorEmail())
                .publishAnonymously(request.getPublishAnonymously())
                .category(request.getCategory())
                .status(status)
                .isFeatured(request.getIsFeatured())
                .isSuccessStory(request.getIsSuccessStory())
                .pinnedToHomepage(request.getPinnedToHomepage())
                .reviewerNotes(request.getReviewerNotes())
                .publishedAt(publishedAt)
                .user(user)
                .build();

        story = storyRepository.save(story);

        // Handle gallery images from request
        if (request.getGalleryImages() != null && !request.getGalleryImages().isEmpty()) {
            for (int i = 0; i < request.getGalleryImages().size(); i++) {
                StoryImage img = StoryImage.builder()
                        .story(story)
                        .imageUrl(request.getGalleryImages().get(i))
                        .sortOrder(i)
                        .altText(request.getTitle() + " - Image " + (i + 1))
                        .build();
                story.getImages().add(img);
            }
            story = storyRepository.save(story);
        }

        saveVersion(story, userId);
        log.info("Story created: {} (mode={}, status={}, slug={})", story.getTitle(), publishMode, status, slug);
        return mapToAdminResponse(story);
    }

    @Transactional
    public StoryResponse updateStory(Long id, StoryRequest request) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));

        story.setTitle(request.getTitle());
        story.setContent(request.getContent());

        // Auto-generate excerpt if empty
        String excerpt = request.getExcerpt();
        if (excerpt == null || excerpt.trim().isEmpty()) {
            excerpt = generateExcerpt(request.getContent());
        }
        story.setExcerpt(excerpt);

        story.setFeaturedImage(request.getFeaturedImage());
        if (request.getAuthorName() != null) story.setAuthorName(request.getAuthorName());
        story.setAuthorCountry(request.getAuthorCountry());
        story.setAuthorCity(request.getAuthorCity());
        story.setAuthorAgeRange(request.getAuthorAgeRange());
        story.setAuthorEmail(request.getAuthorEmail());
        story.setPublishAnonymously(request.getPublishAnonymously());
        story.setCategory(request.getCategory());
        story.setIsFeatured(request.getIsFeatured());
        story.setIsSuccessStory(request.getIsSuccessStory());
        story.setPinnedToHomepage(request.getPinnedToHomepage());
        story.setReviewerNotes(request.getReviewerNotes());

        // Handle publish mode changes
        String publishMode = request.getPublishMode();
        if (publishMode != null) {
            switch (publishMode.toUpperCase()) {
                case "PUBLISH_NOW":
                    if (story.getStatus() != StoryStatus.PUBLISHED) {
                        story.setStatus(StoryStatus.PUBLISHED);
                        story.setPublishedAt(LocalDateTime.now());
                    }
                    break;
                case "DRAFT":
                    if (story.getStatus() == StoryStatus.PUBLISHED) {
                        // Don't unpublish published stories through draft
                    } else {
                        story.setStatus(StoryStatus.DRAFT);
                    }
                    break;
                case "SUBMIT_FOR_REVIEW":
                    if (story.getStatus() == StoryStatus.DRAFT) {
                        story.setStatus(StoryStatus.PENDING_REVIEW);
                    }
                    break;
            }
        }

        // Update gallery images if provided
        if (request.getGalleryImages() != null) {
            story.getImages().clear();
            for (int i = 0; i < request.getGalleryImages().size(); i++) {
                StoryImage img = StoryImage.builder()
                        .story(story)
                        .imageUrl(request.getGalleryImages().get(i))
                        .sortOrder(i)
                        .altText(request.getTitle() + " - Image " + (i + 1))
                        .build();
                story.getImages().add(img);
            }
        }

        story = storyRepository.save(story);
        saveVersion(story, null);
        log.info("Story updated: {} (status={})", story.getTitle(), story.getStatus());
        return mapToAdminResponse(story);
    }

    @Transactional
    public StoryResponse approveStory(Long id, Long reviewerId, String notes) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        story.setStatus(StoryStatus.APPROVED);
        story.setReviewerNotes(notes);
        story = storyRepository.save(story);
        log.info("Story {} approved by {}", id, reviewerId);
        return mapToAdminResponse(story);
    }

    @Transactional
    public StoryResponse rejectStory(Long id, Long reviewerId, String notes) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        story.setStatus(StoryStatus.REJECTED);
        story.setReviewerNotes(notes);
        story = storyRepository.save(story);
        log.info("Story {} rejected by {}", id, reviewerId);
        return mapToAdminResponse(story);
    }

    @Transactional
    public StoryResponse publishStory(Long id) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));

        // Allow publishing from DRAFT, PENDING_REVIEW, or APPROVED
        StoryStatus currentStatus = story.getStatus();
        if (currentStatus != StoryStatus.APPROVED
                && currentStatus != StoryStatus.DRAFT
                && currentStatus != StoryStatus.PENDING_REVIEW) {
            throw new BadRequestException("Cannot publish a story with status: " + currentStatus);
        }

        story.setStatus(StoryStatus.PUBLISHED);
        story.setPublishedAt(LocalDateTime.now());
        story = storyRepository.save(story);

        if (story.getAuthorEmail() != null) {
            try {
                String displayName = story.getPublishAnonymously() ? "Anonymous" : story.getAuthorName();
                notificationService.sendPublicationNotification(
                        story.getAuthorEmail(), displayName,
                        story.getStoryId(), story.getTitle(), story.getSlug());
            } catch (Exception e) {
                log.error("Failed to send publication notification: {}", e.getMessage());
            }
        }

        log.info("Story published: {} (ID: {})", story.getTitle(), story.getId());
        return mapToAdminResponse(story);
    }

    /**
     * Auto-generate an excerpt from story content (first 120-200 characters).
     */
    private String generateExcerpt(String content) {
        if (content == null || content.isBlank()) return "";
        // Strip HTML tags
        String plainText = content.replaceAll("<[^>]+>", " ").replaceAll("\\s+", " ").trim();
        // Take first 200 chars, break at last word boundary
        if (plainText.length() <= 200) return plainText;
        String truncated = plainText.substring(0, 200);
        int lastSpace = truncated.lastIndexOf(' ');
        if (lastSpace > 120) {
            truncated = truncated.substring(0, lastSpace);
        }
        return truncated + "...";
    }

    @Transactional
    public StoryResponse unpublishStory(Long id) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        story.setStatus(StoryStatus.APPROVED);
        story = storyRepository.save(story);
        return mapToAdminResponse(story);
    }

    @Transactional
    public StoryResponse toggleFeatured(Long id) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        story.setIsFeatured(!story.getIsFeatured());
        story = storyRepository.save(story);
        return mapToAdminResponse(story);
    }

    @Transactional
    public StoryResponse toggleSuccessStory(Long id) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        story.setIsSuccessStory(!story.getIsSuccessStory());
        story = storyRepository.save(story);
        return mapToAdminResponse(story);
    }

    @Transactional
    public StoryResponse togglePinToHomepage(Long id) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        story.setPinnedToHomepage(!story.getPinnedToHomepage());
        story = storyRepository.save(story);
        return mapToAdminResponse(story);
    }

    @Transactional
    public StoryResponse archiveStory(Long id) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        story.setStatus(StoryStatus.ARCHIVED);
        story = storyRepository.save(story);
        return mapToAdminResponse(story);
    }

    // ==================== Soft Delete ====================

    @Transactional
    public void softDeleteStory(Long id, Long userId) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        story.setDeletedAt(LocalDateTime.now());
        story.setDeletedBy(userId);
        storyRepository.save(story);
        log.info("Story {} soft-deleted by user {}", id, userId);
    }

    @Transactional
    public StoryResponse restoreStory(Long id) {
        Story story = storyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        if (!story.isDeleted()) {
            throw new BadRequestException("Story is not deleted");
        }
        story.setDeletedAt(null);
        story.setDeletedBy(null);
        story = storyRepository.save(story);
        log.info("Story {} restored from trash", id);
        return mapToAdminResponse(story);
    }

    @Transactional
    public void permanentDeleteStory(Long id) {
        Story story = storyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", id));
        // Delete associated files
        if (story.getFeaturedImage() != null) {
            fileStorageService.deleteFileWithMetadata(story.getFeaturedImage());
        }
        for (StoryImage img : story.getImages()) {
            fileStorageService.deleteFileWithMetadata(img.getImageUrl());
        }
        storyRepository.delete(story);
        log.info("Story {} permanently deleted", id);
    }

    /**
     * Scheduled task: permanently delete stories that have been in trash for 30+ days.
     * Runs daily at 3 AM.
     */
    @Scheduled(cron = "0 0 3 * * ?")
    @Transactional
    public void cleanupExpiredTrash() {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(30);
        int deleted = storyRepository.permanentDeleteOlderThan(cutoff);
        if (deleted > 0) {
            log.info("Scheduled cleanup: permanently deleted {} stories older than 30 days", deleted);
        }
    }

    // ==================== Bulk Actions ====================

    @Transactional
    public Map<String, Object> bulkAction(Map<String, Object> body, Long userId) {
        @SuppressWarnings("unchecked")
        List<Integer> rawIds = (List<Integer>) body.get("ids");
        String action = (String) body.get("action");
        String notes = (String) body.getOrDefault("notes", "");

        if (rawIds == null || rawIds.isEmpty()) throw new BadRequestException("No IDs provided");

        List<Long> ids = rawIds.stream().map(Integer::longValue).collect(Collectors.toList());
        int success = 0, failed = 0;

        switch (action) {
            case "approve":
                success = storyRepository.bulkUpdateStatus(ids, StoryStatus.APPROVED);
                break;
            case "reject":
                success = storyRepository.bulkUpdateStatus(ids, StoryStatus.REJECTED);
                break;
            case "archive":
                success = storyRepository.bulkUpdateStatus(ids, StoryStatus.ARCHIVED);
                break;
            case "feature":
                success = storyRepository.bulkSetFeatured(ids, true);
                break;
            case "unfeature":
                success = storyRepository.bulkSetFeatured(ids, false);
                break;
            case "delete":
                // Soft delete
                success = storyRepository.bulkSoftDelete(ids, userId);
                break;
            case "permanent-delete":
                for (Long id : ids) {
                    try { permanentDeleteStory(id); success++; } catch (Exception e) { failed++; }
                }
                break;
            default:
                throw new BadRequestException("Unknown action: " + action);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        result.put("failed", failed);
        result.put("total", ids.size());
        return result;
    }

    public long countByStatus(StoryStatus status) {
        return storyRepository.countActiveByStatus(status);
    }

    // ==================== Version History ====================

    private void saveVersion(Story story, Long modifiedBy) {
        int nextVersion = storyVersionRepository.findMaxVersionNumber(story.getId()) + 1;
        StoryVersion version = StoryVersion.builder()
                .storyId(story.getId())
                .versionNumber(nextVersion)
                .title(story.getTitle())
                .content(story.getContent())
                .excerpt(story.getExcerpt())
                .modifiedBy(modifiedBy)
                .build();
        storyVersionRepository.save(version);
    }

    public List<StoryVersion> getVersions(Long storyId) {
        return storyVersionRepository.findByStoryIdOrderByVersionNumberDesc(storyId);
    }

    @Transactional
    public StoryResponse restoreVersion(Long storyId, Long versionId) {
        Story story = storyRepository.findByIdAndDeletedAtIsNull(storyId)
                .orElseThrow(() -> new ResourceNotFoundException("Story", "id", storyId));
        StoryVersion version = storyVersionRepository.findById(versionId)
                .orElseThrow(() -> new ResourceNotFoundException("StoryVersion", "id", versionId));

        saveVersion(story, null);

        story.setTitle(version.getTitle());
        story.setContent(version.getContent());
        story.setExcerpt(version.getExcerpt());
        story = storyRepository.save(story);

        saveVersion(story, null);
        return mapToAdminResponse(story);
    }

    // ==================== Mapping Helpers ====================

    private StoryResponse mapToResponse(Story s) {
        return StoryResponse.builder()
                .id(s.getId())
                .storyId(s.getStoryId())
                .title(s.getTitle())
                .slug(s.getSlug())
                .content(s.getStatus() == StoryStatus.PUBLISHED ? s.getContent() : null)
                .excerpt(s.getExcerpt())
                .featuredImage(s.getFeaturedImage())
                .authorName(s.getAuthorName())
                .authorCountry(s.getAuthorCountry())
                .authorCity(s.getAuthorCity())
                .authorAgeRange(s.getAuthorAgeRange())
                .authorEmail(s.getPublishAnonymously() ? null : s.getAuthorEmail())
                .publishAnonymously(s.getPublishAnonymously())
                .category(s.getCategory())
                .status(s.getStatus())
                .isFeatured(s.getIsFeatured())
                .isSuccessStory(s.getIsSuccessStory())
                .pinnedToHomepage(s.getPinnedToHomepage())
                .reviewerNotes(s.getReviewerNotes())
                .viewsCount(s.getViewsCount())
                .images(s.getImages().stream().map(img -> StoryResponse.ImageResponse.builder()
                        .id(img.getId()).imageUrl(img.getImageUrl())
                        .altText(img.getAltText()).sortOrder(img.getSortOrder()).build())
                        .collect(Collectors.toList()))
                .publishedAt(s.getPublishedAt())
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .build();
    }

    private StoryResponse mapToAdminResponse(Story s) {
        return StoryResponse.builder()
                .id(s.getId())
                .storyId(s.getStoryId())
                .title(s.getTitle())
                .slug(s.getSlug())
                .content(s.getContent())
                .excerpt(s.getExcerpt())
                .featuredImage(s.getFeaturedImage())
                .authorName(s.getAuthorName())
                .authorCountry(s.getAuthorCountry())
                .authorCity(s.getAuthorCity())
                .authorAgeRange(s.getAuthorAgeRange())
                .authorEmail(s.getAuthorEmail())
                .publishAnonymously(s.getPublishAnonymously())
                .category(s.getCategory())
                .status(s.getStatus())
                .isFeatured(s.getIsFeatured())
                .isSuccessStory(s.getIsSuccessStory())
                .pinnedToHomepage(s.getPinnedToHomepage())
                .reviewerNotes(s.getReviewerNotes())
                .viewsCount(s.getViewsCount())
                .images(s.getImages().stream().map(img -> StoryResponse.ImageResponse.builder()
                        .id(img.getId()).imageUrl(img.getImageUrl())
                        .altText(img.getAltText()).sortOrder(img.getSortOrder()).build())
                        .collect(Collectors.toList()))
                .deletedAt(s.getDeletedAt())
                .publishedAt(s.getPublishedAt())
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .build();
    }
}
