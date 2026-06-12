package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.model.WebsiteSetting;
import com.tsosm.repository.WebsiteSettingRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@Tag(name = "Settings", description = "Website settings endpoints")
public class SettingsController {

    private final WebsiteSettingRepository settingsRepository;

    @GetMapping("/admin/settings")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<Map<String, String>> getSettings() {
        Map<String, String> settings = settingsRepository.findAll().stream()
                .collect(Collectors.toMap(WebsiteSetting::getSettingKey, WebsiteSetting::getSettingValue));
        return ResponseEntity.ok(settings);
    }

    @GetMapping("/public/settings")
    public ResponseEntity<Map<String, String>> getPublicSettings() {
        Map<String, String> settings = settingsRepository.findAll().stream()
                .filter(s -> !s.getSettingKey().contains("email") && !s.getSettingKey().contains("password"))
                .collect(Collectors.toMap(WebsiteSetting::getSettingKey, WebsiteSetting::getSettingValue));
        return ResponseEntity.ok(settings);
    }

    @PutMapping("/admin/settings")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<Void>> updateSettings(@RequestBody Map<String, String> settings) {
        settings.forEach((key, value) -> {
            settingsRepository.findBySettingKey(key).ifPresent(setting -> {
                setting.setSettingValue(value);
                settingsRepository.save(setting);
            });
        });
        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Settings updated").build());
    }
}
