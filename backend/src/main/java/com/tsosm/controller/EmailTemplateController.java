package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.model.EmailTemplate;
import com.tsosm.service.EmailTemplateService;
import com.tsosm.util.SecurityUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/email-templates")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('SUPER_ADMIN')")
@Tag(name = "Email Templates", description = "Email template management")
public class EmailTemplateController {

    private final EmailTemplateService emailTemplateService;
    private final SecurityUtil securityUtil;

    @GetMapping
    @Operation(summary = "Get all email templates")
    public ResponseEntity<ApiResponse<List<EmailTemplate>>> getAll() {
        return ResponseEntity.ok(ApiResponse.<List<EmailTemplate>>builder()
                .success(true).data(emailTemplateService.getAllTemplates()).build());
    }

    @GetMapping("/{key}")
    @Operation(summary = "Get template by key")
    public ResponseEntity<ApiResponse<EmailTemplate>> getByKey(@PathVariable String key) {
        return emailTemplateService.getTemplateByKey(key)
                .map(t -> ResponseEntity.ok(ApiResponse.<EmailTemplate>builder().success(true).data(t).build()))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update email template")
    public ResponseEntity<ApiResponse<EmailTemplate>> update(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        Long userId = securityUtil.getCurrentUserId();
        EmailTemplate template = emailTemplateService.updateTemplate(
                id, body.get("subject"), body.get("body"), userId);
        return ResponseEntity.ok(ApiResponse.<EmailTemplate>builder()
                .success(true).message("Template updated").data(template).build());
    }

    @PutMapping("/by-key/{key}")
    @Operation(summary = "Update email template by key")
    public ResponseEntity<ApiResponse<EmailTemplate>> updateByKey(
            @PathVariable String key,
            @RequestBody Map<String, String> body) {
        Long userId = securityUtil.getCurrentUserId();
        EmailTemplate template = emailTemplateService.updateTemplateByKey(
                key, body.get("subject"), body.get("body"), userId);
        return ResponseEntity.ok(ApiResponse.<EmailTemplate>builder()
                .success(true).message("Template updated").data(template).build());
    }
}
