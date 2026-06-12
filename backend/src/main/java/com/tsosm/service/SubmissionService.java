package com.tsosm.service;

import com.tsosm.dto.request.SubmissionRequest;
import com.tsosm.dto.response.PagedResponse;
import com.tsosm.dto.response.SubmissionResponse;
import com.tsosm.model.Story;
import com.tsosm.model.StoryImage;
import com.tsosm.model.Submission;
import com.tsosm.model.enums.StoryCategory;
import com.tsosm.model.enums.StoryStatus;
import com.tsosm.model.enums.SubmissionStatus;
import com.tsosm.repository.SubmissionRepository;
import com.tsosm.repository.StoryRepository;
import com.tsosm.util.SlugUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final StoryRepository storyRepository;
    private final StoryIdGenerator storyIdGenerator;
    private final FileStorageService fileStorageService;
    private final NotificationService notificationService;

    @Transactional
    public SubmissionResponse createSubmission(SubmissionRequest request, List<MultipartFile> images) {
        String storyId = storyIdGenerator.generateStoryId();
        StoryCategory category = StoryCategory.PERSONAL_STORY;
        try {
            if (request.getCategory() != null && !request.getCategory().isEmpty()) {
                category = StoryCategory.valueOf(request.getCategory().toUpperCase());
            }
        } catch (IllegalArgumentException e) {
            log.warn("Invalid category: {}, defaulting to PERSONAL_STORY", request.getCategory());
        }

        // Handle image uploads with metadata tracking
        List<Map<String, Object>> photoMetadata = new ArrayList<>();
        List<String> photoPaths = new ArrayList<>();
        if (images != null && !images.isEmpty()) {
            for (MultipartFile image : images) {
                if (!image.isEmpty()) {
                    Map<String, Object> meta = fileStorageService.storeFileWithMetadata(
                            image, "images", "submission", null, null);
                    photoPaths.add((String) meta.get("filePath"));
                    photoMetadata.add(meta);
                }
            }
        }

        Submission submission = Submission.builder()
                .storyId(storyId)
                .fullName(request.getFullName())
                .email(request.getEmail())
                .country(request.getCountry())
                .city(request.getCity())
                .ageRange(request.getAgeRange())
                .storyTitle(request.getStoryTitle())
                .storyContent(request.getStoryContent())
                .category(category)
                .publishPreference(request.getPublishPreference() != null ? request.getPublishPreference() : "full")
                .photoPaths(photoPaths.isEmpty() ? null : convertToJsonArray(photoPaths))
                .consentGiven(request.getConsentGiven())
                .allowEdits(request.getAllowEdits())
                .status(SubmissionStatus.PENDING_REVIEW)
                .build();

        submission = submissionRepository.save(submission);
        log.info("Submission created: {} by {}", storyId, request.getEmail());
        return mapToResponse(submission);
    }

    public PagedResponse<SubmissionResponse> getAllSubmissions(int page, int size, SubmissionStatus status, String search) {
        Page<Submission> submissionPage;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("createdAt").descending());

        if (status != null) {
            submissionPage = submissionRepository.findByStatusAndDeletedAtIsNull(status, pageRequest);
        } else {
            submissionPage = submissionRepository.findAllActive(pageRequest);
        }

        // Client-side search filtering
        List<SubmissionResponse> content = submissionPage.getContent().stream()
                .filter(s -> {
                    if (search == null || search.isEmpty()) return true;
                    String q = search.toLowerCase();
                    return (s.getStoryId() != null && s.getStoryId().toLowerCase().contains(q))
                            || (s.getStoryTitle() != null && s.getStoryTitle().toLowerCase().contains(q))
                            || (s.getFullName() != null && s.getFullName().toLowerCase().contains(q))
                            || (s.getCountry() != null && s.getCountry().toLowerCase().contains(q))
                            || (s.getEmail() != null && s.getEmail().toLowerCase().contains(q));
                })
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return PagedResponse.<SubmissionResponse>builder()
                .content(content)
                .page(submissionPage.getNumber())
                .size(submissionPage.getSize())
                .totalElements(submissionPage.getTotalElements())
                .totalPages(submissionPage.getTotalPages())
                .last(submissionPage.isLast())
                .first(submissionPage.isFirst())
                .build();
    }

    public SubmissionResponse getSubmissionByStoryId(String storyId) {
        Submission submission = submissionRepository.findByStoryId(storyId)
                .orElseThrow(() -> new RuntimeException("Submission not found: " + storyId));
        return mapToResponse(submission);
    }

    @Transactional
    public SubmissionResponse approveSubmission(Long id, Long reviewerId, String notes) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        submission.setStatus(SubmissionStatus.APPROVED);
        submission.setReviewedBy(reviewerId);
        submission.setReviewerNotes(notes);
        submission.setReviewedAt(LocalDateTime.now());
        submission = submissionRepository.save(submission);

        // Convert to Story entity (status = APPROVED, not PUBLISHED)
        // Check if story already exists from a prior partial approval
        if (submission.getStoryId() != null) {
            Story existing = storyRepository.findByStoryId(submission.getStoryId()).orElse(null);
            if (existing != null) {
                log.info("Story {} already exists for submission {}, skipping creation", existing.getId(), submission.getId());
                return mapToResponse(submission);
            }
        }
        Story story = convertToStory(submission, reviewerId);
        story = storyRepository.save(story);
        log.info("Submission {} approved and Story {} created", submission.getStoryId(), story.getId());

        // Send approval notification
        try {
            notificationService.sendApprovalNotification(
                    submission.getEmail(), submission.getFullName(),
                    submission.getStoryId(), submission.getStoryTitle());
        } catch (Exception e) {
            log.error("Failed to send approval notification: {}", e.getMessage());
        }

        return mapToResponse(submission);
    }

    @Transactional
    public SubmissionResponse rejectSubmission(Long id, Long reviewerId, String notes) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        submission.setStatus(SubmissionStatus.REJECTED);
        submission.setReviewedBy(reviewerId);
        submission.setReviewerNotes(notes);
        submission.setReviewedAt(LocalDateTime.now());
        submission = submissionRepository.save(submission);

        // Send rejection notification
        try {
            notificationService.sendRejectionNotification(
                    submission.getEmail(), submission.getFullName(),
                    submission.getStoryId(), submission.getStoryTitle(), notes);
        } catch (Exception e) {
            log.error("Failed to send rejection notification: {}", e.getMessage());
        }

        return mapToResponse(submission);
    }

    @Transactional
    public SubmissionResponse requestChanges(Long id, Long reviewerId, String notes) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        submission.setStatus(SubmissionStatus.NEEDS_REVISION);
        submission.setReviewedBy(reviewerId);
        submission.setReviewerNotes(notes);
        submission.setReviewedAt(LocalDateTime.now());
        submission = submissionRepository.save(submission);

        // Send revision request notification
        try {
            notificationService.sendRevisionRequestNotification(
                    submission.getEmail(), submission.getFullName(),
                    submission.getStoryId(), submission.getStoryTitle(), notes);
        } catch (Exception e) {
            log.error("Failed to send revision request notification: {}", e.getMessage());
        }

        return mapToResponse(submission);
    }

    @Transactional
    public SubmissionResponse archiveSubmission(Long id) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        submission.setStatus(SubmissionStatus.ARCHIVED);
        submission = submissionRepository.save(submission);
        return mapToResponse(submission);
    }

    @Transactional
    public SubmissionResponse restoreSubmission(Long id) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        submission.setStatus(SubmissionStatus.PENDING_REVIEW);
        submission.setDeletedAt(null);
        submission.setDeletedBy(null);
        submission = submissionRepository.save(submission);
        return mapToResponse(submission);
    }

    @Transactional
    public SubmissionResponse softDeleteSubmission(Long id, Long userId) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        submission.setDeletedAt(LocalDateTime.now());
        submission.setDeletedBy(userId);
        submission = submissionRepository.save(submission);
        return mapToResponse(submission);
    }

    @Transactional
    public void permanentDelete(Long id) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        // Delete associated files
        if (submission.getPhotoPaths() != null) {
            try {
                String[] paths = submission.getPhotoPaths()
                        .replace("[", "").replace("]", "").replace("\"", "").split(",");
                for (String p : paths) {
                    fileStorageService.deleteFileWithMetadata(p.trim());
                }
            } catch (Exception e) {
                log.warn("Could not delete submission files: {}", e.getMessage());
            }
        }
        submissionRepository.delete(submission);
    }

    @Transactional
    public Map<String, Object> bulkAction(Map<String, Object> body, Long reviewerId) {
        @SuppressWarnings("unchecked")
        List<Integer> ids = (List<Integer>) body.get("ids");
        String action = (String) body.get("action");
        String notes = (String) body.getOrDefault("notes", "");
        int success = 0, failed = 0;

        if (ids == null || ids.isEmpty()) throw new RuntimeException("No IDs provided");

        for (Integer id : ids) {
            try {
                switch (action) {
                    case "approve": approveSubmission(id.longValue(), reviewerId, notes); break;
                    case "reject": rejectSubmission(id.longValue(), reviewerId, notes); break;
                    case "archive": archiveSubmission(id.longValue()); break;
                    case "delete": permanentDelete(id.longValue()); break;
                    default: throw new RuntimeException("Unknown action: " + action);
                }
                success++;
            } catch (Exception e) { failed++; }
        }
        Map<String, Object> result = new HashMap<>();
        result.put("success", success); result.put("failed", failed); result.put("total", ids.size());
        return result;
    }

    public long countByStatus(SubmissionStatus status) {
        return submissionRepository.countByStatus(status);
    }

    // Convert submission to Story entity after approval
    private Story convertToStory(Submission sub, Long userId) {
        String slug = SlugUtil.toUniqueSlug(sub.getStoryTitle(),
                s -> storyRepository.findBySlug(s).isPresent());

        // Extract featured image from photoPaths (first image)
        String featuredImage = null;
        List<String> imagePaths = new ArrayList<>();
        if (sub.getPhotoPaths() != null && !sub.getPhotoPaths().isEmpty()) {
            try {
                String[] paths = sub.getPhotoPaths()
                        .replace("[", "").replace("]", "").replace("\"", "").split(",");
                for (String p : paths) {
                    String trimmed = p.trim();
                    if (!trimmed.isEmpty()) {
                        imagePaths.add(trimmed);
                    }
                }
                if (!imagePaths.isEmpty()) {
                    featuredImage = imagePaths.get(0);
                }
            } catch (Exception e) {
                log.warn("Could not parse photo paths: {}", e.getMessage());
            }
        }

        Story story = Story.builder()
                .storyId(sub.getStoryId())
                .title(sub.getStoryTitle())
                .slug(slug)
                .content(sub.getStoryContent())
                .excerpt(sub.getStoryContent().length() > 300
                        ? sub.getStoryContent().substring(0, 300) + "..."
                        : sub.getStoryContent())
                .featuredImage(featuredImage)
                .authorName("anonymous".equals(sub.getPublishPreference())
                        ? "Anonymous" : sub.getFullName())
                .authorCountry(sub.getCountry())
                .authorCity(sub.getCity())
                .authorAgeRange(sub.getAgeRange())
                .authorEmail(sub.getEmail())
                .publishAnonymously("anonymous".equals(sub.getPublishPreference()))
                .category(sub.getCategory() != null ? sub.getCategory() : StoryCategory.PERSONAL_STORY)
                .status(StoryStatus.APPROVED)
                .reviewerNotes(sub.getReviewerNotes())
                .build();

        // Add gallery images to story
        for (int i = 0; i < imagePaths.size(); i++) {
            StoryImage storyImage = StoryImage.builder()
                    .story(story)
                    .imageUrl(imagePaths.get(i))
                    .sortOrder(i)
                    .altText(sub.getStoryTitle() + " - Image " + (i + 1))
                    .build();
            story.getImages().add(storyImage);
        }

        return story;
    }

    private SubmissionResponse mapToResponse(Submission s) {
        return SubmissionResponse.builder()
                .id(s.getId())
                .storyId(s.getStoryId())
                .fullName(s.getFullName())
                .email(s.getEmail())
                .country(s.getCountry())
                .city(s.getCity())
                .ageRange(s.getAgeRange())
                .storyTitle(s.getStoryTitle())
                .storyContent(s.getStoryContent())
                .category(s.getCategory())
                .publishPreference(s.getPublishPreference())
                .photoPaths(s.getPhotoPaths())
                .videoPath(s.getVideoPath())
                .consentGiven(s.getConsentGiven())
                .allowEdits(s.getAllowEdits())
                .status(s.getStatus())
                .reviewerNotes(s.getReviewerNotes())
                .reviewedBy(s.getReviewedBy())
                .reviewedAt(s.getReviewedAt())
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .deletedAt(s.getDeletedAt())
                .build();
    }

    private String convertToJsonArray(List<String> paths) {
        return "[\"" + String.join("\",\"", paths) + "\"]";
    }
}
