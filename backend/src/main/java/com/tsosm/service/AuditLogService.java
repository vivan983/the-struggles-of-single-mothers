package com.tsosm.service;

import com.tsosm.model.AuditLog;
import com.tsosm.repository.AuditLogRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    @Transactional
    public void log(Long userId, String action, String entityType, Long entityId,
                    String oldValues, String newValues, HttpServletRequest request) {
        AuditLog logEntry = AuditLog.builder()
                .userId(userId)
                .action(action)
                .entityType(entityType)
                .entityId(entityId)
                .oldValues(oldValues)
                .newValues(newValues)
                .ipAddress(request != null ? request.getRemoteAddr() : null)
                .userAgent(request != null ? request.getHeader("User-Agent") : null)
                .build();
        auditLogRepository.save(logEntry);
        log.debug("Audit log: {} {} {} by user {}", action, entityType, entityId, userId);
    }

    @Transactional
    public void log(Long userId, String action, String entityType, Long entityId,
                    String oldValues, String newValues) {
        log(userId, action, entityType, entityId, oldValues, newValues, null);
    }

    public Page<AuditLog> getAllLogs(int page, int size) {
        return auditLogRepository.findAllByOrderByCreatedAtDesc(PageRequest.of(page, size));
    }

    public List<AuditLog> getRecentActivity() {
        return auditLogRepository.findTop10ByOrderByCreatedAtDesc();
    }

    public Page<AuditLog> getLogsByUser(Long userId, int page, int size) {
        return auditLogRepository.findByUserIdOrderByCreatedAtDesc(userId, PageRequest.of(page, size));
    }

    public Page<AuditLog> getLogsByEntity(String entityType, Long entityId, int page, int size) {
        return auditLogRepository.findByEntityTypeAndEntityIdOrderByCreatedAtDesc(
                entityType, entityId, PageRequest.of(page, size));
    }
}
