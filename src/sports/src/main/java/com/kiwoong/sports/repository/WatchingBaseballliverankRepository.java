package com.kiwoong.sports.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kiwoong.sports.dto.WatchingBaseballliverank;

public interface WatchingBaseballliverankRepository extends JpaRepository<WatchingBaseballliverank, Long> {
    // JpaRepository를 상속받아 findAll(), findById() 등 기본적인 CRUD 메서드를 자동으로 제공받습니다.
}