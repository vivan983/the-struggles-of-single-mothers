package com.tsosm.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tsosm.config.YouTubeProperties;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
@Slf4j
public class YouTubeApiService {

    private final YouTubeProperties props;
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    // In-memory cache
    private List<Map<String, Object>> cachedVideos = new ArrayList<>();
    private Map<String, Object> cachedChannelStats = new ConcurrentHashMap<>();
    private Map<String, Object> cachedLiveStream = null;
    private Instant videosLastFetched = Instant.EPOCH;
    private Instant statsLastFetched = Instant.EPOCH;
    private String resolvedChannelId = null;

    private static final String YT_API_BASE = "https://www.googleapis.com/youtube/v3";

    private boolean hasApiKey() {
        return props.getApiKey() != null && !props.getApiKey().isBlank();
    }

    @PostConstruct
    public void init() {
        resolvedChannelId = props.getChannelId().trim();
        if (resolvedChannelId == null || resolvedChannelId.isBlank()) {
            resolveChannelId();
        }
        if (resolvedChannelId != null && !resolvedChannelId.isBlank()) {
            if (hasApiKey()) {
                refreshAll();
            } else {
                log.info("No YouTube API key configured — using RSS feed (free, no auth required)");
                fetchVideosFromRss();
            }
        }
    }

    // ── Channel ID Resolution ──────────────────────────────────

    private void resolveChannelId() {
        try {
            String url = UriComponentsBuilder.fromHttpUrl(YT_API_BASE + "/channels")
                    .queryParam("part", "id")
                    .queryParam("forHandle", props.getChannelHandle())
                    .queryParam("key", props.getApiKey())
                    .toUriString();
            JsonNode root = restTemplate.getForObject(url, JsonNode.class);
            JsonNode items = root != null ? root.get("items") : null;
            if (items != null && items.isArray() && items.size() > 0) {
                resolvedChannelId = items.get(0).get("id").asText();
                log.info("Resolved channel handle @{} → ID: {}", props.getChannelHandle(), resolvedChannelId);
            } else {
                log.warn("Could not resolve channel handle @{}", props.getChannelHandle());
            }
        } catch (Exception e) {
            log.error("Failed to resolve channel ID: {}", e.getMessage());
        }
    }

    // ── Scheduled Refresh ──────────────────────────────────────

    @Scheduled(cron = "${youtube.sync-cron:0 */30 * * * *}")
    public void refreshAll() {
        if (resolvedChannelId == null || resolvedChannelId.isBlank()) return;
        try {
            if (hasApiKey()) {
                fetchAllVideos();
                fetchChannelStats();
                fetchLiveStream();
            } else {
                fetchVideosFromRss();
            }
            log.info("YouTube sync complete — {} videos cached", cachedVideos.size());
        } catch (Exception e) {
            log.error("YouTube sync failed: {}", e.getMessage());
        }
    }

    // ── RSS Feed Fallback (FREE — no API key required) ─────────

