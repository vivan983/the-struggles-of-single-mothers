package com.tsosm.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "advertisement_statistics")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class AdvertisementStatistic {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "advertisement_id", nullable = false)
    private Long advertisementId;

    @Column(nullable = false)
    private LocalDate date;

    @Builder.Default
    private Integer clicks = 0;

    @Builder.Default
    private Integer impressions = 0;
}
