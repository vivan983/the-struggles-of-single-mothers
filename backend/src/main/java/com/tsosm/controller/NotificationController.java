package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.dto.response.PagedResponse;
import com.tsosm.model.StoryNotification;
import com.tsosm.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "Notifications", description = "Story notification endpoints")
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping("/admin/notifications")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
    @Operation(summary = "Get all notifications (admin)")
    public ResponseEntity<PagedResponse<StoryNotification>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<StoryNotification> notifPage = notificationService.getAllNotifications(page, size);
        return ResponseEntity.ok(PagedResponse.<StoryNotification>builder()
                .content(notifPage.getContent())
                .page(notifPage.getNumber())
                .size(notifPage.getSize())
                .totalElements(notifPage.getTotalElements())
                .totalPages(notifPage.getTotalPages())
                .last(notifPage.isLast())
                .first(notifPage.isFirst())
                .build());
    }

    @GetMapping("/public/notifications/{email}")
    @Operation(summary = "Get notifications for an author by email")
    public ResponseEntity<PagedResponse<StoryNotification>> getForAuthor(
            @PathVariable String email,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<StoryNotification> notifPage = notificationService.getNotificationsForAuthor(email, page, size);
        return ResponseEntity.ok(PagedResponse.<StoryNotification>builder()
                .content(notifPage.getContent())
                .page(notifPage.getNumber())
                .size(notifPage.getSize())
                .totalElements(notifPage.getTotalElements())
                .totalPages(notifPage.getTotalPages())
                .last(notifPage.isLast())
                .first(notifPage.isFirst())
                .build());
    }

    @PutMapping("/admin/notifications/{id}/mark-read")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
    @Operation(summary = "Mark notification as read")
    public ResponseEntity<ApiResponse<Void>> markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true).message("Notification marked as read").build());
    }

    @GetMapping("/admin/notifications/unread-count")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
    @Operation(summary = "Get unread notification count")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getUnreadCount() {
        return ResponseEntity.ok(ApiResponse.<Map<String, Long>>builder()
                .success(true).data(Map.of("unread", notificationService.countUnread())).build());
    }

    @GetMapping("/admin/notifications/by-story/{storyId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
    @Operation(summary = "Get notifications for a specific story")
    public ResponseEntity<ApiResponse<List<StoryNotification>>> getByStory(@PathVariable String storyId) {
        return ResponseEntity.ok(ApiResponse.<List<StoryNotification>>builder()
                .success(true).data(notificationService.getNotificationsByStoryId(storyId)).build());
    }
}
