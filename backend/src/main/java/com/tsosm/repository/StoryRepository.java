package com.tsosm.repository;

import com.tsosm.model.Story;
import com.tsosm.model.enums.StoryCategory;
import com.tsosm.model.enums.StoryStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface StoryRepository extends JpaRepository<Story, Long> {

    // Non-deleted queries
    @Query("SELECT s FROM Story s WHERE s.deletedAt IS NULL")
    Page<Story> findAllActive(Pageable pageable);

    // Deleted (trash) queries
    @Query("SELECT s FROM Story s WHERE s.deletedAt IS NOT NULL")
    Page<Story> findAllDeleted(Pageable pageable);

    @Query("SELECT s FROM Story s WHERE s.deletedAt IS NOT NULL AND s.deletedAt < :cutoff")
    List<Story> findDeletedOlderThan(@Param("cutoff") LocalDateTime cutoff);

    Optional<Story> findBySlug(String slug);
    Optional<Story> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT s FROM Story s WHERE s.storyId = :storyId AND s.deletedAt IS NULL")
    Optional<Story> findByStoryId(@Param("storyId") String storyId);

    @Query("SELECT s FROM Story s WHERE s.status = :status AND s.deletedAt IS NULL")
    Page<Story> findByStatus(@Param("status") StoryStatus status, Pageable pageable);

    @Query("SELECT s FROM Story s WHERE s.status = :status AND s.category = :category AND s.deletedAt IS NULL")
    Page<Story> findByStatusAndCategory(@Param("status") StoryStatus status,
                                         @Param("category") StoryCategory category, Pageable pageable);

    List<Story> findByIsFeaturedAndStatus(Boolean isFeatured, StoryStatus status);
    List<Story> findByIsSuccessStoryAndStatus(Boolean isSuccessStory, StoryStatus status);
    List<Story> findByPinnedToHomepageAndStatus(Boolean pinned, StoryStatus status);

    @Query(value = "SELECT * FROM stories WHERE status = 'PUBLISHED' AND deleted_at IS NULL "
            + "AND MATCH(title, content, excerpt) AGAINST(:keyword IN BOOLEAN MODE)",
           countQuery = "SELECT count(*) FROM stories WHERE status = 'PUBLISHED' AND deleted_at IS NULL "
                   + "AND MATCH(title, content, excerpt) AGAINST(:keyword IN BOOLEAN MODE)",
           nativeQuery = true)
    Page<Story> searchPublished(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT s FROM Story s WHERE s.status = 'PUBLISHED' AND s.authorCountry = :country AND s.deletedAt IS NULL")
    Page<Story> findByCountry(@Param("country") String country, Pageable pageable);

    long countByStatus(StoryStatus status);
    long countByIsFeaturedAndStatus(Boolean isFeatured, StoryStatus status);
    long countByIsSuccessStoryAndStatus(Boolean isSuccessStory, StoryStatus status);

    @Query("SELECT COUNT(s) FROM Story s WHERE s.status = :status AND s.deletedAt IS NULL")
    long countActiveByStatus(@Param("status") StoryStatus status);

    @Query("SELECT s FROM Story s WHERE s.deletedAt IS NULL ORDER BY s.createdAt DESC")
    List<Story> findRecentStories(Pageable pageable);

    // Adjacent stories for navigation (previous/next by publishedAt)
    @Query(value = "SELECT * FROM stories WHERE status = 'PUBLISHED' AND deleted_at IS NULL AND published_at < :publishedAt ORDER BY published_at DESC LIMIT 1",
           nativeQuery = true)
    Optional<Story> findPreviousStory(@Param("publishedAt") LocalDateTime publishedAt);

    @Query(value = "SELECT * FROM stories WHERE status = 'PUBLISHED' AND deleted_at IS NULL AND published_at > :publishedAt ORDER BY published_at ASC LIMIT 1",
           nativeQuery = true)
    Optional<Story> findNextStory(@Param("publishedAt") LocalDateTime publishedAt);

    // Related stories by category (excluding current slug)
    @Query("SELECT s FROM Story s WHERE s.status = 'PUBLISHED' AND s.category = :category AND s.slug <> :excludeSlug AND s.deletedAt IS NULL ORDER BY s.publishedAt DESC")
    List<Story> findRelatedByCategory(@Param("category") StoryCategory category,
                                       @Param("excludeSlug") String excludeSlug, Pageable pageable);

    // Enhanced admin search with multiple filters
    @Query("SELECT s FROM Story s WHERE s.deletedAt IS NULL AND "
            + "(:status IS NULL OR s.status = :status) AND "
            + "(:search IS NULL OR LOWER(s.title) LIKE LOWER(CONCAT('%', :search, '%')) "
            + "OR LOWER(s.authorName) LIKE LOWER(CONCAT('%', :search, '%')) "
            + "OR LOWER(s.authorCountry) LIKE LOWER(CONCAT('%', :search, '%')) "
            + "OR LOWER(s.storyId) LIKE LOWER(CONCAT('%', :search, '%'))) "
            + "ORDER BY s.createdAt DESC")
    Page<Story> searchAdmin(@Param("status") StoryStatus status,
                             @Param("search") String search, Pageable pageable);

    // Bulk status update
    @Modifying
    @Query("UPDATE Story s SET s.status = :status, s.updatedAt = CURRENT_TIMESTAMP WHERE s.id IN :ids")
    int bulkUpdateStatus(@Param("ids") List<Long> ids, @Param("status") StoryStatus status);

    // Bulk soft delete
    @Modifying
    @Query("UPDATE Story s SET s.deletedAt = CURRENT_TIMESTAMP, s.deletedBy = :userId WHERE s.id IN :ids")
    int bulkSoftDelete(@Param("ids") List<Long> ids, @Param("userId") Long userId);

    // Bulk feature toggle
    @Modifying
    @Query("UPDATE Story s SET s.isFeatured = :featured WHERE s.id IN :ids")
    int bulkSetFeatured(@Param("ids") List<Long> ids, @Param("featured") Boolean featured);

    // Permanent delete old soft-deleted records
    @Modifying
    @Query("DELETE FROM Story s WHERE s.deletedAt IS NOT NULL AND s.deletedAt < :cutoff")
    int permanentDeleteOlderThan(@Param("cutoff") LocalDateTime cutoff);
}
