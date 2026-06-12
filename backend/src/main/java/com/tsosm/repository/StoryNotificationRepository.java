package com.tsosm.repository;

import com.tsosm.model.StoryNotification;
import com.tsosm.model.enums.NotificationType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoryNotificationRepository extends JpaRepository<StoryNotification, Long> {
    Page<StoryNotification> findByRecipientEmailOrderByCreatedAtDesc(String email, Pageable pageable);
    List<StoryNotification> findByStoryIdOrderByCreatedAtDesc(String storyId);
    List<StoryNotification> findByIsReadFalseOrderByCreatedAtDesc();
    long countByIsReadFalse();
    Page<StoryNotification> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
