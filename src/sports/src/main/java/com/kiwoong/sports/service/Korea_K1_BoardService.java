package com.kiwoong.sports.service;

import java.util.List;

import com.kiwoong.sports.dto.Korea_K1_BoardDto;

public interface Korea_K1_BoardService {
    
    List<Korea_K1_BoardDto> getList();
    
    List<Korea_K1_BoardDto> getListWithKey(String type, String keyword);
    
    Korea_K1_BoardDto read(Long bno);
    
    Long register(Korea_K1_BoardDto board);
    
    boolean modify(Korea_K1_BoardDto board);
    
    boolean remove(Long bno);
    
    // 필요시 추가 기능들
}