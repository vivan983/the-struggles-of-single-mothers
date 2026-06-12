package com.tsosm.service;

import com.tsosm.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Year;

@Service
@RequiredArgsConstructor
public class StoryIdGenerator {

    private final SubmissionRepository submissionRepository;

    @Transactional
    public String generateStoryId() {
        String yearPrefix = String.valueOf(Year.now().getValue());
        int maxSeq = submissionRepository.findMaxSequenceForYear(yearPrefix);
        int nextSeq = maxSeq + 1;
        return String.format("SSM-%s-%04d", yearPrefix, nextSeq);
    }
}
