package com.kiwoong.sports.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kiwoong.sports.dto.Korea_K1_BoardDto;
import com.kiwoong.sports.repository.Korea_K1_BoardRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Korea_K1_BoardServiceImpl implements Korea_K1_BoardService {

    private final Korea_K1_BoardRepository repository;
    
    @Override
    public List<Korea_K1_BoardDto> getList() {
        return repository.getList();
    }
    
    @Override
    public List<Korea_K1_BoardDto> getListWithKey(String type, String keyword) {
        return repository.getListWithKey(type, keyword);
    }
    
    @Override
    public Korea_K1_BoardDto read(Long bno) {
        return repository.read(bno);
    }
    
    @Override
    public Long register(Korea_K1_BoardDto board) {
        return (long) repository.register(board);
    }
    
    @Override
    public boolean modify(Korea_K1_BoardDto board) {
        return repository.modify(board) > 0;
    }
    
    @Override
    public boolean remove(Long bno) {
        return repository.remove(bno) > 0;
    }
}