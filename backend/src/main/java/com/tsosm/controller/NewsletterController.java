package com.tsosm.controller;

import com.tsosm.dto.request.NewsletterRequest;
import com.tsosm.dto.response.ApiResponse;
import com.tsosm.model.NewsletterSubscriber;
import com.tsosm.service.NewsletterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Newsletter", description = "Newsletter subscription endpoints")
public class NewsletterController {

    private final NewsletterService newsletterService;

    @PostMapping("/public/newsletter/subscribe")
    @Operation(summary = "Subscribe to newsletter")
    public ResponseEntity<ApiResponse<NewsletterSubscriber>> subscribe(
            @Valid @RequestBody NewsletterRequest request) {
        NewsletterSubscriber sub = newsletterService.subscribe(request);
        return ResponseEntity.status(201).body(ApiResponse.<NewsletterSubscriber>builder()
                .success(true).message("Subscribed successfully").data(sub).build());
    }

    @PostMapping("/public/newsletter/unsubscribe")
    @Operation(summary = "Unsubscribe from newsletter")
    public ResponseEntity<ApiResponse<Void>> unsubscribe(@RequestParam String email) {
        newsletterService.unsubscribe(email);
        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Unsubscribed").build());
    }

    @GetMapping("/admin/newsletter")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<List<NewsletterSubscriber>> getSubscribers() {
        return ResponseEntity.ok(newsletterService.getActiveSubscribers());
    }
}
