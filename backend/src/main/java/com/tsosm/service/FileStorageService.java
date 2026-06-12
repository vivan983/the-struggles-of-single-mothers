package com.tsosm.service;

import com.tsosm.config.FileStorageConfig;
import com.tsosm.exception.FileStorageException;
import com.tsosm.model.ImageInfo;
import com.tsosm.repository.ImageInfoRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileStorageService {

    private final FileStorageConfig config;
    private final ImageInfoRepository imageInfoRepository;
    private Path uploadPath;

    @PostConstruct
    public void init() {
        this.uploadPath = Paths.get(config.getUploadDir()).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.uploadPath);
            Files.createDirectories(this.uploadPath.resolve("images"));
            Files.createDirectories(this.uploadPath.resolve("thumbnails"));
            Files.createDirectories(this.uploadPath.resolve("videos"));
            Files.createDirectories(this.uploadPath.resolve("documents"));
            log.info("Upload directory created: {}", this.uploadPath);
        } catch (IOException e) {
            throw new FileStorageException("Could not create upload directory", e);
        }
    }

    /**
     * Store a file with full metadata tracking.
     * Returns the stored file info as a map.
     */
    public String storeFile(MultipartFile file, String subDirectory) {
        String originalFileName = file.getOriginalFilename();
        String extension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            extension = originalFileName.substring(originalFileName.lastIndexOf(".")).toLowerCase();
        }
        String fileName = UUID.randomUUID().toString() + extension;

        try {
            Path targetLocation = this.uploadPath.resolve(subDirectory).resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
            log.info("File stored: {}", targetLocation);
            return "/uploads/" + subDirectory + "/" + fileName;
        } catch (IOException e) {
            throw new FileStorageException("Could not store file " + fileName, e);
        }
    }

    /**
     * Store a file with full metadata tracking, including dimensions and thumbnail.
     */
    public Map<String, Object> storeFileWithMetadata(MultipartFile file, String subDirectory,
                                                      String entityType, Long entityId, Long uploadedBy) {
        String originalFileName = file.getOriginalFilename();
        String extension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            extension = originalFileName.substring(originalFileName.lastIndexOf(".")).toLowerCase();
        }
        String fileName = UUID.randomUUID().toString() + extension;
        String relativePath = "/uploads/" + subDirectory + "/" + fileName;

        try {
            Path targetLocation = this.uploadPath.resolve(subDirectory).resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
            log.info("File stored with metadata: {}", targetLocation);

            // Read image dimensions if it's an image
            int width = 0;
            int height = 0;
            String thumbnailPath = null;

            if (isImageExtension(extension)) {
                try {
                    BufferedImage image = ImageIO.read(targetLocation.toFile());
                    if (image != null) {
                        width = image.getWidth();
                        height = image.getHeight();
                        // Generate HD thumbnail (400px max width)
                        thumbnailPath = generateThumbnail(targetLocation, fileName, extension, image);
                    }
                } catch (Exception e) {
                    log.warn("Could not read image dimensions for {}: {}", fileName, e.getMessage());
                }
            }

            // Save metadata
            ImageInfo info = ImageInfo.builder()
                    .filePath(relativePath)
                    .originalName(originalFileName)
                    .fileSize(file.getSize())
                    .widthPx(width > 0 ? width : null)
                    .heightPx(height > 0 ? height : null)
                    .contentType(file.getContentType())
                    .thumbnailPath(thumbnailPath)
                    .uploadedBy(uploadedBy)
                    .entityType(entityType)
                    .entityId(entityId)
                    .build();
            imageInfoRepository.save(info);

            Map<String, Object> result = new HashMap<>();
            result.put("filePath", relativePath);
            result.put("originalName", originalFileName);
            result.put("fileSize", file.getSize());
            result.put("width", width);
            result.put("height", height);
            result.put("contentType", file.getContentType());
            result.put("thumbnailPath", thumbnailPath);
            result.put("id", info.getId());
            return result;

        } catch (IOException e) {
            throw new FileStorageException("Could not store file " + fileName, e);
        }
    }

    /**
     * Generate an HD thumbnail (max 400px wide, maintaining aspect ratio).
     */
    private String generateThumbnail(Path sourcePath, String fileName, String extension, BufferedImage original) {
        try {
            int thumbWidth = 400;
            int thumbHeight = (int) ((double) original.getHeight() / original.getWidth() * thumbWidth);
            if (thumbHeight > 500) {
                thumbHeight = 500;
                thumbWidth = (int) ((double) original.getWidth() / original.getHeight() * thumbHeight);
            }

            Image scaled = original.getScaledInstance(thumbWidth, thumbHeight, Image.SCALE_SMOOTH);
            BufferedImage thumb = new BufferedImage(thumbWidth, thumbHeight, BufferedImage.TYPE_INT_RGB);
            Graphics2D g2d = thumb.createGraphics();
            g2d.drawImage(scaled, 0, 0, null);
            g2d.dispose();

            String thumbFileName = "thumb_" + fileName;
            Path thumbPath = this.uploadPath.resolve("thumbnails").resolve(thumbFileName);
            String thumbExt = extension.replace(".", "");
            if ("jpg".equals(thumbExt)) thumbExt = "jpeg";
            ImageIO.write(thumb, thumbExt, thumbPath.toFile());

            return "/uploads/thumbnails/" + thumbFileName;
        } catch (IOException e) {
            log.warn("Could not generate thumbnail for {}: {}", fileName, e.getMessage());
            return null;
        }
    }

    /**
     * Get image metadata by file path.
     */
    public Optional<ImageInfo> getImageInfo(String filePath) {
        return imageInfoRepository.findByFilePath(filePath);
    }

    /**
     * Get all images for a given entity.
     */
    public java.util.List<ImageInfo> getImagesForEntity(String entityType, Long entityId) {
        return imageInfoRepository.findByEntityTypeAndEntityId(entityType, entityId);
    }

    /**
     * Replace an existing image file.
     */
    public Map<String, Object> replaceImage(String oldFilePath, MultipartFile newFile,
                                             String subDirectory, Long uploadedBy) {
        deleteFile(oldFilePath);
        // Delete old metadata
        imageInfoRepository.findByFilePath(oldFilePath).ifPresent(info -> {
            if (info.getThumbnailPath() != null) {
                deleteFileSilent(info.getThumbnailPath());
            }
            imageInfoRepository.delete(info);
        });
        return storeFileWithMetadata(newFile, subDirectory, null, null, uploadedBy);
    }

    /**
     * Delete a file and its metadata.
     */
    public void deleteFileWithMetadata(String filePath) {
        deleteFile(filePath);
        imageInfoRepository.findByFilePath(filePath).ifPresent(info -> {
            if (info.getThumbnailPath() != null) {
                deleteFileSilent(info.getThumbnailPath());
            }
            imageInfoRepository.delete(info);
        });
    }

    public void deleteFile(String filePath) {
        try {
            String relativePath = filePath.replace("/uploads/", "");
            Path targetPath = this.uploadPath.resolve(relativePath).normalize();
            Files.deleteIfExists(targetPath);
            log.info("File deleted: {}", targetPath);
        } catch (IOException e) {
            log.error("Could not delete file: {}", filePath, e);
        }
    }

    private void deleteFileSilent(String filePath) {
        try {
            deleteFile(filePath);
        } catch (Exception e) {
            log.warn("Silent delete failed for {}: {}", filePath, e.getMessage());
        }
    }

    /**
     * Check if a file exists on disk.
     */
    public boolean fileExists(String filePath) {
        try {
            String relativePath = filePath.replace("/uploads/", "");
            Path targetPath = this.uploadPath.resolve(relativePath).normalize();
            return Files.exists(targetPath) && Files.isReadable(targetPath);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get the absolute path for a relative file path.
     */
    public Path resolveFilePath(String filePath) {
        String relativePath = filePath.replace("/uploads/", "");
        return this.uploadPath.resolve(relativePath).normalize();
    }

    private boolean isImageExtension(String ext) {
        return Arrays.asList(".jpg", ".jpeg", ".png", ".gif", ".webp", ".bmp").contains(ext.toLowerCase());
    }
}