    /**
     * Fetches videos from the YouTube channel RSS feed.
     * No authentication or API key required. Free and unlimited.
     * Limitations: no view counts, no duration, no live stream detection.
     */
    public List<Map<String, Object>> fetchVideosFromRss() {
        List<Map<String, Object>> videos = new ArrayList<>();
        try {
            String rssUrl = "https://www.youtube.com/feeds/videos.xml?channel_id=" + resolvedChannelId;
            String xml = restTemplate.getForObject(rssUrl, String.class);
            if (xml == null) return cachedVideos.isEmpty() ? videos : cachedVideos;

            // Parse XML using simple string operations (no XML parser dependency needed)
            String[] entries = xml.split("<entry>");
            for (int i = 1; i < entries.length; i++) {
                String entry = entries[i];
                Map<String, Object> video = new LinkedHashMap<>();

                // Video ID from <yt:videoId>
                String videoId = extractTag(entry, "yt:videoId");
                if (videoId.isEmpty()) videoId = extractTag(entry, "videoId");
                video.put("id", videoId);
                video.put("youtubeVideoId", videoId);
                video.put("embedUrl", "https://www.youtube.com/embed/" + videoId);
                video.put("watchUrl", "https://www.youtube.com/watch?v=" + videoId);

                // Title
                video.put("title", unescapeXml(extractTag(entry, "title")));

                // Published date
                String published = extractTag(entry, "published");
                video.put("publishedAt", published);

                // Description from <media:description>
                String desc = extractTagContent(entry, "media:description");
                video.put("description", desc != null ? unescapeXml(desc) : "");

                // Thumbnail from <media:thumbnail>
                String thumbUrl = extractAttr(entry, "media:thumbnail", "url");
                video.put("thumbnailUrl", thumbUrl != null ? thumbUrl :
                        "https://img.youtube.com/vi/" + videoId + "/hqdefault.jpg");

                video.put("channelTitle", "The Struggles of Single Mothers");

                // RSS doesn't provide: viewCount, duration, likeCount, commentCount
                video.put("viewCount", 0L);
                video.put("likeCount", 0L);
                video.put("commentCount", 0L);
                video.put("duration", "");
                video.put("durationRaw", "");
                video.put("isLive", false);

                video.put("_source", "rss"); // Mark as RSS-sourced
                videos.add(video);
            }

            if (!videos.isEmpty()) {
                cachedVideos = videos;
                videosLastFetched = Instant.now();
                // Update basic stats from RSS
                cachedChannelStats.put("videoCount", (long) videos.size());
                cachedChannelStats.put("totalVideosFetched", (long) videos.size());
                cachedChannelStats.put("lastUpdated", LocalDateTime.now().toString());
                log.info("RSS feed: fetched {} videos (no API key required)", videos.size());
            }
        } catch (Exception e) {
            log.error("RSS feed fetch failed: {}", e.getMessage());
            if (!cachedVideos.isEmpty()) return cachedVideos;
        }
        return videos;
    }

    private String extractTag(String xml, String tag) {
        try {
            int start = xml.indexOf("<" + tag + ">");
            if (start == -1) start = xml.indexOf("<" + tag + " ");
            if (start == -1) return "";
            start = xml.indexOf(">", start) + 1;
            int end = xml.indexOf("</" + tag + ">", start);
            if (end == -1) return "";
            return xml.substring(start, end).trim();
        } catch (Exception e) { return ""; }
    }

    private String extractTagContent(String xml, String tag) {
        try {
            int start = xml.indexOf("<" + tag);
            if (start == -1) return null;
            start = xml.indexOf(">", start) + 1;
            int end = xml.indexOf("</" + tag + ">", start);
            if (end == -1) return null;
            return xml.substring(start, end).trim();
        } catch (Exception e) { return null; }
    }

    private String extractAttr(String xml, String tag, String attr) {
        try {
            int tagStart = xml.indexOf("<" + tag);
            if (tagStart == -1) return null;
            int attrStart = xml.indexOf(attr + "=\"", tagStart);
            if (attrStart == -1) attrStart = xml.indexOf(attr + "='", tagStart);
            if (attrStart == -1) return null;
            char quote = xml.charAt(attrStart + attr.length() + 1);
            int valStart = attrStart + attr.length() + 2;
            int valEnd = xml.indexOf(quote, valStart);
            return xml.substring(valStart, valEnd);
        } catch (Exception e) { return null; }
    }

