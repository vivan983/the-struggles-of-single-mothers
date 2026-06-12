package com.tsosm.repository;

import com.tsosm.model.Submission;
import com.tsosm.model.enums.SubmissionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    Optional<Submission> findByStoryId(String storyId);

    Page<Submission> findByStatus(SubmissionStatus status, Pageable pageable);

    @Query("SELECT s FROM Submission s WHERE s.status = :status AND s.deletedAt IS NULL")
    Page<Submission> findByStatusAndDeletedAtIsNull(@Param("status") SubmissionStatus status, Pageable pageable);

    @Query("SELECT s FROM Submission s WHERE s.deletedAt IS NULL")
    Page<Submission> findAllActive(Pageable pageable);

    long countByStatus(SubmissionStatus status);

    Page<Submission> findByEmailOrderByCreatedAtDesc(String email, Pageable pageable);

    @Query("SELECT COALESCE(MAX(CAST(SUBSTRING(s.storyId, 9) AS integer)), 0) FROM Submission s WHERE s.storyId LIKE CONCAT('SSM-', :yearPrefix, '-%')")
    int findMaxSequenceForYear(@Param("yearPrefix") String yearPrefix);
}
