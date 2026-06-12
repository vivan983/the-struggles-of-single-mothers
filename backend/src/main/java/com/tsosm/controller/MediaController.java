package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.model.Media;
import com.tsosm.repository.MediaRepository;
import com.tsosm.service.FileStorageService;
import com.tsosm.util.FileValidationUtil;
import com.tsosm.util.SecurityUtil;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/media")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
@Tag(name = "Admin - Media", description = "Media library endpoints")
public class MediaController {

    private final FileStorageService fileStorageService;
    private final FileValidationUtil fileValidationUtil;
    private final MediaRepository mediaRepository;
    private final SecurityUtil securityUtil;

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<Media>> upload(@RequestParam("file") MultipartFile file,
                                                       @RequestParam(defaultValue = "images") String type) {
        fileValidationUtil.validateImage(file);
        String filePath = fileStorageService.storeFile(file, type);
        
        Media media = Media.builder()
                .fileName(filePath.substring(filePath.lastIndexOf("/") + 1))
                .originalFileName(file.getOriginalFilename())
                .filePath(filePath)
                .fileType(type)
                .fileSize(file.getSize())
                .mimeType(file.getContentType())
                .uploadedBy(securityUtil.getCurrentUserId())
                .build();

        media = mediaRepository.save(media);
        return ResponseEntity.status(201).body(ApiResponse.<Media>builder()
                .success(true).message("File uploaded").data(media).build());
    }

    @GetMapping
    public ResponseEntity<java.util.List<Media>> getAll() {
        return ResponseEntity.ok(mediaRepository.findAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Media not found"));
        fileStorageService.deleteFile(media.getFilePath());
        mediaRepository.delete(media);
        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Media deleted").build());
    }
}
