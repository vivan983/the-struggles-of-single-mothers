package com.tsosm.service;

import com.tsosm.model.EmailTemplate;
import com.tsosm.repository.EmailTemplateRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailTemplateService {

    private final EmailTemplateRepository emailTemplateRepository;

    public List<EmailTemplate> getAllTemplates() {
        return emailTemplateRepository.findAll();
    }

    public Optional<EmailTemplate> getTemplateByKey(String templateKey) {
        return emailTemplateRepository.findByTemplateKey(templateKey);
    }

    @Transactional
    public EmailTemplate updateTemplate(Long id, String subject, String body, Long updatedBy) {
        EmailTemplate template = emailTemplateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Email template not found: " + id));
        template.setSubject(subject);
        template.setBody(body);
        template.setUpdatedBy(updatedBy);
        return emailTemplateRepository.save(template);
    }

    @Transactional
    public EmailTemplate updateTemplateByKey(String templateKey, String subject, String body, Long updatedBy) {
        EmailTemplate template = emailTemplateRepository.findByTemplateKey(templateKey)
                .orElseThrow(() -> new RuntimeException("Email template not found: " + templateKey));
        template.setSubject(subject);
        template.setBody(body);
        template.setUpdatedBy(updatedBy);
        return emailTemplateRepository.save(template);
    }

    public String getProcessedTemplate(String templateKey, String authorName, String storyTitle,
                                        String storyId, String reviewerNotes, String storyUrl) {
        EmailTemplate template = emailTemplateRepository.findByTemplateKey(templateKey)
                .orElse(null);

        String body;
        String subject;

        if (template != null) {
            subject = template.getSubject();
            body = template.getBody();
        } else {
            // Use hardcoded defaults from NotificationService
            return null;
        }

        // Replace placeholders
        body = body.replace("{authorName}", authorName != null ? authorName : "Author")
                   .replace("{storyTitle}", storyTitle != null ? storyTitle : "")
                   .replace("{storyId}", storyId != null ? storyId : "")
                   .replace("{reviewerNotes}", reviewerNotes != null ? reviewerNotes : "No specific notes provided.")
                   .replace("{storyUrl}", storyUrl != null ? storyUrl : "https://ssmstories.org/stories");

        subject = subject.replace("{authorName}", authorName != null ? authorName : "Author")
                         .replace("{storyTitle}", storyTitle != null ? storyTitle : "")
                         .replace("{storyId}", storyId != null ? storyId : "");

        return subject + "|||" + body;
    }
}
