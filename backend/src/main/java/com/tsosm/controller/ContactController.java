package com.tsosm.controller;

import com.tsosm.dto.request.ContactMessageRequest;
import com.tsosm.dto.response.ApiResponse;
import com.tsosm.dto.response.PagedResponse;
import com.tsosm.model.ContactMessage;
import com.tsosm.model.MessageReply;
import com.tsosm.model.enums.MessageStatus;
import com.tsosm.service.ContactService;
import com.tsosm.util.SecurityUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "Contact", description = "Contact message endpoints")
public class ContactController {

    private final ContactService contactService;
    private final SecurityUtil securityUtil;

    @PostMapping("/public/contact")
    @Operation(summary = "Send contact message")
    public ResponseEntity<ApiResponse<ContactMessage>> send(@Valid @RequestBody ContactMessageRequest request) {
        ContactMessage msg = contactService.sendMessage(request);
        return ResponseEntity.status(201).body(ApiResponse.<ContactMessage>builder()
                .success(true).message("Message sent").data(msg).build());
    }

    @GetMapping("/admin/messages")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
    public ResponseEntity<PagedResponse<ContactMessage>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(contactService.getMessages(page, size));
    }

    @GetMapping("/admin/messages/{id}/thread")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
    @Operation(summary = "Get message thread with replies")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getThread(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.<Map<String, Object>>builder()
                .success(true).data(contactService.getThread(id)).build());
    }

    @PutMapping("/admin/messages/{id}/read")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
    public ResponseEntity<ApiResponse<Void>> markRead(@PathVariable Long id) {
        contactService.markAsRead(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Marked as read").build());
    }

    @PostMapping("/admin/messages/{id}/reply")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Reply to message (sends email)")
    public ResponseEntity<ApiResponse<MessageReply>> reply(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        Long userId = securityUtil.getCurrentUserId();
        MessageReply reply = contactService.sendReply(id, body.get("replyText"), userId);
        return ResponseEntity.ok(ApiResponse.<MessageReply>builder()
                .success(true).message("Reply sent via email").data(reply).build());
    }

    @PutMapping("/admin/messages/{id}/status")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Update message status")
    public ResponseEntity<ApiResponse<ContactMessage>> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        ContactMessage msg = contactService.updateStatus(id, MessageStatus.valueOf(status.toUpperCase()));
        return ResponseEntity.ok(ApiResponse.<ContactMessage>builder()
                .success(true).message("Status updated to " + status).data(msg).build());
    }
}
