package com.tsosm.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter @Setter
@Component
@ConfigurationProperties(prefix = "youtube")
public class YouTubeProperties {
    /** YouTube Data API v3 key from Google Cloud Console */
    private String apiKey = "";

    /** YouTube channel ID (resolved from handle @THESTRUGGLESOFSINGLESMOTHERS) */
    private String channelId = "";

    /** Channel handle (e.g. THESTRUGGLESOFSINGLESMOTHERS without @) */
    private String channelHandle = "THESTRUGGLESOFSINGLESMOTHERS";

    /** Max results per API page (1–50) */
    private int maxResults = 50;

    /** Cache TTL in minutes for video list */
    private int cacheTtlMinutes = 15;

    /** Sync interval in minutes (cron) */
    private String syncCron = "0 */30 * * * *";
}
