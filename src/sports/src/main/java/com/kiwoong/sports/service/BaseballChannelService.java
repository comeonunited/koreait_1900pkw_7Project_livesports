package com.kiwoong.sports.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kiwoong.sports.dto.BaseballChannel;
import com.kiwoong.sports.repository.BaseballChannelRepository;

@Service
public class BaseballChannelService {

    @Autowired // BaseballChannelRepository 인스턴스를 주입받습니다.
    private BaseballChannelRepository baseballChannelRepository;

    public List<BaseballChannel> getAllBaseballChannels() {
        // Repository를 통해 DB의 모든 채널 데이터를 조회합니다.
        return baseballChannelRepository.findAll();
    }
}