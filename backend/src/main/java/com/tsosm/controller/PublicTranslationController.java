package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.model.Language;
import com.tsosm.service.LanguageService;
import com.tsosm.service.TranslationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
@Tag(name = "Public - Languages & Translations", description = "Multilingual content endpoints")
public class PublicTranslationController {

    private final LanguageService languageService;
    private final TranslationService translationService;

    @GetMapping("/languages")
    @Operation(summary = "Get available languages")
    public ResponseEntity<List<Language>> getLanguages() {
        return ResponseEntity.ok(languageService.getActiveLanguages());
    }

    @GetMapping("/languages/default")
    @Operation(summary = "Get default language")
    public ResponseEntity<Language> getDefaultLanguage() {
        return ResponseEntity.ok(languageService.getDefaultLanguage());
    }

    @GetMapping("/translations/{locale}/{groupKey}")
    @Operation(summary = "Get translation key-value map for a locale and group")
    public ResponseEntity<Map<String, String>> getTranslations(
            @PathVariable String locale,
            @PathVariable String groupKey) {
        return ResponseEntity.ok(translationService.getTranslationMap(locale, groupKey));
    }
}
