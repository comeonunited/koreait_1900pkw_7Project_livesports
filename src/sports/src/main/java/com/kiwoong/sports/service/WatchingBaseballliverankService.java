package com.kiwoong.sports.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kiwoong.sports.dto.WatchingBaseballliverank;
import com.kiwoong.sports.repository.WatchingBaseballliverankRepository;

@Service
public class WatchingBaseballliverankService {

    @Autowired
    private WatchingBaseballliverankRepository watchingBaseballliverankRepository;

    // 테이블의 모든 데이터를 조회하는 메서드
    public List<WatchingBaseballliverank> getAllBaseballLiveRanksDetails() { // 메서드명 변경 (좀 더 명확하게)
        return watchingBaseballliverankRepository.findAll();
    }
}