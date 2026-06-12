package com.tsosm.service;

import com.tsosm.model.Language;
import com.tsosm.repository.LanguageRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class LanguageService {

    private final LanguageRepository languageRepository;

    public List<Language> getActiveLanguages() {
        return languageRepository.findByIsActiveTrueOrderBySortOrder();
    }

    public Optional<Language> getByCode(String code) {
        return languageRepository.findByCode(code);
    }

    public Language getDefaultLanguage() {
        return languageRepository.findByIsDefaultTrue()
                .orElseGet(() -> languageRepository.findByCode("en")
                        .orElseThrow(() -> new RuntimeException("Default language not found")));
    }

    public String getDefaultLocale() {
        return getDefaultLanguage().getCode();
    }

    public List<Language> getAllLanguages() {
        return languageRepository.findAll();
    }

    public Language saveLanguage(Language language) {
        return languageRepository.save(language);
    }

    public void deleteLanguage(Long id) {
        languageRepository.deleteById(id);
    }

    public boolean isValidLocale(String locale) {
        return languageRepository.existsByCode(locale);
    }
}
