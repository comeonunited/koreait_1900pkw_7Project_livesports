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
@Table(name = "football_liveranksmore_domestic_details")
@Getter @Setter @NoArgsConstructor
public class FootballLiverankmoreDomestic {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String leagueName; // DB의 league_name과 매핑
    private String info;
    private String referenceUrl; // DB의 reference_url과 매핑
    private String notes;
    private String imageUrl; // DB의 image_url과 매핑
}