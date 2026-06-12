package com.tsosm.controller;

import com.tsosm.dto.request.StoryRequest;
import com.tsosm.dto.response.ApiResponse;
import com.tsosm.dto.response.PagedResponse;
import com.tsosm.dto.response.StoryResponse;
import com.tsosm.service.StoryService;
import com.tsosm.util.SecurityUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/admin/stories")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
@Tag(name = "Admin - Stories", description = "Story management endpoints")
public class StoryController {

    private final StoryService storyService;
    private final SecurityUtil securityUtil;

    @GetMapping
    @Operation(summary = "List all stories with filtering")
    public ResponseEntity<PagedResponse<StoryResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(storyService.getAllStories(page, size, status, search));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get story by ID")
    public ResponseEntity<ApiResponse<StoryResponse>> getById(@PathVariable Long id) {
        StoryResponse story = storyService.getStoryById(id);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).data(story).build());
    }

    @PostMapping
    @Operation(summary = "Create a new story")
    public ResponseEntity<ApiResponse<StoryResponse>> create(
            @Valid @RequestBody StoryRequest request, Principal principal) {
        Long userId = Long.parseLong(principal.getName());
        StoryResponse story = storyService.createStory(request, userId);
        return ResponseEntity.status(201).body(ApiResponse.<StoryResponse>builder()
                .success(true).message("Story created").data(story).build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update story")
    public ResponseEntity<ApiResponse<StoryResponse>> update(
            @PathVariable Long id, @Valid @RequestBody StoryRequest request) {
        StoryResponse story = storyService.updateStory(id, request);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message("Story updated").data(story).build());
    }

    // Review actions
    @PutMapping("/{id}/approve")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Approve a story")
    public ResponseEntity<ApiResponse<StoryResponse>> approve(
            @PathVariable Long id,
            @RequestParam(required = false, defaultValue = "") String notes) {
        Long reviewerId = securityUtil.getCurrentUserId();
        StoryResponse story = storyService.approveStory(id, reviewerId, notes);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message("Story approved").data(story).build());
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Reject a story")
    public ResponseEntity<ApiResponse<StoryResponse>> reject(
            @PathVariable Long id,
            @RequestParam(required = false, defaultValue = "") String notes) {
        Long reviewerId = securityUtil.getCurrentUserId();
        StoryResponse story = storyService.rejectStory(id, reviewerId, notes);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message("Story rejected").data(story).build());
    }

    @PutMapping("/{id}/publish")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Publish an approved story")
    public ResponseEntity<ApiResponse<StoryResponse>> publish(@PathVariable Long id) {
        StoryResponse story = storyService.publishStory(id);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message("Story published").data(story).build());
    }

    @PutMapping("/{id}/unpublish")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Unpublish a story")
    public ResponseEntity<ApiResponse<StoryResponse>> unpublish(@PathVariable Long id) {
        StoryResponse story = storyService.unpublishStory(id);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message("Story unpublished").data(story).build());
    }

    @PutMapping("/{id}/feature")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Toggle featured status")
    public ResponseEntity<ApiResponse<StoryResponse>> toggleFeatured(@PathVariable Long id) {
        StoryResponse story = storyService.toggleFeatured(id);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message(story.getIsFeatured() ? "Story featured" : "Story un-featured")
                .data(story).build());
    }

    @PutMapping("/{id}/success-story")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Toggle success story status")
    public ResponseEntity<ApiResponse<StoryResponse>> toggleSuccessStory(@PathVariable Long id) {
        StoryResponse story = storyService.toggleSuccessStory(id);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message(story.getIsSuccessStory() ? "Marked as success story" : "Unmarked as success story")
                .data(story).build());
    }

    @PutMapping("/{id}/pin")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Toggle pin to homepage")
    public ResponseEntity<ApiResponse<StoryResponse>> togglePin(@PathVariable Long id) {
        StoryResponse story = storyService.togglePinToHomepage(id);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message(story.getPinnedToHomepage() ? "Pinned to homepage" : "Unpinned from homepage")
                .data(story).build());
    }

    @PutMapping("/{id}/archive")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Archive a story")
    public ResponseEntity<ApiResponse<StoryResponse>> archive(@PathVariable Long id) {
        StoryResponse story = storyService.archiveStory(id);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message("Story archived").data(story).build());
    }

    // Soft delete
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Soft delete a story (move to trash)")
    public ResponseEntity<ApiResponse<Void>> softDelete(@PathVariable Long id) {
        Long userId = securityUtil.getCurrentUserId();
        storyService.softDeleteStory(id, userId);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true).message("Story moved to trash").build());
    }

    @PutMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Restore a story from trash")
    public ResponseEntity<ApiResponse<StoryResponse>> restore(@PathVariable Long id) {
        StoryResponse story = storyService.restoreStory(id);
        return ResponseEntity.ok(ApiResponse.<StoryResponse>builder()
                .success(true).message("Story restored from trash").data(story).build());
    }

    @DeleteMapping("/{id}/permanent")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @Operation(summary = "Permanently delete a story")
    public ResponseEntity<ApiResponse<Void>> permanentDelete(@PathVariable Long id) {
        storyService.permanentDeleteStory(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true).message("Story permanently deleted").build());
    }

    // Bulk actions
    @PostMapping("/bulk")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Bulk actions on stories")
    public ResponseEntity<ApiResponse<Map<String, Object>>> bulkAction(@RequestBody Map<String, Object> body) {
        Long userId = securityUtil.getCurrentUserId();
        Map<String, Object> result = storyService.bulkAction(body, userId);
        return ResponseEntity.ok(ApiResponse.<Map<String, Object>>builder()
                .success(true).data(result).build());
    }
}
