package com.tsosm.service;

import com.tsosm.model.enums.StoryStatus;
import com.tsosm.model.enums.SubmissionStatus;
import com.tsosm.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final StoryRepository storyRepository;
    private final SubmissionRepository submissionRepository;
    private final PodcastEpisodeRepository podcastRepository;
    private final ContactMessageRepository contactRepository;
    private final NewsletterSubscriberRepository newsletterRepository;
    private final AdvertisementRepository advertisementRepository;
    private final StoryNotificationRepository notificationRepository;

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        // Story counts by status
        stats.put("totalStories", storyRepository.count());
        stats.put("pendingReviewStories", storyRepository.countByStatus(StoryStatus.PENDING_REVIEW));
        stats.put("needsRevisionStories", storyRepository.countByStatus(StoryStatus.NEEDS_REVISION));
        stats.put("approvedStories", storyRepository.countByStatus(StoryStatus.APPROVED));
        stats.put("publishedStories", storyRepository.countByStatus(StoryStatus.PUBLISHED));
        stats.put("rejectedStories", storyRepository.countByStatus(StoryStatus.REJECTED));
        stats.put("archivedStories", storyRepository.countByStatus(StoryStatus.ARCHIVED));

        // Featured, success, pinned
        stats.put("featuredStories", storyRepository.countByIsFeaturedAndStatus(true, StoryStatus.PUBLISHED));
        stats.put("successStories", storyRepository.countByIsSuccessStoryAndStatus(true, StoryStatus.PUBLISHED));

        // Submission counts by status
        stats.put("pendingSubmissions", submissionRepository.countByStatus(SubmissionStatus.PENDING_REVIEW));
        stats.put("needsRevisionSubmissions", submissionRepository.countByStatus(SubmissionStatus.NEEDS_REVISION));
        stats.put("approvedSubmissions", submissionRepository.countByStatus(SubmissionStatus.APPROVED));
        stats.put("publishedSubmissions", submissionRepository.countByStatus(SubmissionStatus.PUBLISHED));
        stats.put("rejectedSubmissions", submissionRepository.countByStatus(SubmissionStatus.REJECTED));

        // Other counts
        stats.put("totalPodcastEpisodes", podcastRepository.count());
        stats.put("unreadMessages", contactRepository.countByIsReadFalse());
        stats.put("activeNewsletterSubscribers", newsletterRepository.countByIsActiveTrue());
        stats.put("activeAdvertisements", advertisementRepository.findByIsActiveTrue().size());
        stats.put("unreadNotifications", notificationRepository.countByIsReadFalse());

        return stats;
    }
}
