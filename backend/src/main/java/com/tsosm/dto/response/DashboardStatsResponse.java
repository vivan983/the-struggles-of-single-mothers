package com.tsosm.dto.response;

import lombok.*;
import java.util.Map;

@Getter @Setter
@Builder
@NoArgsConstructor @AllArgsConstructor
public class DashboardStatsResponse {
    private long totalStories;
    private long publishedStories;
    private long pendingReviewStories;
    private long needsRevisionStories;
    private long approvedStories;
    private long rejectedStories;
    private long archivedStories;
    private long featuredStories;
    private long successStories;
    private long pinnedStories;
    private long pendingSubmissions;
    private long needsRevisionSubmissions;
    private long approvedSubmissions;
    private long totalPodcastEpisodes;
    private long unreadMessages;
    private long activeNewsletterSubscribers;
    private long activeAdvertisements;
    private long unreadNotifications;
}