    private String unescapeXml(String s) {
        if (s == null) return "";
        return s.replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">")
                .replace("&quot;", "\"").replace("&#39;", "'").replace("&apos;", "'");
    }

    // ── Fetch All Videos (YouTube Data API v3 — requires key) ──

    public List<Map<String, Object>> fetchAllVideos() {
        if (!hasApiKey()) return fetchVideosFromRss();

        if (isCacheFresh(videosLastFetched) && !cachedVideos.isEmpty()) {
            return cachedVideos;
        }
        List<Map<String, Object>> all = new ArrayList<>();
        String pageToken = null;
        try {
            do {
                UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(YT_API_BASE + "/search")
                        .queryParam("part", "snippet")
                        .queryParam("channelId", resolvedChannelId)
                        .queryParam("maxResults", props.getMaxResults())
                        .queryParam("order", "date")
                        .queryParam("type", "video")
                        .queryParam("key", props.getApiKey());
                if (pageToken != null) builder.queryParam("pageToken", pageToken);

                JsonNode root = restTemplate.getForObject(builder.toUriString(), JsonNode.class);
                if (root == null) break;
                JsonNode items = root.get("items");
                if (items == null || !items.isArray()) break;

                // Collect video IDs for details call
                List<String> videoIds = StreamSupport.stream(items.spliterator(), false)
                        .map(item -> item.get("id").get("videoId").asText())
                        .collect(Collectors.toList());

                if (!videoIds.isEmpty()) {
                    List<Map<String, Object>> details = fetchVideoDetails(videoIds);
                    all.addAll(details);
                }

                pageToken = root.has("nextPageToken") ? root.get("nextPageToken").asText() : null;
            } while (pageToken != null && all.size() < 500); // safety cap

            cachedVideos = all;
            videosLastFetched = Instant.now();
            log.info("Fetched {} videos from YouTube channel", all.size());
        } catch (Exception e) {
            log.error("Failed to fetch videos: {}", e.getMessage());
        }
        return all;
    }

    // ── Video Details (batch) ──────────────────────────────────

    private List<Map<String, Object>> fetchVideoDetails(List<String> videoIds) {
        List<Map<String, Object>> results = new ArrayList<>();
        if (videoIds.isEmpty()) return results;

        try {
            String ids = String.join(",", videoIds);
            String url = UriComponentsBuilder.fromHttpUrl(YT_API_BASE + "/videos")
                    .queryParam("part", "snippet,contentDetails,statistics,liveStreamingDetails")
                    .queryParam("id", ids)
                    .queryParam("maxResults", 50)
                    .queryParam("key", props.getApiKey())
                    .toUriString();
            JsonNode root = restTemplate.getForObject(url, JsonNode.class);
            if (root == null || !root.has("items")) return results;

            for (JsonNode item : root.get("items")) {
                Map<String, Object> video = new LinkedHashMap<>();
                video.put("id", item.get("id").asText());
                video.put("youtubeVideoId", item.get("id").asText());
                video.put("embedUrl", "https://www.youtube.com/embed/" + item.get("id").asText());
                video.put("watchUrl", "https://www.youtube.com/watch?v=" + item.get("id").asText());

                JsonNode snippet = item.get("snippet");
                video.put("title", snippet.get("title").asText());
                video.put("description", snippet.get("description").asText());
                video.put("publishedAt", snippet.get("publishedAt").asText());

                // Thumbnails — prefer maxres, fallback to high/medium/default
                JsonNode thumbs = snippet.get("thumbnails");
                video.put("thumbnailUrl", extractBestThumbnail(thumbs));

                video.put("channelTitle", snippet.get("channelTitle").asText());

                // Content details
                JsonNode cd = item.get("contentDetails");
                video.put("duration", cd != null ? parseDuration(cd.get("duration").asText()) : "");
                video.put("durationRaw", cd != null ? cd.get("duration").asText() : "");

                // Statistics
                JsonNode stats = item.get("statistics");
                video.put("viewCount", stats != null && stats.has("viewCount")
                        ? Long.parseLong(stats.get("viewCount").asText()) : 0L);
                video.put("likeCount", stats != null && stats.has("likeCount")
                        ? Long.parseLong(stats.get("likeCount").asText()) : 0L);
                video.put("commentCount", stats != null && stats.has("commentCount")
                        ? Long.parseLong(stats.get("commentCount").asText()) : 0L);

                // Live stream details
                JsonNode live = item.get("liveStreamingDetails");
                video.put("isLive", live != null && live.has("actualStartTime")
                        && !live.has("actualEndTime"));

                results.add(video);
            }
        } catch (Exception e) {
            log.error("Failed to fetch video details: {}", e.getMessage());
        }
        return results;
    }

    // ── Channel Statistics ─────────────────────────────────────

    public Map<String, Object> fetchChannelStats() {
        if (isCacheFresh(statsLastFetched) && !cachedChannelStats.isEmpty()) {
            return cachedChannelStats;
        }
        Map<String, Object> stats = new LinkedHashMap<>();
        try {
            String url = UriComponentsBuilder.fromHttpUrl(YT_API_BASE + "/channels")
                    .queryParam("part", "statistics,snippet,brandingSettings")
                    .queryParam("id", resolvedChannelId)
                    .queryParam("key", props.getApiKey())
                    .toUriString();
            JsonNode root = restTemplate.getForObject(url, JsonNode.class);
            JsonNode items = root != null ? root.get("items") : null;
            if (items != null && items.isArray() && items.size() > 0) {
                JsonNode channel = items.get(0);
                JsonNode stat = channel.get("statistics");
                stats.put("subscriberCount", stat.has("subscriberCount")
                        ? Long.parseLong(stat.get("subscriberCount").asText()) : 0L);
                stats.put("videoCount", stat.has("videoCount")
                        ? Long.parseLong(stat.get("videoCount").asText()) : 0L);
                stats.put("viewCount", stat.has("viewCount")
                        ? Long.parseLong(stat.get("viewCount").asText()) : 0L);
                stats.put("channelTitle", channel.get("snippet").get("title").asText());
                stats.put("thumbnailUrl", extractBestThumbnail(channel.get("snippet").get("thumbnails")));
                stats.put("customUrl", channel.get("snippet").has("customUrl")
                        ? channel.get("snippet").get("customUrl").asText() : "@" + props.getChannelHandle());
            }
            // Compute from video list as fallback
            if (!cachedVideos.isEmpty()) {
                stats.putIfAbsent("videoCount", (long) cachedVideos.size());
                long totalViews = cachedVideos.stream()
                        .mapToLong(v -> ((Number) v.getOrDefault("viewCount", 0L)).longValue()).sum();
                stats.putIfAbsent("viewCount", totalViews);
                stats.put("totalVideosFetched", (long) cachedVideos.size());
                stats.put("totalViewsFromVideos", totalViews);
            }
            stats.put("lastUpdated", LocalDateTime.now().toString());
            cachedChannelStats = stats;
            statsLastFetched = Instant.now();
        } catch (Exception e) {
            log.error("Failed to fetch channel stats: {}", e.getMessage());
        }
        return stats;
    }

    // ── Live Stream Detection ──────────────────────────────────

    public Map<String, Object> fetchLiveStream() {
        if (resolvedChannelId == null || resolvedChannelId.isBlank()) return null;
        try {
            String url = UriComponentsBuilder.fromHttpUrl(YT_API_BASE + "/search")
                    .queryParam("part", "snippet")
                    .queryParam("channelId", resolvedChannelId)
                    .queryParam("eventType", "live")
                    .queryParam("type", "video")
                    .queryParam("maxResults", 1)
                    .queryParam("key", props.getApiKey())
                    .toUriString();
            JsonNode root = restTemplate.getForObject(url, JsonNode.class);
            JsonNode items = root != null ? root.get("items") : null;
            if (items != null && items.isArray() && items.size() > 0) {
                JsonNode item = items.get(0);
                Map<String, Object> live = new LinkedHashMap<>();
                String liveVideoId = item.get("id").get("videoId").asText();
                live.put("youtubeVideoId", liveVideoId);
                live.put("embedUrl", "https://www.youtube.com/embed/" + liveVideoId + "?autoplay=1");
                live.put("watchUrl", "https://www.youtube.com/watch?v=" + liveVideoId);
                live.put("title", item.get("snippet").get("title").asText());
                live.put("description", item.get("snippet").get("description").asText());
                live.put("thumbnailUrl", extractBestThumbnail(item.get("snippet").get("thumbnails")));
                live.put("publishedAt", item.get("snippet").get("publishedAt").asText());
                live.put("isLive", true);
                cachedLiveStream = live;
                return live;
            }
        } catch (Exception e) {
            log.debug("No live stream active: {}", e.getMessage());
        }
        cachedLiveStream = null;
        return null;
    }

    // ── Public Accessors ───────────────────────────────────────

    public List<Map<String, Object>> getCachedVideos() {
        if (cachedVideos.isEmpty()) fetchAllVideos();
        return new ArrayList<>(cachedVideos);
    }

    public List<Map<String, Object>> searchVideos(String query, String category, int page, int size) {
        List<Map<String, Object>> source = getCachedVideos();
        return source.stream()
                .filter(v -> query == null || query.isBlank()
                        || v.get("title").toString().toLowerCase().contains(query.toLowerCase())
                        || v.get("description").toString().toLowerCase().contains(query.toLowerCase()))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    public long countVideos(String query, String category) {
        List<Map<String, Object>> source = getCachedVideos();
        if (query == null || query.isBlank()) return source.size();
        return source.stream()
                .filter(v -> v.get("title").toString().toLowerCase().contains(query.toLowerCase())
                        || v.get("description").toString().toLowerCase().contains(query.toLowerCase()))
                .count();
    }

    public Map<String, Object> getVideoById(String videoId) {
        return getCachedVideos().stream()
                .filter(v -> videoId.equals(v.get("youtubeVideoId")))
                .findFirst().orElse(null);
    }

    public Map<String, Object> getChannelStats() {
        if (cachedChannelStats.isEmpty()) fetchChannelStats();
        return new LinkedHashMap<>(cachedChannelStats);
    }

    public Map<String, Object> getLiveStream() {
        return cachedLiveStream;
    }

    public Map<String, Object> getFeaturedVideo() {
        List<Map<String, Object>> videos = getCachedVideos();
        return videos.isEmpty() ? null : videos.get(0);
    }

    public List<Map<String, Object>> getMostWatched(int limit) {
        return getCachedVideos().stream()
                .sorted((a, b) -> Long.compare(
                        ((Number) b.getOrDefault("viewCount", 0L)).longValue(),
                        ((Number) a.getOrDefault("viewCount", 0L)).longValue()))
                .limit(limit)
                .collect(Collectors.toList());
    }

    public Map<String, Object> getLatestVideo() {
        List<Map<String, Object>> videos = getCachedVideos();
        return videos.isEmpty() ? null : videos.get(0);
    }

    public String getResolvedChannelId() {
        return resolvedChannelId;
    }

    // ── Helpers ────────────────────────────────────────────────

    private boolean isCacheFresh(Instant lastFetch) {
        return Instant.now().minusSeconds(props.getCacheTtlMinutes() * 60L).isBefore(lastFetch);
    }

    private String extractBestThumbnail(JsonNode thumbs) {
        if (thumbs == null) return "";
        for (String key : List.of("maxres", "high", "medium", "default")) {
            if (thumbs.has(key) && thumbs.get(key).has("url")) {
                return thumbs.get(key).get("url").asText();
            }
        }
        return "";
    }

    /**
     * Converts ISO 8601 duration (PT#H#M#S) to human-readable format.
     */
    private String parseDuration(String iso) {
        if (iso == null || iso.isBlank()) return "";
        try {
            iso = iso.replace("PT", "");
            int hours = 0, minutes = 0, seconds = 0;
            if (iso.contains("H")) { hours = Integer.parseInt(iso.substring(0, iso.indexOf('H'))); iso = iso.substring(iso.indexOf('H') + 1); }
            if (iso.contains("M")) { minutes = Integer.parseInt(iso.substring(0, iso.indexOf('M'))); iso = iso.substring(iso.indexOf('M') + 1); }
            if (iso.contains("S")) { seconds = Integer.parseInt(iso.substring(0, iso.indexOf('S'))); }
            if (hours > 0) return String.format("%d:%02d:%02d", hours, minutes, seconds);
            return String.format("%d:%02d", minutes, seconds);
        } catch (Exception e) {
            return iso;
        }
    }
}
