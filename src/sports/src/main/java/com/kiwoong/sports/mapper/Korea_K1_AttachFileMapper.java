package com.kiwoong.sports.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.kiwoong.sports.dto.Korea_K1_AttachFileDto;

@Mapper
public interface Korea_K1_AttachFileMapper {
    public void insert(Korea_K1_AttachFileDto dto);
    public List<Korea_K1_AttachFileDto> findByBno(Long bno);
}