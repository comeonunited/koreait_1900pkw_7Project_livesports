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
@Table(name = "football_channels")
@Getter
@Setter
@NoArgsConstructor
public class FootballChannel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String channelName;
    private String info;
    private String referenceUrl;
    private String notes; // ⭐ 새로 추가된 필드 ⭐

    // Lombok을 사용하지 않는다면, 여기에 notes에 대한 getter/setter를 직접 추가해야 합니다.
}
