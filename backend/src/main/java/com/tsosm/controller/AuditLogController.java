package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.dto.response.PagedResponse;
import com.tsosm.model.AuditLog;
import com.tsosm.service.AuditLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/audit-logs")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('SUPER_ADMIN')")
@Tag(name = "Audit Logs", description = "Audit log viewer")
public class AuditLogController {

    private final AuditLogService auditLogService;

    @GetMapping
    @Operation(summary = "Get all audit logs")
    public ResponseEntity<PagedResponse<AuditLog>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<AuditLog> logPage = auditLogService.getAllLogs(page, size);
        return ResponseEntity.ok(PagedResponse.<AuditLog>builder()
                .content(logPage.getContent()).page(logPage.getNumber()).size(logPage.getSize())
                .totalElements(logPage.getTotalElements()).totalPages(logPage.getTotalPages())
                .last(logPage.isLast()).first(logPage.isFirst()).build());
    }

    @GetMapping("/entity/{type}/{id}")
    @Operation(summary = "Get audit logs for a specific entity")
    public ResponseEntity<PagedResponse<AuditLog>> getByEntity(
            @PathVariable String type, @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<AuditLog> logPage = auditLogService.getLogsByEntity(type, id, page, size);
        return ResponseEntity.ok(PagedResponse.<AuditLog>builder()
                .content(logPage.getContent()).page(logPage.getNumber()).size(logPage.getSize())
                .totalElements(logPage.getTotalElements()).totalPages(logPage.getTotalPages())
                .last(logPage.isLast()).first(logPage.isFirst()).build());
    }
}
