package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.model.Language;
import com.tsosm.model.Translation;
import com.tsosm.service.LanguageService;
import com.tsosm.service.TranslationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/admin/translations")
@RequiredArgsConstructor
@PreAuthorize("hasRole('SUPER_ADMIN')")
@Tag(name = "Admin - Translations", description = "Translation management endpoints")
public class AdminTranslationController {

    private final TranslationService translationService;
    private final LanguageService languageService;

    // ── Languages ───────────────────────────────────────────

    @GetMapping("/languages")
    @Operation(summary = "Get all languages (including inactive)")
    public ResponseEntity<ApiResponse<java.util.List<Language>>> getLanguages() {
        return ResponseEntity.ok(ApiResponse.<java.util.List<Language>>builder()
                .success(true).data(languageService.getAllLanguages()).build());
    }

    @PostMapping("/languages")
    @Operation(summary = "Add a new language")
    public ResponseEntity<ApiResponse<Language>> createLanguage(@RequestBody Language language) {
        return ResponseEntity.ok(ApiResponse.<Language>builder()
                .success(true).message("Language created").data(languageService.saveLanguage(language)).build());
    }

    @DeleteMapping("/languages/{id}")
    @Operation(summary = "Delete a language")
    public ResponseEntity<ApiResponse<Void>> deleteLanguage(@PathVariable Long id) {
        languageService.deleteLanguage(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Language deleted").build());
    }

    // ── Translations CRUD ───────────────────────────────────

    @GetMapping
    @Operation(summary = "Get translations (optionally filtered by locale and group)")
    public ResponseEntity<ApiResponse<Page<Translation>>> getTranslations(
            @RequestParam(defaultValue = "en") String locale,
            @RequestParam(required = false) String groupKey,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {
        return ResponseEntity.ok(ApiResponse.<Page<Translation>>builder()
                .success(true).data(translationService.getTranslations(locale, groupKey, PageRequest.of(page, size))).build());
    }

    @GetMapping("/groups")
    @Operation(summary = "Get all translation group keys")
    public ResponseEntity<ApiResponse<Set<String>>> getGroups() {
        return ResponseEntity.ok(ApiResponse.<Set<String>>builder()
                .success(true).data(translationService.getGroups()).build());
    }

    @PostMapping
    @Operation(summary = "Create or update a translation")
    public ResponseEntity<ApiResponse<Translation>> saveTranslation(@RequestBody Translation translation) {
        return ResponseEntity.ok(ApiResponse.<Translation>builder()
                .success(true).message("Translation saved")
                .data(translationService.saveTranslation(translation)).build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a translation value")
    public ResponseEntity<ApiResponse<Translation>> updateTranslation(
            @PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.<Translation>builder()
                .success(true).message("Translation updated")
                .data(translationService.updateTranslation(id, body.get("value"))).build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a translation")
    public ResponseEntity<ApiResponse<Void>> deleteTranslation(@PathVariable Long id) {
        translationService.deleteTranslation(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Translation deleted").build());
    }

    @PostMapping("/import/{targetLocale}")
    @Operation(summary = "Bulk-import translation keys from English to target locale")
    public ResponseEntity<ApiResponse<Map<String, Object>>> bulkImport(
            @PathVariable String targetLocale,
            @RequestParam(defaultValue = "en") String sourceLocale,
            @RequestParam String groupKey) {
        int count = translationService.bulkImport(sourceLocale, targetLocale, groupKey);
        return ResponseEntity.ok(ApiResponse.<Map<String, Object>>builder()
                .success(true).message("Imported " + count + " keys")
                .data(Map.of("imported", count, "sourceLocale", sourceLocale, "targetLocale", targetLocale)).build());
    }
}
