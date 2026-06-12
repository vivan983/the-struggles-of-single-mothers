package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.model.ImageInfo;
import com.tsosm.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/images")
@RequiredArgsConstructor
@Slf4j
public class ImageController {

    private final FileStorageService fileStorageService;

    /**
     * Serve image file with proper content-type and caching headers.
     */
    @GetMapping("/**")
    public ResponseEntity<Resource> serveImage(jakarta.servlet.http.HttpServletRequest request) {
        String filePath = "/uploads" + request.getRequestURI()
                .replace(request.getContextPath(), "")
                .replace("/api/v1/images", "");

        Path resolvedPath = fileStorageService.resolveFilePath(filePath);
        Resource resource = new FileSystemResource(resolvedPath);

        if (!resource.exists() || !resource.isReadable()) {
            return ResponseEntity.notFound().build();
        }

        // Determine content type
        String contentType = determineContentType(filePath);
        MediaType mediaType = contentType != null ? MediaType.parseMediaType(contentType) : MediaType.APPLICATION_OCTET_STREAM;

        return ResponseEntity.ok()
                .contentType(mediaType)
                .cacheControl(CacheControl.maxAge(7, TimeUnit.DAYS).cachePublic())
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

    /**
     * Serve HD thumbnail for an image.
     */
    @GetMapping("/thumbnail/{filename}")
    public ResponseEntity<Resource> serveThumbnail(@PathVariable String filename) {
        // Try thumbnail directory first
        Path thumbPath = fileStorageService.resolveFilePath("/uploads/thumbnails/" + filename);
        Resource resource = new FileSystemResource(thumbPath);

        if (!resource.exists()) {
            // Fallback: try images directory
            Path imgPath = fileStorageService.resolveFilePath("/uploads/images/" + filename);
            resource = new FileSystemResource(imgPath);
        }

        if (!resource.exists() || !resource.isReadable()) {
            return ResponseEntity.notFound().build();
        }

        String contentType = determineContentType(filename);
        MediaType mediaType = contentType != null ? MediaType.parseMediaType(contentType) : MediaType.IMAGE_JPEG;

        return ResponseEntity.ok()
                .contentType(mediaType)
                .cacheControl(CacheControl.maxAge(30, TimeUnit.DAYS).cachePublic())
                .body(resource);
    }

    /**
     * Get image metadata.
     */
    @GetMapping("/info")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getImageInfo(@RequestParam String path) {
        Optional<ImageInfo> info = fileStorageService.getImageInfo(path);
        if (info.isEmpty()) {
            // Return basic info from filesystem
            Map<String, Object> basic = new HashMap<>();
            basic.put("filePath", path);
            basic.put("exists", fileStorageService.fileExists(path));
            return ResponseEntity.ok(ApiResponse.<Map<String, Object>>builder()
                    .success(true).data(basic).build());
        }

        ImageInfo img = info.get();
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("id", img.getId());
        data.put("filePath", img.getFilePath());
        data.put("originalName", img.getOriginalName());
        data.put("fileSize", img.getFileSize());
        data.put("fileSizeFormatted", formatFileSize(img.getFileSize()));
        data.put("width", img.getWidthPx());
        data.put("height", img.getHeightPx());
        data.put("resolution", (img.getWidthPx() != null && img.getHeightPx() != null)
                ? img.getWidthPx() + " × " + img.getHeightPx() + " px" : "Unknown");
        data.put("contentType", img.getContentType());
        data.put("thumbnailPath", img.getThumbnailPath());
        data.put("uploadedBy", img.getUploadedBy());
        data.put("uploadDate", img.getCreatedAt());
        data.put("exists", fileStorageService.fileExists(img.getFilePath()));

        return ResponseEntity.ok(ApiResponse.<Map<String, Object>>builder()
                .success(true).data(data).build());
    }

    /**
     * Get all images for an entity.
     */
    @GetMapping("/entity/{entityType}/{entityId}")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getEntityImages(
            @PathVariable String entityType, @PathVariable Long entityId) {
        List<ImageInfo> images = fileStorageService.getImagesForEntity(entityType, entityId);
        List<Map<String, Object>> result = new ArrayList<>();
        for (ImageInfo img : images) {
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("id", img.getId());
            data.put("filePath", img.getFilePath());
            data.put("originalName", img.getOriginalName());
            data.put("fileSize", img.getFileSize());
            data.put("fileSizeFormatted", formatFileSize(img.getFileSize()));
            data.put("width", img.getWidthPx());
            data.put("height", img.getHeightPx());
            data.put("resolution", (img.getWidthPx() != null && img.getHeightPx() != null)
                    ? img.getWidthPx() + " × " + img.getHeightPx() + " px" : "Unknown");
            data.put("contentType", img.getContentType());
            data.put("thumbnailPath", img.getThumbnailPath());
            data.put("uploadDate", img.getCreatedAt());
            result.add(data);
        }

        return ResponseEntity.ok(ApiResponse.<List<Map<String, Object>>>builder()
                .success(true).data(result).build());
    }

    /**
     * Upload a single image (admin).
     */
    @PostMapping("/upload")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<ApiResponse<Map<String, Object>>> uploadImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "entityType", required = false) String entityType,
            @RequestParam(value = "entityId", required = false) Long entityId,
            java.security.Principal principal) {
        Long userId = null;
        if (principal != null) {
            try { userId = Long.parseLong(principal.getName()); } catch (Exception ignored) {}
        }

        Map<String, Object> result = fileStorageService.storeFileWithMetadata(
                file, "images", entityType, entityId, userId);

        return ResponseEntity.ok(ApiResponse.<Map<String, Object>>builder()
                .success(true).message("Image uploaded").data(result).build());
    }

    /**
     * Replace an existing image.
     */
    @PutMapping("/replace")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<ApiResponse<Map<String, Object>>> replaceImage(
            @RequestParam("path") String oldPath,
            @RequestParam("file") MultipartFile file,
            java.security.Principal principal) {
        Long userId = null;
        if (principal != null) {
            try { userId = Long.parseLong(principal.getName()); } catch (Exception ignored) {}
        }

        Map<String, Object> result = fileStorageService.replaceImage(oldPath, file, "images", userId);

        return ResponseEntity.ok(ApiResponse.<Map<String, Object>>builder()
                .success(true).message("Image replaced").data(result).build());
    }

    /**
     * Delete an image.
     */
    @DeleteMapping("/delete")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<ApiResponse<Void>> deleteImage(@RequestParam("path") String path) {
        fileStorageService.deleteFileWithMetadata(path);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true).message("Image deleted").build());
    }

    /**
     * Download original HD image.
     */
    @GetMapping("/download")
    public ResponseEntity<Resource> downloadImage(@RequestParam("path") String path) {
        Path resolvedPath = fileStorageService.resolveFilePath(path);
        Resource resource = new FileSystemResource(resolvedPath);

        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        String filename = path.substring(path.lastIndexOf('/') + 1);
        String contentType = determineContentType(path);

        return ResponseEntity.ok()
                .contentType(contentType != null ? MediaType.parseMediaType(contentType) : MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .body(resource);
    }

    private String determineContentType(String filePath) {
        String lower = filePath.toLowerCase();
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) return "image/jpeg";
        if (lower.endsWith(".png")) return "image/png";
        if (lower.endsWith(".gif")) return "image/gif";
        if (lower.endsWith(".webp")) return "image/webp";
        if (lower.endsWith(".svg")) return "image/svg+xml";
        if (lower.endsWith(".bmp")) return "image/bmp";
        return null;
    }

    private String formatFileSize(Long bytes) {
        if (bytes == null) return "Unknown";
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return String.format("%.1f KB", bytes / 1024.0);
        return String.format("%.1f MB", bytes / (1024.0 * 1024.0));
    }
}
