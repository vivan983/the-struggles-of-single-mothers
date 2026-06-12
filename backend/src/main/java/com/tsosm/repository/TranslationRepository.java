package com.tsosm.repository;

import com.tsosm.model.Translation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface TranslationRepository extends JpaRepository<Translation, Long> {
    List<Translation> findByLocaleAndGroupKey(String locale, String groupKey);
    Optional<Translation> findByLocaleAndGroupKeyAndMessageKey(String locale, String groupKey, String messageKey);
    Page<Translation> findByLocaleAndGroupKey(String locale, String groupKey, Pageable pageable);
    Page<Translation> findByLocale(String locale, Pageable pageable);
    long countByLocale(String locale);
    long countByLocaleAndGroupKey(String locale, String groupKey);
    void deleteByLocaleAndGroupKeyAndMessageKey(String locale, String groupKey, String messageKey);
}
