package com.tsosm.util;

import com.tsosm.config.FileStorageConfig;
import com.tsosm.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class FileValidationUtil {

    private final FileStorageConfig fileStorageConfig;

    public void validateImage(MultipartFile file) {
        validateFileNotEmpty(file);
        String extension = getFileExtension(file);
        List<String> allowed = fileStorageConfig.getAllowedExtensions().getImages();
        if (!allowed.contains(extension.toLowerCase())) {
            throw new BadRequestException("Invalid image type. Allowed: " + String.join(", ", allowed));
        }
        if (file.getSize() > fileStorageConfig.getMaxImageSize()) {
            throw new BadRequestException("Image too large. Max size: " + 
                (fileStorageConfig.getMaxImageSize() / 1048576) + "MB");
        }
    }

    public void validateVideo(MultipartFile file) {
        validateFileNotEmpty(file);
        String extension = getFileExtension(file);
        List<String> allowed = fileStorageConfig.getAllowedExtensions().getVideos();
        if (!allowed.contains(extension.toLowerCase())) {
            throw new BadRequestException("Invalid video type. Allowed: " + String.join(", ", allowed));
        }
        if (file.getSize() > fileStorageConfig.getMaxVideoSize()) {
            throw new BadRequestException("Video too large. Max size: " + 
                (fileStorageConfig.getMaxVideoSize() / 1048576) + "MB");
        }
    }

    private void validateFileNotEmpty(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("File is empty");
        }
    }

    public static String getFileExtension(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !originalFilename.contains(".")) {
            return "";
        }
        return originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
    }
}
