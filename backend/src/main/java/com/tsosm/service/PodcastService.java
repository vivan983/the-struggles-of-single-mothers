package com.tsosm.service;

import com.tsosm.dto.request.PodcastEpisodeRequest;
import com.tsosm.dto.response.PagedResponse;
import com.tsosm.dto.response.PodcastEpisodeResponse;
import com.tsosm.exception.BadRequestException;
import com.tsosm.exception.ResourceNotFoundException;
import com.tsosm.model.PodcastEpisode;
import com.tsosm.repository.PodcastEpisodeRepository;
import com.tsosm.util.SlugUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PodcastService {

    private final PodcastEpisodeRepository podcastRepository;

    public PagedResponse<PodcastEpisodeResponse> getEpisodes(int page, int size, String category) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("publishedAt").descending());
        Page<PodcastEpisode> episodePage;

        if (category != null && !category.isEmpty()) {
            episodePage = podcastRepository.findByCategory(category, pageable);
        } else {
            episodePage = podcastRepository.findAllByOrderByPublishedAtDesc(pageable);
        }

        return PagedResponse.<PodcastEpisodeResponse>builder()
                .content(episodePage.getContent().stream().map(this::mapToResponse).collect(Collectors.toList()))
                .page(episodePage.getNumber()).size(episodePage.getSize())
                .totalElements(episodePage.getTotalElements()).totalPages(episodePage.getTotalPages())
                .last(episodePage.isLast()).first(episodePage.isFirst())
                .build();
    }

    public PodcastEpisodeResponse getEpisodeBySlug(String slug) {
        PodcastEpisode episode = podcastRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("PodcastEpisode", "slug", slug));
        return mapToResponse(episode);
    }

    public PodcastEpisodeResponse getFeaturedEpisode() {
        PodcastEpisode episode = podcastRepository.findTopByIsFeaturedTrueOrderByPublishedAtDesc()
                .orElseThrow(() -> new ResourceNotFoundException("Featured episode not found"));
        return mapToResponse(episode);
    }

    @Transactional
    public PodcastEpisodeResponse createEpisode(PodcastEpisodeRequest request) {
        String slug = SlugUtil.toUniqueSlug(request.getTitle(),
                s -> podcastRepository.findBySlug(s).isPresent());

        PodcastEpisode episode = PodcastEpisode.builder()
                .title(request.getTitle()).slug(slug).description(request.getDescription())
                .youtubeVideoId(request.getYoutubeVideoId())
                .thumbnailUrl("https://img.youtube.com/vi/" + request.getYoutubeVideoId() + "/maxresdefault.jpg")
                .duration(request.getDuration()).episodeNumber(request.getEpisodeNumber())
                .seasonNumber(request.getSeasonNumber()).category(request.getCategory())
                .isFeatured(request.getIsFeatured()).publishedAt(LocalDateTime.now())
                .build();

        episode = podcastRepository.save(episode);
        return mapToResponse(episode);
    }

    @Transactional
    public PodcastEpisodeResponse updateEpisode(Long id, PodcastEpisodeRequest request) {
        PodcastEpisode episode = podcastRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PodcastEpisode", "id", id));
        episode.setTitle(request.getTitle());
        episode.setDescription(request.getDescription());
        episode.setYoutubeVideoId(request.getYoutubeVideoId());
        episode.setDuration(request.getDuration());
        episode.setEpisodeNumber(request.getEpisodeNumber());
        episode.setSeasonNumber(request.getSeasonNumber());
        episode.setCategory(request.getCategory());
        episode.setIsFeatured(request.getIsFeatured());
        episode = podcastRepository.save(episode);
        return mapToResponse(episode);
    }

    @Transactional
    public void deleteEpisode(Long id) {
        podcastRepository.deleteById(id);
    }

    private PodcastEpisodeResponse mapToResponse(PodcastEpisode ep) {
        return PodcastEpisodeResponse.builder()
                .id(ep.getId()).title(ep.getTitle()).slug(ep.getSlug())
                .description(ep.getDescription()).youtubeVideoId(ep.getYoutubeVideoId())
                .thumbnailUrl(ep.getThumbnailUrl()).duration(ep.getDuration())
                .episodeNumber(ep.getEpisodeNumber()).seasonNumber(ep.getSeasonNumber())
                .category(ep.getCategory()).isFeatured(ep.getIsFeatured())
                .publishedAt(ep.getPublishedAt()).createdAt(ep.getCreatedAt())
                .build();
    }
}
