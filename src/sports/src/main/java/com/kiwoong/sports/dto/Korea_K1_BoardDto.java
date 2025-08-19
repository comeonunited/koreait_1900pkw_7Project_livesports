package com.kiwoong.sports.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class Korea_K1_BoardDto {
    private Long bno;
    private String title;
    private String content;
    private String writer;
    private LocalDateTime regdate;
    private LocalDateTime updatedate;
    
    private List<Korea_K1_AttachFileDto> attachList;
}
