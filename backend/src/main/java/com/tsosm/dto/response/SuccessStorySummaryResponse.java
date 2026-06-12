package com.tsosm.dto.response;

import com.tsosm.model.enums.AchievementType;
import lombok.*;

@Getter @Setter
@Builder
@NoArgsConstructor @AllArgsConstructor
public class SuccessStorySummaryResponse {
    private Long id;
    private Long storyId;
    private AchievementType achievementType;
    private String achievementSummary;
    private String keyTakeaways;
}
