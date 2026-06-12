package com.tsosm.repository;

import com.tsosm.model.Advertisement;
import com.tsosm.model.enums.AdStatus;
import com.tsosm.model.enums.AdType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface AdvertisementRepository extends JpaRepository<Advertisement, Long> {
    List<Advertisement> findByIsActiveTrue();
    List<Advertisement> findByIsActiveTrueAndStartDateLessThanEqualAndEndDateGreaterThanEqual(LocalDate now1, LocalDate now2);
    List<Advertisement> findByStatus(AdStatus status);
    List<Advertisement> findByAdType(AdType type);
    long countByStatus(AdStatus status);

    @Query("SELECT a FROM Advertisement a WHERE a.status = 'ACTIVE' AND a.startDate <= :now AND (a.endDate IS NULL OR a.endDate >= :now)")
    List<Advertisement> findCurrentlyActive(@org.springframework.data.repository.query.Param("now") LocalDate now);
}
