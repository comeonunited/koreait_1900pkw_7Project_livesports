package com.kiwoong.sports.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kiwoong.sports.dto.FootballLiverankmoreInternationalEurope;
import com.kiwoong.sports.repository.FootballLiverankmoreInternationalEuropeRepository;

@Service
public class FootballLiverankmoreInternationalEuropeService {

    @Autowired
    private FootballLiverankmoreInternationalEuropeRepository repository;

    public List<FootballLiverankmoreInternationalEurope> getAllEuropeLeagues() {
        return repository.findAll();
    }
}