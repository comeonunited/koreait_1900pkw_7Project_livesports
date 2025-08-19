package com.kiwoong.sports.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.kiwoong.sports.dto.Korea_K1_ReplyDto;

@Mapper
public interface Korea_K1_ReplyMapper {
    // 댓글 등록
    public int insert(Korea_K1_ReplyDto reply);
    
    // 댓글 조회
    public Korea_K1_ReplyDto read(Long rno);
    
    // 댓글 수정
    public int update(Korea_K1_ReplyDto reply);
    
    // 댓글 삭제
    public int delete(Long rno);
    
    // 댓글 리스트
    public List<Korea_K1_ReplyDto> getList(Long bno);
}