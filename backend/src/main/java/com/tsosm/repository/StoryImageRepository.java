package com.tsosm.repository;

import com.tsosm.model.StoryImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StoryImageRepository extends JpaRepository<StoryImage, Long> {
    List<StoryImage> findByStoryIdOrderBySortOrder(Long storyId);
}
