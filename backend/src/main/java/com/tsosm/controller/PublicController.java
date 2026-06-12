package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.dto.response.PagedResponse;
import com.tsosm.dto.response.PodcastEpisodeResponse;
import com.tsosm.dto.response.StoryResponse;
import com.tsosm.service.PodcastService;
import com.tsosm.service.StoryService;
import com.tsosm.service.YouTubeApiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
@Tag(name = "Public", description = "Public-facing endpoints")
public class PublicController {

    private final StoryService storyService;
    private final PodcastService podcastService;
    private final YouTubeApiService youTubeApiService;

    // ── Stories ────────────────────────────────────────────────

    @GetMapping("/stories")
    @Operation(summary = "Get published stories")
    public ResponseEntity<PagedResponse<StoryResponse>> getStories(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(defaultValue = "publishedAt") String sortBy,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(storyService.getPublishedStories(page, size, sortBy, category, country, search));
    }

    @GetMapping("/stories/featured")
    @Operation(summary = "Get featured stories")
    public ResponseEntity<List<StoryResponse>> getFeaturedStories() {
        return ResponseEntity.ok(storyService.getFeaturedStories());
    }

    @GetMapping("/stories/{slug}")
    @Operation(summary = "Get story by slug")
    public ResponseEntity<StoryResponse> getStoryBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(storyService.getStoryBySlug(slug));
    }

    @GetMapping("/stories/{slug}/adjacent")
    @Operation(summary = "Get previous and next stories for navigation")
    public ResponseEntity<Map<String, StoryResponse>> getAdjacentStories(@PathVariable String slug) {
        return ResponseEntity.ok(storyService.getAdjacentStories(slug));
    }

    @GetMapping("/stories/{slug}/related")
    @Operation(summary = "Get related stories by category")
    public ResponseEntity<List<StoryResponse>> getRelatedStoriesBySlug(
            @PathVariable String slug,
            @RequestParam(defaultValue = "6") int limit) {
        return ResponseEntity.ok(storyService.getRelatedStoriesBySlug(slug, limit));
    }

    @GetMapping("/success-stories")
    @Operation(summary = "Get success stories")
    public ResponseEntity<List<StoryResponse>> getSuccessStories() {
        return ResponseEntity.ok(storyService.getSuccessStories());
    }

    // ── Podcasts (DB-backed) ──────────────────────────────────

    @GetMapping("/podcasts")
    @Operation(summary = "Get podcast episodes")
    public ResponseEntity<PagedResponse<PodcastEpisodeResponse>> getPodcasts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(required = false) String category) {
        return ResponseEntity.ok(podcastService.getEpisodes(page, size, category));
    }

    @GetMapping("/podcasts/featured")
    @Operation(summary = "Get featured podcast episode")
    public ResponseEntity<PodcastEpisodeResponse> getFeaturedPodcast() {
        return ResponseEntity.ok(podcastService.getFeaturedEpisode());
    }

    @GetMapping("/podcasts/{slug}")
    @Operation(summary = "Get podcast episode by slug")
    public ResponseEntity<PodcastEpisodeResponse> getPodcastBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(podcastService.getEpisodeBySlug(slug));
    }

    // ── YouTube Integration (dynamic, cached) ─────────────────

    @GetMapping("/youtube/videos")
    @Operation(summary = "Get all YouTube videos with search/filter")
    public ResponseEntity<Map<String, Object>> getYouTubeVideos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category) {
        List<Map<String, Object>> videos = youTubeApiService.searchVideos(search, category, page, size);
        long total = youTubeApiService.countVideos(search, category);
        return ResponseEntity.ok(Map.of(
                "content", videos,
                "page", page,
                "size", size,
                "totalElements", total,
                "totalPages", (int) Math.ceil((double) total / size)
        ));
    }

    @GetMapping("/youtube/videos/featured")
    @Operation(summary = "Get featured/latest YouTube video")
    public ResponseEntity<Map<String, Object>> getYouTubeFeatured() {
        Map<String, Object> video = youTubeApiService.getFeaturedVideo();
        return video != null ? ResponseEntity.ok(video) : ResponseEntity.notFound().build();
    }

    @GetMapping("/youtube/videos/latest")
    @Operation(summary = "Get latest YouTube video")
    public ResponseEntity<Map<String, Object>> getYouTubeLatest() {
        Map<String, Object> video = youTubeApiService.getLatestVideo();
        return video != null ? ResponseEntity.ok(video) : ResponseEntity.notFound().build();
    }

    @GetMapping("/youtube/videos/most-watched")
    @Operation(summary = "Get most watched YouTube videos")
    public ResponseEntity<List<Map<String, Object>>> getYouTubeMostWatched(
            @RequestParam(defaultValue = "3") int limit) {
        return ResponseEntity.ok(youTubeApiService.getMostWatched(limit));
    }

    @GetMapping("/youtube/videos/{videoId}")
    @Operation(summary = "Get single YouTube video details")
    public ResponseEntity<Map<String, Object>> getYouTubeVideo(@PathVariable String videoId) {
        Map<String, Object> video = youTubeApiService.getVideoById(videoId);
        return video != null ? ResponseEntity.ok(video) : ResponseEntity.notFound().build();
    }

    @GetMapping("/youtube/live")
    @Operation(summary = "Get active YouTube live stream")
    public ResponseEntity<Map<String, Object>> getYouTubeLive() {
        Map<String, Object> live = youTubeApiService.getLiveStream();
        return live != null ? ResponseEntity.ok(live) : ResponseEntity.noContent().build();
    }

    @GetMapping("/youtube/stats")
    @Operation(summary = "Get YouTube channel statistics")
    public ResponseEntity<Map<String, Object>> getYouTubeStats() {
        return ResponseEntity.ok(youTubeApiService.getChannelStats());
    }

    @GetMapping("/youtube/channel-id")
    @Operation(summary = "Get resolved YouTube channel ID")
    public ResponseEntity<Map<String, String>> getYouTubeChannelId() {
        return ResponseEntity.ok(Map.of("channelId", youTubeApiService.getResolvedChannelId()));
    }
}
