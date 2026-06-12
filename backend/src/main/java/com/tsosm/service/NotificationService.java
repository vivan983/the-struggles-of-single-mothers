package com.tsosm.service;

import com.tsosm.model.StoryNotification;
import com.tsosm.model.enums.NotificationType;
import com.tsosm.repository.StoryNotificationRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final JavaMailSender mailSender;
    private final StoryNotificationRepository notificationRepository;
    private final EmailTemplateService emailTemplateService;

    @Value("${app.notification.from-email:noreply@ssmstories.org}")
    private String fromEmail;

    @Value("${app.notification.from-name:SSM Stories}")
    private String fromName;

    @Value("${app.base-url:https://ssmstories.org}")
    private String baseUrl;

    // ==================== Notification Triggers ====================

    @Transactional
    public StoryNotification sendApprovalNotification(String recipientEmail, String recipientName,
                                                       String storyId, String storyTitle) {
        String storyUrl = baseUrl + "/stories/" + storyId;
        String templateResult = emailTemplateService.getProcessedTemplate(
                "APPROVAL", recipientName, storyTitle, storyId, null, storyUrl);

        String subject = "Your Story Has Been Approved! – SSM Stories";
        String body = buildApprovalEmail(recipientName, storyTitle, storyId);

        if (templateResult != null) {
            String[] parts = templateResult.split("\\|\\|\\|", 2);
            if (parts.length == 2) { subject = parts[0]; body = parts[1]; }
        }

        sendEmail(recipientEmail, subject, body);
        return createNotification(recipientEmail, recipientName, storyId, storyTitle,
                NotificationType.APPROVED, subject, body, true);
    }

    @Transactional
    public StoryNotification sendRejectionNotification(String recipientEmail, String recipientName,
                                                        String storyId, String storyTitle, String reviewerNotes) {
        String templateResult = emailTemplateService.getProcessedTemplate(
                "REJECTION", recipientName, storyTitle, storyId, reviewerNotes, null);

        String subject = "Update on Your Story Submission – SSM Stories";
        String body = buildRejectionEmail(recipientName, storyTitle, storyId, reviewerNotes);

        if (templateResult != null) {
            String[] parts = templateResult.split("\\|\\|\\|", 2);
            if (parts.length == 2) { subject = parts[0]; body = parts[1]; }
        }

        sendEmail(recipientEmail, subject, body);
        return createNotification(recipientEmail, recipientName, storyId, storyTitle,
                NotificationType.REJECTED, subject, body, true);
    }

    @Transactional
    public StoryNotification sendRevisionRequestNotification(String recipientEmail, String recipientName,
                                                              String storyId, String storyTitle, String reviewerNotes) {
        String templateResult = emailTemplateService.getProcessedTemplate(
                "REVISION_REQUEST", recipientName, storyTitle, storyId, reviewerNotes, null);

        String subject = "Changes Requested for Your Story – SSM Stories";
        String body = buildRevisionRequestEmail(recipientName, storyTitle, storyId, reviewerNotes);

        if (templateResult != null) {
            String[] parts = templateResult.split("\\|\\|\\|", 2);
            if (parts.length == 2) { subject = parts[0]; body = parts[1]; }
        }

        sendEmail(recipientEmail, subject, body);
        return createNotification(recipientEmail, recipientName, storyId, storyTitle,
                NotificationType.REVISION_REQUESTED, subject, body, true);
    }

    @Transactional
    public StoryNotification sendPublicationNotification(String recipientEmail, String recipientName,
                                                          String storyId, String storyTitle, String slug) {
        String storyUrl = baseUrl + "/stories/" + slug;
        String templateResult = emailTemplateService.getProcessedTemplate(
                "PUBLICATION", recipientName, storyTitle, storyId, null, storyUrl);

        String subject = "Your Story Is Now Live! – SSM Stories";
        String body = buildPublicationEmail(recipientName, storyTitle, storyId, storyUrl);

        if (templateResult != null) {
            String[] parts = templateResult.split("\\|\\|\\|", 2);
            if (parts.length == 2) { subject = parts[0]; body = parts[1]; }
        }

        sendEmail(recipientEmail, subject, body);
        return createNotification(recipientEmail, recipientName, storyId, storyTitle,
                NotificationType.PUBLISHED, subject, body, true);
    }

    // ==================== Email Sending ====================

    private void sendEmail(String to, String subject, String htmlBody) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(fromEmail, fromName);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlBody, true);
            mailSender.send(message);
            log.info("Email sent to {}: {}", to, subject);
        } catch (MessagingException e) {
            log.error("Failed to send email to {}: {}", to, e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error sending email to {}: {}", to, e.getMessage());
        }
    }

    // ==================== In-App Notifications ====================

    @Transactional
    public StoryNotification createNotification(String recipientEmail, String recipientName,
                                                 String storyId, String storyTitle,
                                                 NotificationType type, String subject,
                                                 String message, boolean emailSent) {
        StoryNotification notification = StoryNotification.builder()
                .recipientEmail(recipientEmail)
                .recipientName(recipientName)
                .storyId(storyId)
                .storyTitle(storyTitle)
                .notificationType(type)
                .subject(subject)
                .message(message)
                .emailSent(emailSent)
                .isRead(false)
                .build();
        return notificationRepository.save(notification);
    }

    public Page<StoryNotification> getNotificationsForAuthor(String email, int page, int size) {
        return notificationRepository.findByRecipientEmailOrderByCreatedAtDesc(
                email, PageRequest.of(page, size));
    }

    public List<StoryNotification> getNotificationsByStoryId(String storyId) {
        return notificationRepository.findByStoryIdOrderByCreatedAtDesc(storyId);
    }

    public Page<StoryNotification> getAllNotifications(int page, int size) {
        return notificationRepository.findAllByOrderByCreatedAtDesc(PageRequest.of(page, size));
    }

    @Transactional
    public void markAsRead(Long id) {
        notificationRepository.findById(id).ifPresent(notif -> {
            notif.setIsRead(true);
            notif.setReadAt(LocalDateTime.now());
            notificationRepository.save(notif);
        });
    }

    public long countUnread() {
        return notificationRepository.countByIsReadFalse();
    }

    // ==================== Hardcoded Email Templates (Fallback) ====================

    private String buildApprovalEmail(String authorName, String storyTitle, String storyId) {
        String name = authorName != null ? authorName : "Author";
        return "<!DOCTYPE html><html><head><style>body{font-family:Arial,sans-serif;line-height:1.6;color:#333;max-width:600px;margin:0 auto;padding:20px}.header{background:linear-gradient(135deg,#1E3A8A,#1E40AF);color:#fff;padding:30px;border-radius:12px 12px 0 0;text-align:center}.header h1{margin:0;font-size:24px}.content{background:#f9fafb;padding:30px;border:1px solid #e5e7eb}.story-id{display:inline-block;background:#1E3A8A;color:#fff;padding:6px 16px;border-radius:20px;font-size:14px;margin:12px 0}.footer{background:#1E3A8A;color:#fff;padding:20px 30px;border-radius:0 0 12px 12px;text-align:center;font-size:12px}</style></head><body>"
                + "<div class='header'><h1>Story Approved!</h1></div>"
                + "<div class='content'><p>Dear <strong>" + name + "</strong>,</p>"
                + "<p>Great news! Your story <strong>\"" + storyTitle + "\"</strong> has been reviewed and <strong>approved</strong>.</p>"
                + "<div class='story-id'>Story ID: " + storyId + "</div>"
                + "<p>Your story is now in the publishing queue. We'll notify you when it goes live.</p>"
                + "<p>Thank you for sharing your journey!</p><p>With gratitude,<br><strong>The SSM Editorial Team</strong></p></div>"
                + "<div class='footer'><p>&copy; 2026 SSM. All rights reserved.</p></div></body></html>";
    }

    private String buildRejectionEmail(String authorName, String storyTitle, String storyId, String notes) {
        String name = authorName != null ? authorName : "Author";
        String notesHtml = notes != null && !notes.isEmpty()
                ? "<div style='background:#FEF2F2;border-left:4px solid #DC2626;padding:16px;margin:16px 0;border-radius:4px'><strong>Reviewer Notes:</strong><br>" + notes + "</div>"
                : "";
        return "<!DOCTYPE html><html><head><style>body{font-family:Arial,sans-serif;line-height:1.6;color:#333;max-width:600px;margin:0 auto;padding:20px}.header{background:linear-gradient(135deg,#DC2626,#B91C1C);color:#fff;padding:30px;border-radius:12px 12px 0 0;text-align:center}.content{background:#f9fafb;padding:30px;border:1px solid #e5e7eb}.story-id{display:inline-block;background:#DC2626;color:#fff;padding:6px 16px;border-radius:20px;font-size:14px;margin:12px 0}.footer{background:#DC2626;color:#fff;padding:20px 30px;border-radius:0 0 12px 12px;text-align:center;font-size:12px}</style></head><body>"
                + "<div class='header'><h1>Submission Update</h1></div>"
                + "<div class='content'><p>Dear <strong>" + name + "</strong>,</p>"
                + "<p>After careful review, we regret that your story <strong>\"" + storyTitle + "\"</strong> could not be accepted at this time.</p>"
                + "<div class='story-id'>Story ID: " + storyId + "</div>" + notesHtml
                + "<p>We encourage you to revise and resubmit. We're here to help.</p>"
                + "<p>With respect,<br><strong>The SSM Editorial Team</strong></p></div>"
                + "<div class='footer'><p>&copy; 2026 SSM.</p></div></body></html>";
    }

    private String buildRevisionRequestEmail(String authorName, String storyTitle, String storyId, String notes) {
        String name = authorName != null ? authorName : "Author";
        String notesHtml = notes != null && !notes.isEmpty()
                ? "<div style='background:#FFFBEB;border-left:4px solid #F59E0B;padding:16px;margin:16px 0;border-radius:4px'><strong>Requested Changes:</strong><br>" + notes + "</div>"
                : "";
        return "<!DOCTYPE html><html><head><style>body{font-family:Arial,sans-serif;line-height:1.6;color:#333;max-width:600px;margin:0 auto;padding:20px}.header{background:linear-gradient(135deg,#F59E0B,#D97706);color:#1E3A8A;padding:30px;border-radius:12px 12px 0 0;text-align:center}.content{background:#f9fafb;padding:30px;border:1px solid #e5e7eb}.story-id{display:inline-block;background:#F59E0B;color:#1E3A8A;padding:6px 16px;border-radius:20px;font-size:14px;margin:12px 0}.footer{background:#F59E0B;color:#1E3A8A;padding:20px 30px;border-radius:0 0 12px 12px;text-align:center;font-size:12px}</style></head><body>"
                + "<div class='header'><h1>Revision Requested</h1></div>"
                + "<div class='content'><p>Dear <strong>" + name + "</strong>,</p>"
                + "<p>Your story <strong>\"" + storyTitle + "\"</strong> has great potential but needs a few revisions.</p>"
                + "<div class='story-id'>Story ID: " + storyId + "</div>" + notesHtml
                + "<p>Please update and resubmit. We look forward to your revised story!</p>"
                + "<p>Warmly,<br><strong>The SSM Editorial Team</strong></p></div>"
                + "<div class='footer'><p>&copy; 2026 SSM.</p></div></body></html>";
    }

    private String buildPublicationEmail(String authorName, String storyTitle, String storyId, String storyUrl) {
        String name = authorName != null ? authorName : "Author";
        return "<!DOCTYPE html><html><head><style>body{font-family:Arial,sans-serif;line-height:1.6;color:#333;max-width:600px;margin:0 auto;padding:20px}.header{background:linear-gradient(135deg,#059669,#047857);color:#fff;padding:30px;border-radius:12px 12px 0 0;text-align:center}.content{background:#f9fafb;padding:30px;border:1px solid #e5e7eb}.story-id{display:inline-block;background:#059669;color:#fff;padding:6px 16px;border-radius:20px;font-size:14px;margin:12px 0}.cta-button{display:inline-block;background:#F59E0B;color:#1E3A8A;padding:14px 32px;border-radius:12px;text-decoration:none;font-weight:bold;margin:20px 0;font-size:16px}.footer{background:#059669;color:#fff;padding:20px 30px;border-radius:0 0 12px 12px;text-align:center;font-size:12px}</style></head><body>"
                + "<div class='header'><h1>Your Story Is Live!</h1></div>"
                + "<div class='content'><p>Dear <strong>" + name + "</strong>,</p>"
                + "<p>Congratulations! Your story <strong>\"" + storyTitle + "\"</strong> is now published!</p>"
                + "<div class='story-id'>Story ID: " + storyId + "</div>"
                + "<a href='" + storyUrl + "' class='cta-button'>Read Your Published Story</a>"
                + "<p>Thank you for sharing your journey with the world!</p>"
                + "<p>With gratitude,<br><strong>The SSM Editorial Team</strong></p></div>"
                + "<div class='footer'><p>&copy; 2026 SSM.</p></div></body></html>";
    }
}
