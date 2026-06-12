package com.tsosm.repository;

import com.tsosm.model.EmailTemplateTranslation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EmailTemplateTranslationRepository extends JpaRepository<EmailTemplateTranslation, Long> {
    Optional<EmailTemplateTranslation> findByTemplateIdAndLocale(Long templateId, String locale);
    Optional<EmailTemplateTranslation> findByTemplate_TemplateKeyAndLocale(String templateKey, String locale);
}
