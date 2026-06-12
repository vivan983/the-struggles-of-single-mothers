package com.tsosm.service;

import com.tsosm.model.Translation;
import com.tsosm.repository.TranslationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TranslationService {

    private final TranslationRepository translationRepository;
    private final LanguageService languageService;

    /**
     * Get all translations for a locale and group as a map of key → value.
     * Falls back to English for missing keys.
     */
    public Map<String, String> getTranslationMap(String locale, String groupKey) {
        Map<String, String> result = new LinkedHashMap<>();

        // Load English (base) translations first
        if (!"en".equals(locale)) {
            List<Translation> enTranslations = translationRepository.findByLocaleAndGroupKey("en", groupKey);
            for (Translation t : enTranslations) {
                result.put(t.getMessageKey(), t.getValue());
            }
        }

        // Overlay requested locale translations
        List<Translation> translations = translationRepository.findByLocaleAndGroupKey(locale, groupKey);
        for (Translation t : translations) {
            result.put(t.getMessageKey(), t.getValue());
        }

        return result;
    }

    public List<Translation> getTranslations(String locale, String groupKey) {
        return translationRepository.findByLocaleAndGroupKey(locale, groupKey);
    }

    public Page<Translation> getTranslations(String locale, String groupKey, Pageable pageable) {
        if (groupKey != null && !groupKey.isBlank()) {
            return translationRepository.findByLocaleAndGroupKey(locale, groupKey, pageable);
        }
        return translationRepository.findByLocale(locale, pageable);
    }

    public Optional<Translation> getTranslation(String locale, String groupKey, String messageKey) {
        return translationRepository.findByLocaleAndGroupKeyAndMessageKey(locale, groupKey, messageKey);
    }

    @Transactional
    public Translation saveTranslation(String locale, String groupKey, String messageKey, String value) {
        Translation translation = translationRepository
                .findByLocaleAndGroupKeyAndMessageKey(locale, groupKey, messageKey)
                .orElse(Translation.builder()
                        .locale(locale)
                        .groupKey(groupKey)
                        .messageKey(messageKey)
                        .build());
        translation.setValue(value);
        return translationRepository.save(translation);
    }

    @Transactional
    public Translation updateTranslation(Long id, String value) {
        Translation t = translationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Translation not found: " + id));
        t.setValue(value);
        return translationRepository.save(t);
    }

    @Transactional
    public Translation saveTranslation(Translation translation) {
        Optional<Translation> existing = translationRepository
                .findByLocaleAndGroupKeyAndMessageKey(
                        translation.getLocale(),
                        translation.getGroupKey(),
                        translation.getMessageKey());
        if (existing.isPresent()) {
            Translation t = existing.get();
            t.setValue(translation.getValue());
            return translationRepository.save(t);
        }
        return translationRepository.save(translation);
    }

    @Transactional
    public void deleteTranslation(Long id) {
        translationRepository.deleteById(id);
    }

    @Transactional
    public void deleteTranslation(String locale, String groupKey, String messageKey) {
        translationRepository.deleteByLocaleAndGroupKeyAndMessageKey(locale, groupKey, messageKey);
    }

    @Transactional
    public int bulkImport(String sourceLocale, String targetLocale, String groupKey) {
        List<Translation> source = translationRepository.findByLocaleAndGroupKey(sourceLocale, groupKey);
        int count = 0;
        for (Translation src : source) {
            boolean exists = translationRepository
                    .findByLocaleAndGroupKeyAndMessageKey(targetLocale, groupKey, src.getMessageKey())
                    .isPresent();
            if (!exists) {
                Translation t = Translation.builder()
                        .locale(targetLocale)
                        .groupKey(groupKey)
                        .messageKey(src.getMessageKey())
                        .value("") // empty — needs manual translation
                        .build();
                translationRepository.save(t);
                count++;
            }
        }
        log.info("Imported {} translation keys from {} to {} (group: {})", count, sourceLocale, targetLocale, groupKey);
        return count;
    }

    public long countTranslations(String locale, String groupKey) {
        if (groupKey != null && !groupKey.isBlank()) {
            return translationRepository.countByLocaleAndGroupKey(locale, groupKey);
        }
        return translationRepository.countByLocale(locale);
    }

    public Set<String> getGroups() {
        return translationRepository.findAll()
                .stream()
                .map(Translation::getGroupKey)
                .collect(Collectors.toSet());
    }
}
