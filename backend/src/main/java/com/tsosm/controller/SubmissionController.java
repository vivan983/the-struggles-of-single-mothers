package com.tsosm.controller;

import com.tsosm.dto.request.SubmissionRequest;
import com.tsosm.dto.response.ApiResponse;
import com.tsosm.dto.response.PagedResponse;
import com.tsosm.dto.response.SubmissionResponse;
import com.tsosm.model.enums.SubmissionStatus;
import com.tsosm.service.SubmissionService;
import com.tsosm.util.SecurityUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "Submissions", description = "Story submission and review endpoints")
public class SubmissionController {

    private final SubmissionService submissionService;
    private final SecurityUtil securityUtil;

    @PostMapping("/public/submissions")
    @Operation(summary = "Submit a story for review (multipart form)")
    public ResponseEntity<ApiResponse<SubmissionResponse>> submit(
            @Valid @ModelAttribute SubmissionRequest request,
            @RequestParam(value = "images", required = false) List<MultipartFile> images) {
        SubmissionResponse submission = submissionService.createSubmission(request, images);
        return ResponseEntity.status(201).body(ApiResponse.<SubmissionResponse>builder()
                .success(true).message("Story submitted for review").data(submission).build());
    }

    @GetMapping("/public/submissions/track/{storyId}")
    @Operation(summary = "Track story submission status by Story ID")
    public ResponseEntity<ApiResponse<SubmissionResponse>> trackByStoryId(@PathVariable String storyId) {
        SubmissionResponse submission = submissionService.getSubmissionByStoryId(storyId);
        return ResponseEntity.ok(ApiResponse.<SubmissionResponse>builder()
                .success(true).data(submission).build());
    }

    @GetMapping("/admin/submissions")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
    @Operation(summary = "Get all submissions (admin)")
    public ResponseEntity<PagedResponse<SubmissionResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) SubmissionStatus status,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(submissionService.getAllSubmissions(page, size, status, search));
    }

    @GetMapping("/admin/submissions/stats")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
    @Operation(summary = "Get submission statistics")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getStats() {
        Map<String, Long> stats = Map.of(
                "pending", submissionService.countByStatus(SubmissionStatus.PENDING_REVIEW),
                "needsRevision", submissionService.countByStatus(SubmissionStatus.NEEDS_REVISION),
                "approved", submissionService.countByStatus(SubmissionStatus.APPROVED),
                "published", submissionService.countByStatus(SubmissionStatus.PUBLISHED),
                "rejected", submissionService.countByStatus(SubmissionStatus.REJECTED),
                "archived", submissionService.countByStatus(SubmissionStatus.ARCHIVED)
        );
        return ResponseEntity.ok(ApiResponse.<Map<String, Long>>builder()
                .success(true).data(stats).build());
    }

    @PutMapping("/admin/submissions/{id}/approve")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Approve submission and convert to Story")
    public ResponseEntity<ApiResponse<SubmissionResponse>> approve(
            @PathVariable Long id,
            @RequestParam(required = false, defaultValue = "") String notes) {
        Long reviewerId = securityUtil.getCurrentUserId();
        SubmissionResponse submission = submissionService.approveSubmission(id, reviewerId, notes);
        return ResponseEntity.ok(ApiResponse.<SubmissionResponse>builder()
                .success(true).message("Submission approved and story created").data(submission).build());
    }

    @PutMapping("/admin/submissions/{id}/reject")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Reject a submission")
    public ResponseEntity<ApiResponse<SubmissionResponse>> reject(
            @PathVariable Long id,
            @RequestParam(required = false, defaultValue = "") String notes) {
        Long reviewerId = securityUtil.getCurrentUserId();
        SubmissionResponse submission = submissionService.rejectSubmission(id, reviewerId, notes);
        return ResponseEntity.ok(ApiResponse.<SubmissionResponse>builder()
                .success(true).message("Submission rejected").data(submission).build());
    }

    @PutMapping("/admin/submissions/{id}/request-changes")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Request changes to a submission")
    public ResponseEntity<ApiResponse<SubmissionResponse>> requestChanges(
            @PathVariable Long id,
            @RequestParam(required = false, defaultValue = "") String notes) {
        Long reviewerId = securityUtil.getCurrentUserId();
        SubmissionResponse submission = submissionService.requestChanges(id, reviewerId, notes);
        return ResponseEntity.ok(ApiResponse.<SubmissionResponse>builder()
                .success(true).message("Revision requested").data(submission).build());
    }

    @PutMapping("/admin/submissions/{id}/archive")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Archive a submission")
    public ResponseEntity<ApiResponse<SubmissionResponse>> archive(@PathVariable Long id) {
        SubmissionResponse submission = submissionService.archiveSubmission(id);
        return ResponseEntity.ok(ApiResponse.<SubmissionResponse>builder()
                .success(true).message("Submission archived").data(submission).build());
    }

    @PutMapping("/admin/submissions/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Restore an archived submission")
    public ResponseEntity<ApiResponse<SubmissionResponse>> restore(@PathVariable Long id) {
        SubmissionResponse submission = submissionService.restoreSubmission(id);
        return ResponseEntity.ok(ApiResponse.<SubmissionResponse>builder()
                .success(true).message("Submission restored").data(submission).build());
    }

    @DeleteMapping("/admin/submissions/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Soft delete a submission (move to trash)")
    public ResponseEntity<ApiResponse<SubmissionResponse>> softDelete(@PathVariable Long id) {
        Long userId = securityUtil.getCurrentUserId();
        SubmissionResponse submission = submissionService.softDeleteSubmission(id, userId);
        return ResponseEntity.ok(ApiResponse.<SubmissionResponse>builder()
                .success(true).message("Submission moved to trash").data(submission).build());
    }

    @DeleteMapping("/admin/submissions/{id}/permanent")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @Operation(summary = "Permanently delete a submission")
    public ResponseEntity<ApiResponse<Void>> permanentDelete(@PathVariable Long id) {
        submissionService.permanentDelete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Permanently deleted").build());
    }

    @PostMapping("/admin/submissions/bulk")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Bulk actions on submissions")
    public ResponseEntity<ApiResponse<Map<String, Object>>> bulkAction(@RequestBody Map<String, Object> body) {
        Long reviewerId = securityUtil.getCurrentUserId();
        Map<String, Object> result = submissionService.bulkAction(body, reviewerId);
        return ResponseEntity.ok(ApiResponse.<Map<String, Object>>builder().success(true).data(result).build());
    }
}
