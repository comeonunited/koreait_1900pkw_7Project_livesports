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
@Table(name = "baseball_liveranks_details") // DB 테이블명
@Getter
@Setter
@NoArgsConstructor
public class WatchingBaseballliverank {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String hompageName; // DB 컬럼: hompage_name
    private String info;
    private String referenceUrl; // DB 컬럼: reference_url
    private String notes;
    private String imageUrl;
}