package com.tsosm.service;

import com.tsosm.dto.request.NewsletterRequest;
import com.tsosm.exception.BadRequestException;
import com.tsosm.model.NewsletterSubscriber;
import com.tsosm.repository.NewsletterSubscriberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsletterService {

    private final NewsletterSubscriberRepository newsletterRepository;

    public NewsletterSubscriber subscribe(NewsletterRequest request) {
        if (newsletterRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already subscribed");
        }
        NewsletterSubscriber subscriber = NewsletterSubscriber.builder()
                .email(request.getEmail()).name(request.getName()).build();
        return newsletterRepository.save(subscriber);
    }

    @Transactional
    public void unsubscribe(String email) {
        NewsletterSubscriber subscriber = newsletterRepository.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("Email not found"));
        subscriber.setIsActive(false);
        subscriber.setUnsubscribedAt(LocalDateTime.now());
        newsletterRepository.save(subscriber);
    }

    public List<NewsletterSubscriber> getActiveSubscribers() {
        return newsletterRepository.findAll().stream()
                .filter(NewsletterSubscriber::getIsActive).toList();
    }

    public long countActive() { return newsletterRepository.countByIsActiveTrue(); }
}
