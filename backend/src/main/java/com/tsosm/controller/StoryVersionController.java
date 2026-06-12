package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.dto.response.StoryResponse;
import com.tsosm.model.StoryVersion;
import com.tsosm.service.StoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/stories/{storyId}/versions")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
@Tag(name = "Story Versions", description = "Version history management")
public class StoryVersionController {

    private final StoryService storyService;

    @GetMapping
    @Operation(summary = "Get all versions of a story")
    public ResponseEntity<ApiResponse<List<StoryVersion>>> getVersions(@PathVariable Long storyId) {
        return ResponseEntity.ok(ApiResponse.<List<StoryVersion>>builder()
                .success(true).data(storyService.getVersions(storyId)).build());
    }

    @PostMapping("/{versionId}/restore")
    @Operation(summary = "Restore story to a specific version")
    public ResponseEntity<ApiResponse<StoryResponse>> restoreVersion(
            @PathVariable Long storyId,
            @PathVariable Long versionId) {
        StoryResponse story = storyService.restoreVersion(storyId, versionId);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message("Story restored to version").data(story).build());
    }
}
