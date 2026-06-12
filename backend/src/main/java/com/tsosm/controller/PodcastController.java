package com.tsosm.controller;

import com.tsosm.dto.request.PodcastEpisodeRequest;
import com.tsosm.dto.response.ApiResponse;
import com.tsosm.dto.response.PodcastEpisodeResponse;
import com.tsosm.service.PodcastService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/podcasts")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
@Tag(name = "Admin - Podcasts", description = "Podcast management endpoints")
public class PodcastController {

    private final PodcastService podcastService;

    @PostMapping
    public ResponseEntity<ApiResponse<PodcastEpisodeResponse>> create(
            @Valid @RequestBody PodcastEpisodeRequest request) {
        PodcastEpisodeResponse episode = podcastService.createEpisode(request);
        return ResponseEntity.status(201).body(ApiResponse.<PodcastEpisodeResponse>builder()
                .success(true).message("Episode created").data(episode).build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PodcastEpisodeResponse>> update(
            @PathVariable Long id, @Valid @RequestBody PodcastEpisodeRequest request) {
        PodcastEpisodeResponse episode = podcastService.updateEpisode(id, request);
        return ResponseEntity.ok(ApiResponse.<PodcastEpisodeResponse>builder()
                .success(true).message("Episode updated").data(episode).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        podcastService.deleteEpisode(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true).message("Episode deleted").build());
    }
}
