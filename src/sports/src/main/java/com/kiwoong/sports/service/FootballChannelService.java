package com.kiwoong.sports.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kiwoong.sports.dto.FootballChannel;
import com.kiwoong.sports.repository.FootballChannelRepository;

@Service
public class FootballChannelService {

	@Autowired
	private FootballChannelRepository footballChannelRepository;
	
	public List<FootballChannel> getAllFootballChannels() {
		return footballChannelRepository.findAll();
	}
}
