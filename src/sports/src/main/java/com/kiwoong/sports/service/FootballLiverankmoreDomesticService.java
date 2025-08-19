package com.kiwoong.sports.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kiwoong.sports.dto.FootballLiverankmoreDomestic;
import com.kiwoong.sports.repository.FootballLiverankmoreDomesticRepository;

@Service
public class FootballLiverankmoreDomesticService {
    @Autowired
    private FootballLiverankmoreDomesticRepository repository;
    
    public List<FootballLiverankmoreDomestic> getAllDomesticLeagues() {
        return repository.findAll();
    }
}