package com.tsosm.service;

import com.tsosm.dto.request.ContactMessageRequest;
import com.tsosm.dto.response.PagedResponse;
import com.tsosm.model.ContactMessage;
import com.tsosm.model.MessageReply;
import com.tsosm.model.enums.MessageStatus;
import com.tsosm.repository.ContactMessageRepository;
import com.tsosm.repository.MessageReplyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContactService {

    private final ContactMessageRepository contactRepository;
    private final MessageReplyRepository replyRepository;
    private final JavaMailSender mailSender;

    public ContactMessage sendMessage(ContactMessageRequest request) {
        ContactMessage message = ContactMessage.builder()
                .fullName(request.getFullName()).email(request.getEmail())
                .subject(request.getSubject()).message(request.getMessage())
                .status(MessageStatus.OPEN)
                .build();
        return contactRepository.save(message);
    }

    public PagedResponse<ContactMessage> getMessages(int page, int size) {
        Page<ContactMessage> msgPage = contactRepository.findAllByOrderByCreatedAtDesc(
                PageRequest.of(page, size));
        return PagedResponse.<ContactMessage>builder()
                .content(msgPage.getContent()).page(msgPage.getNumber()).size(msgPage.getSize())
                .totalElements(msgPage.getTotalElements()).totalPages(msgPage.getTotalPages())
                .last(msgPage.isLast()).first(msgPage.isFirst()).build();
    }

    @Transactional
    public void markAsRead(Long id) {
        ContactMessage msg = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        msg.setIsRead(true);
        contactRepository.save(msg);
    }

    @Transactional
    public MessageReply sendReply(Long messageId, String replyText, Long userId) {
        ContactMessage msg = contactRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        // Save reply
        MessageReply reply = MessageReply.builder()
                .message(msg)
                .replyText(replyText)
                .repliedBy(userId)
                .build();
        reply = replyRepository.save(reply);

        // Update message
        msg.setReplyText(replyText);
        msg.setIsRead(true);
        msg.setRepliedAt(LocalDateTime.now());
        msg.setStatus(MessageStatus.RESOLVED);
        contactRepository.save(msg);

        // Send email to sender
        try {
            jakarta.mail.internet.MimeMessage email = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(email, true, "UTF-8");
            helper.setTo(msg.getEmail());
            helper.setSubject("Re: " + msg.getSubject() + " - SSM Support");
            helper.setText("<html><body style='font-family:Arial,sans-serif;max-width:600px;margin:0 auto;padding:20px'>"
                    + "<h3 style='color:#1E3A8A'>Response from SSM Support</h3>"
                    + "<p>Dear " + msg.getFullName() + ",</p>"
                    + "<div style='background:#f9fafb;padding:16px;border-left:4px solid #1E3A8A;margin:16px 0'>"
                    + replyText.replace("\n", "<br>") + "</div>"
                    + "<p style='color:#666;font-size:12px'>This is a response to your message: \"" + msg.getSubject() + "\"</p>"
                    + "<p style='color:#666;font-size:12px'>The Struggles of Single Mothers</p>"
                    + "</body></html>", true);
            mailSender.send(email);
            log.info("Reply email sent to {}", msg.getEmail());
        } catch (Exception e) {
            log.error("Failed to send reply email: {}", e.getMessage());
        }

        return reply;
    }

    @Transactional
    public ContactMessage updateStatus(Long id, MessageStatus status) {
        ContactMessage msg = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        msg.setStatus(status);
        return contactRepository.save(msg);
    }

    public Map<String, Object> getThread(Long messageId) {
        ContactMessage msg = contactRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        List<MessageReply> replies = replyRepository.findByMessageIdOrderByCreatedAtAsc(messageId);

        Map<String, Object> thread = new LinkedHashMap<>();
        thread.put("message", msg);
        thread.put("replies", replies);
        return thread;
    }
}
