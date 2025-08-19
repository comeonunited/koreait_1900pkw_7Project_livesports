package com.kiwoong.sports.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kiwoong.sports.dto.BaseballChannel;

//JpaRepository<엔티티 타입, ID 타입>
public interface BaseballChannelRepository extends JpaRepository<BaseballChannel, Long> {
 // findAll(), findById(), save() 등 기본적인 CRUD 메서드를 Spring이 자동으로 제공합니다.
}
