package com.tsosm.dto.response;

import com.tsosm.model.enums.NotificationType;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter
@Builder
@NoArgsConstructor @AllArgsConstructor
public class NotificationResponse {
    private Long id;
    private String recipientEmail;
    private String recipientName;
    private String storyId;
    private String storyTitle;
    private NotificationType notificationType;
    private String subject;
    private String message;
    private Boolean emailSent;
    private Boolean isRead;
    private LocalDateTime readAt;
    private LocalDateTime createdAt;
}
