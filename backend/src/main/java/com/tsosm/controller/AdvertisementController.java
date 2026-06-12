package com.tsosm.controller;

import com.tsosm.dto.request.AdvertisementRequest;
import com.tsosm.dto.response.ApiResponse;
import com.tsosm.model.Advertisement;
import com.tsosm.model.enums.AdStatus;
import com.tsosm.service.AdvertisementService;
import com.tsosm.util.SecurityUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "Campaign Manager", description = "Advertisement & campaign management")
public class AdvertisementController {

    private final AdvertisementService adService;
    private final SecurityUtil securityUtil;

    // ── Public ──────────────────────────────────────────────

    @GetMapping("/public/ads")
    public ResponseEntity<List<Advertisement>> getActiveAds() {
        return ResponseEntity.ok(adService.getActiveAds());
    }

    @PostMapping("/public/ads/{id}/click")
    public ResponseEntity<Void> trackClick(@PathVariable Long id) { adService.trackClick(id); return ResponseEntity.ok().build(); }

    @PostMapping("/public/ads/{id}/impression")
    public ResponseEntity<Void> trackImpression(@PathVariable Long id) { adService.trackImpression(id); return ResponseEntity.ok().build(); }

    // ── Admin Dashboard ─────────────────────────────────────

    @GetMapping("/admin/advertisements/stats")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Get campaign dashboard statistics")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getStats() {
        return ResponseEntity.ok(ApiResponse.<Map<String, Object>>builder().success(true).data(adService.getDashboardStats()).build());
    }

    @GetMapping("/admin/advertisements/top")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Get top performing campaigns")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getTopCampaigns(@RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(ApiResponse.<List<Map<String, Object>>>builder().success(true).data(adService.getTopCampaigns(limit)).build());
    }

    // ── Admin CRUD ──────────────────────────────────────────

    @GetMapping("/admin/advertisements")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<List<Advertisement>> getAll(@RequestParam(required = false) AdStatus status) {
        if (status != null) return ResponseEntity.ok(adService.getByStatus(status));
        return ResponseEntity.ok(adService.getAllAds());
    }

    @PostMapping("/admin/advertisements")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<ApiResponse<Advertisement>> create(@Valid @RequestBody AdvertisementRequest request) {
        Long userId = securityUtil.getCurrentUserId();
        return ResponseEntity.status(201).body(ApiResponse.<Advertisement>builder().success(true).message("Campaign created").data(adService.createAd(request, userId)).build());
    }

    @PutMapping("/admin/advertisements/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<ApiResponse<Advertisement>> update(@PathVariable Long id, @Valid @RequestBody AdvertisementRequest request) {
        return ResponseEntity.ok(ApiResponse.<Advertisement>builder().success(true).message("Campaign updated").data(adService.updateAd(id, request)).build());
    }

    @PostMapping("/admin/advertisements/{id}/duplicate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<ApiResponse<Advertisement>> duplicate(@PathVariable Long id) {
        Long userId = securityUtil.getCurrentUserId();
        return ResponseEntity.ok(ApiResponse.<Advertisement>builder().success(true).message("Campaign duplicated").data(adService.duplicateAd(id, userId)).build());
    }

    @PutMapping("/admin/advertisements/{id}/status")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<ApiResponse<Advertisement>> updateStatus(@PathVariable Long id, @RequestParam AdStatus status) {
        return ResponseEntity.ok(ApiResponse.<Advertisement>builder().success(true).message("Status updated to " + status).data(adService.updateStatus(id, status)).build());
    }

    @DeleteMapping("/admin/advertisements/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) { adService.deleteAd(id); return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Deleted").build()); }

    @PostMapping("/admin/advertisements/check-expirations")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    @Operation(summary = "Manually trigger expiration/scheduling checks")
    public ResponseEntity<ApiResponse<Void>> checkExpirations() { adService.checkExpirations(); return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Expirations checked").build()); }
}
