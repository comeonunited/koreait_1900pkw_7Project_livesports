package com.kiwoong.sports.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.kiwoong.sports.dto.Korea_K1_AttachFileDto;
import com.kiwoong.sports.dto.Korea_K1_BoardDto;
import com.kiwoong.sports.mapper.Korea_K1_AttachFileMapper;
import com.kiwoong.sports.mapper.Korea_K1_BoardMapper;

import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
public class Korea_K1_BoardRepository {

    @Autowired
    private Korea_K1_BoardMapper mapper;
    
    @Autowired
    private Korea_K1_AttachFileMapper fmapper;
    
    // getList
    public List<Korea_K1_BoardDto> getList() {
        return mapper.getList();
    }
    
    public List<Korea_K1_BoardDto> getListWithKey(String type, String keyword) {
        return mapper.getListWithKey(type, keyword);
    }
    
    // register(insert)
    public int register(Korea_K1_BoardDto board) {
        int result = mapper.insertSelectKey(board);
        if(board.getAttachList() == null) {
            return result;
        }
        else {
            board.getAttachList().forEach(attach -> {
                attach.setBno(board.getBno());
                fmapper.insert(attach);
            });
            return result;
        }
    }
    
    // modify(update)
    public int modify(Korea_K1_BoardDto board) {
        return mapper.update(board);
    }
    
    // read(get)
    public Korea_K1_BoardDto read(Long bno) {
        return mapper.get(bno);
    }
    
    // remove(delete)
    public int remove(Long bno) {
        return mapper.delete(bno);
    }
    
    // get Attach File
    public List<Korea_K1_AttachFileDto> getAttachList(Long bno) {
        log.info("Get Attach List : bno = " + bno);
        
        return fmapper.findByBno(bno);
    }
}