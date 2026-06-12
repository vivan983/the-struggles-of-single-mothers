package com.tsosm.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "app.file")
@Getter @Setter
public class FileStorageConfig {
    private String uploadDir = "./uploads";
    private String storageType = "local";
    private AllowedExtensions allowedExtensions = new AllowedExtensions();
    private long maxImageSize = 10485760;
    private long maxVideoSize = 52428800;

    @Getter @Setter
    public static class AllowedExtensions {
        private List<String> images = List.of("jpg", "jpeg", "png", "gif", "webp", "svg");
        private List<String> videos = List.of("mp4", "webm", "ogg");
        private List<String> documents = List.of("pdf", "doc", "docx");
    }
}
