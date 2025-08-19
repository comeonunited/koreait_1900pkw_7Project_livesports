package com.kiwoong.sports.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kiwoong.sports.dto.FootballLiverankmoreInternationalOther;
import com.kiwoong.sports.repository.FootballLiverankmoreInternationalOtherRepository;

@Service
public class FootballLiverankmoreInternationalOtherService {

    @Autowired
    private FootballLiverankmoreInternationalOtherRepository repository;

    public List<FootballLiverankmoreInternationalOther> getAllOtherLeagues() {
        return repository.findAll();
    }
}