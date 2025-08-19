package com.kiwoong.sports.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kiwoong.sports.dto.FootballLiverankmoreDomestic;

public interface FootballLiverankmoreDomesticRepository 
	extends JpaRepository<FootballLiverankmoreDomestic, Long> {
// 기본 CRUD 메서드 자동 제공
}