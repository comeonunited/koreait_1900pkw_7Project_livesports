package com.kiwoong.sports.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.kiwoong.sports.dto.Korea_K1_ReplyDto;
import com.kiwoong.sports.mapper.Korea_K1_ReplyMapper;

import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
public class Korea_K1_ReplyRepository {

    @Autowired
    private Korea_K1_ReplyMapper mapper;
    
    // 댓글 등록
    public int register(Korea_K1_ReplyDto reply) {
        return mapper.insert(reply);
    }
    
    // 댓글 개별 조회
    public Korea_K1_ReplyDto get(Long rno) {
        return mapper.read(rno);
    }
    
    // 댓글 수정
    public int modify(Korea_K1_ReplyDto reply) {
        return mapper.update(reply);
    }
    
    // 댓글 삭제
    public int remove(Long rno) {
        return mapper.delete(rno);
    }
    
    // 특정 게시글에 달린 댓글 리스트 조회
    public List<Korea_K1_ReplyDto> getList(Long bno){
        return mapper.getList(bno);
    }
}