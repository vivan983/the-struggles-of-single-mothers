package com.tsosm.repository;

import com.tsosm.model.SuccessStory;
import com.tsosm.model.enums.AchievementType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SuccessStoryRepository extends JpaRepository<SuccessStory, Long> {
    Page<SuccessStory> findAll(Pageable pageable);
    List<SuccessStory> findByAchievementType(AchievementType achievementType);
}
