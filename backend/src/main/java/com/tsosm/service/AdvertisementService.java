package com.tsosm.service;

import com.tsosm.dto.request.AdvertisementRequest;
import com.tsosm.model.Advertisement;
import com.tsosm.model.AdvertisementStatistic;
import com.tsosm.model.enums.AdStatus;
import com.tsosm.repository.AdvertisementRepository;
import com.tsosm.repository.AdvertisementStatisticRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdvertisementService {

    private final AdvertisementRepository adRepository;
    private final AdvertisementStatisticRepository adStatRepository;

    // ==================== Queries ====================

    public List<Advertisement> getActiveAds() { return adRepository.findByIsActiveTrue(); }
    public List<Advertisement> getAllAds() { return adRepository.findAll(); }
    public List<Advertisement> getByStatus(AdStatus status) { return adRepository.findByStatus(status); }

    // ==================== CRUD ====================

    @Transactional
    public Advertisement createAd(AdvertisementRequest req, Long userId) {
        AdStatus status = AdStatus.ACTIVE;
        if (req.getStartDate() != null && req.getStartDate().isAfter(LocalDate.now())) {
            status = AdStatus.SCHEDULED;
        }
        Advertisement ad = Advertisement.builder()
                .title(req.getTitle()).campaignName(req.getCampaignName())
                .adType(req.getAdType()).headline(req.getHeadline())
                .subheadline(req.getSubheadline()).description(req.getDescription())
                .ctaText(req.getCtaText()).imageUrl(req.getImageUrl())
                .targetUrl(req.getTargetUrl()).placement(req.getPlacement())
                .startDate(req.getStartDate()).endDate(req.getEndDate())
                .isActive(req.getIsActive()).status(status)
                .sponsorName(req.getSponsorName()).sponsorLogo(req.getSponsorLogo())
                .sponsorWebsite(req.getSponsorWebsite()).sponsorNotes(req.getSponsorNotes())
                .createdBy(userId).build();
        return adRepository.save(ad);
    }

    @Transactional
    public Advertisement updateAd(Long id, AdvertisementRequest req) {
        Advertisement ad = adRepository.findById(id).orElseThrow(() -> new RuntimeException("Ad not found"));
        ad.setTitle(req.getTitle()); ad.setCampaignName(req.getCampaignName());
        ad.setAdType(req.getAdType()); ad.setHeadline(req.getHeadline());
        ad.setSubheadline(req.getSubheadline()); ad.setDescription(req.getDescription());
        ad.setCtaText(req.getCtaText()); ad.setImageUrl(req.getImageUrl());
        ad.setTargetUrl(req.getTargetUrl()); ad.setPlacement(req.getPlacement());
        ad.setStartDate(req.getStartDate()); ad.setEndDate(req.getEndDate());
        ad.setIsActive(req.getIsActive());
        ad.setSponsorName(req.getSponsorName()); ad.setSponsorLogo(req.getSponsorLogo());
        ad.setSponsorWebsite(req.getSponsorWebsite()); ad.setSponsorNotes(req.getSponsorNotes());
        return adRepository.save(ad);
    }

    @Transactional
    public Advertisement duplicateAd(Long id, Long userId) {
        Advertisement orig = adRepository.findById(id).orElseThrow(() -> new RuntimeException("Ad not found"));
        Advertisement copy = Advertisement.builder()
                .title(orig.getTitle() + " (Copy)").campaignName(orig.getCampaignName())
                .adType(orig.getAdType()).headline(orig.getHeadline())
                .subheadline(orig.getSubheadline()).description(orig.getDescription())
                .ctaText(orig.getCtaText()).imageUrl(orig.getImageUrl())
                .targetUrl(orig.getTargetUrl()).placement(orig.getPlacement())
                .startDate(LocalDate.now()).endDate(orig.getEndDate())
                .isActive(false).status(AdStatus.PAUSED)
                .sponsorName(orig.getSponsorName()).sponsorLogo(orig.getSponsorLogo())
                .sponsorWebsite(orig.getSponsorWebsite()).sponsorNotes(orig.getSponsorNotes())
                .createdBy(userId).build();
        return adRepository.save(copy);
    }

    @Transactional
    public Advertisement updateStatus(Long id, AdStatus status) {
        Advertisement ad = adRepository.findById(id).orElseThrow(() -> new RuntimeException("Ad not found"));
        ad.setStatus(status);
        if (status == AdStatus.ACTIVE) ad.setIsActive(true);
        if (status == AdStatus.PAUSED || status == AdStatus.ARCHIVED || status == AdStatus.EXPIRED) ad.setIsActive(false);
        return adRepository.save(ad);
    }

    @Transactional
    public void deleteAd(Long id) { adRepository.deleteById(id); }

    // ==================== Tracking ====================

    @Transactional
    public void trackClick(Long id) {
        Advertisement ad = adRepository.findById(id).orElse(null);
        if (ad != null) { ad.setClicksCount(ad.getClicksCount() + 1); adRepository.save(ad); updateDailyStat(id, LocalDate.now(), 1, 0); }
    }

    @Transactional
    public void trackImpression(Long id) {
        Advertisement ad = adRepository.findById(id).orElse(null);
        if (ad != null) { ad.setImpressionsCount(ad.getImpressionsCount() + 1); adRepository.save(ad); updateDailyStat(id, LocalDate.now(), 0, 1); }
    }

    private void updateDailyStat(Long adId, LocalDate date, int clicks, int impressions) {
        AdvertisementStatistic stat = adStatRepository.findByAdvertisementIdAndDate(adId, date)
                .orElse(AdvertisementStatistic.builder().advertisementId(adId).date(date).clicks(0).impressions(0).build());
        stat.setClicks(stat.getClicks() + clicks);
        stat.setImpressions(stat.getImpressions() + impressions);
        adStatRepository.save(stat);
    }

    // ==================== Analytics ====================

    public Map<String, Object> getDashboardStats() {
        List<Advertisement> all = adRepository.findAll();
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("activeCount", all.stream().filter(a -> a.getStatus() == AdStatus.ACTIVE).count());
        stats.put("scheduledCount", all.stream().filter(a -> a.getStatus() == AdStatus.SCHEDULED).count());
        stats.put("expiredCount", all.stream().filter(a -> a.getStatus() == AdStatus.EXPIRED || (a.getEndDate() != null && a.getEndDate().isBefore(LocalDate.now()) && a.getStatus() != AdStatus.ARCHIVED)).count());
        stats.put("totalViews", all.stream().mapToLong(Advertisement::getImpressionsCount).sum());
        stats.put("totalClicks", all.stream().mapToLong(Advertisement::getClicksCount).sum());
        stats.put("totalCampaigns", all.size());
        stats.put("activeCampaigns", all.stream().filter(a -> a.getCampaignName() != null && !a.getCampaignName().isBlank()).map(Advertisement::getCampaignName).distinct().count());
        return stats;
    }

    public List<Map<String, Object>> getTopCampaigns(int limit) {
        return adRepository.findAll().stream()
                .filter(a -> a.getImpressionsCount() > 0)
                .sorted((a, b) -> Long.compare(b.getClicksCount(), a.getClicksCount()))
                .limit(limit)
                .map(a -> {
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("id", a.getId()); m.put("title", a.getTitle()); m.put("campaignName", a.getCampaignName());
                    m.put("clicks", a.getClicksCount()); m.put("impressions", a.getImpressionsCount());
                    double ctr = a.getImpressionsCount() > 0 ? (a.getClicksCount() * 100.0 / a.getImpressionsCount()) : 0;
                    m.put("ctr", Math.round(ctr * 100.0) / 100.0);
                    long days = a.getStartDate() != null ? ChronoUnit.DAYS.between(a.getStartDate(), a.getEndDate() != null && a.getEndDate().isBefore(LocalDate.now()) ? a.getEndDate() : LocalDate.now()) : 0;
                    m.put("activeDays", Math.max(days, 1));
                    return m;
                }).collect(Collectors.toList());
    }

    // ==================== Auto-expiration ====================

    @Transactional
    public void checkExpirations() {
        List<Advertisement> active = adRepository.findByStatus(AdStatus.ACTIVE);
        for (Advertisement ad : active) {
            if (ad.getEndDate() != null && ad.getEndDate().isBefore(LocalDate.now())) {
                ad.setStatus(AdStatus.EXPIRED); ad.setIsActive(false); adRepository.save(ad);
            }
        }
        List<Advertisement> scheduled = adRepository.findByStatus(AdStatus.SCHEDULED);
        for (Advertisement ad : scheduled) {
            if (ad.getStartDate() != null && !ad.getStartDate().isAfter(LocalDate.now())) {
                ad.setStatus(AdStatus.ACTIVE); ad.setIsActive(true); adRepository.save(ad);
            }
        }
    }
}
