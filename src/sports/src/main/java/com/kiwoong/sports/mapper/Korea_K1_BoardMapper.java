package com.kiwoong.sports.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.kiwoong.sports.dto.Korea_K1_BoardDto;

@Mapper
public interface Korea_K1_BoardMapper {
		public int insert(Korea_K1_BoardDto dto);
		public int insertSelectKey(Korea_K1_BoardDto dto);
		
		public List<Korea_K1_BoardDto> getList();
		public List<Korea_K1_BoardDto> getListWithKey(String type, String keyword);
		
		public Korea_K1_BoardDto get(Long bno);
		
		public int delete(Long bno);
		
		public int update(Korea_K1_BoardDto board);
}