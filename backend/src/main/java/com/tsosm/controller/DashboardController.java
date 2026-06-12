package com.tsosm.controller;

import com.tsosm.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "Dashboard", description = "Dashboard statistics endpoints")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/public/dashboard/stats")
    @Operation(summary = "Public statistics")
    public ResponseEntity<Map<String, Object>> getPublicStats() {
        return ResponseEntity.ok(dashboardService.getDashboardStats());
    }

    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR', 'MODERATOR')")
    @Operation(summary = "Admin dashboard statistics")
    public ResponseEntity<Map<String, Object>> getAdminStats() {
        return ResponseEntity.ok(dashboardService.getDashboardStats());
    }
}
