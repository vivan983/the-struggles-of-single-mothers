package com.tsosm.controller;

import com.tsosm.dto.response.ApiResponse;
import com.tsosm.model.SuccessStory;
import com.tsosm.repository.SuccessStoryRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Success Stories", description = "Success story management endpoints")
public class SuccessStoryController {

    private final SuccessStoryRepository successStoryRepository;

    @GetMapping("/admin/success-stories")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<List<SuccessStory>> getAll() {
        return ResponseEntity.ok(successStoryRepository.findAll());
    }

    @GetMapping("/admin/success-stories/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<SuccessStory> getById(@PathVariable Long id) {
        return successStoryRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/admin/success-stories/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<ApiResponse<SuccessStory>> update(
            @PathVariable Long id, @RequestBody SuccessStory request) {
        SuccessStory existing = successStoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
        existing.setAchievementType(request.getAchievementType());
        existing.setAchievementSummary(request.getAchievementSummary());
        existing.setBeforeSituation(request.getBeforeSituation());
        existing.setAfterSituation(request.getAfterSituation());
        existing.setKeyTakeaways(request.getKeyTakeaways());
        SuccessStory saved = successStoryRepository.save(existing);
        return ResponseEntity.ok(ApiResponse.<SuccessStory>builder()
                .success(true).message("Updated").data(saved).build());
    }

    @DeleteMapping("/admin/success-stories/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'EDITOR')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        successStoryRepository.deleteById(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Deleted").build());
    }
}
