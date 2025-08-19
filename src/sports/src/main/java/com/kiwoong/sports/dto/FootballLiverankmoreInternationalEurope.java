package com.kiwoong.sports.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "football_liveranksmore_internationaleurope_details")
@Getter
@Setter
@NoArgsConstructor
public class FootballLiverankmoreInternationalEurope {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String leagueName;
    private String info;
    private String referenceUrl;
    private String notes;
    private String imageUrl;
}
