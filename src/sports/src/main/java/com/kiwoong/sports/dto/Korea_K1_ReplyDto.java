package com.kiwoong.sports.dto;

import lombok.Data;

@Data
public class Korea_K1_ReplyDto {
    private Long rno;
    private Long bno;
    
    private String reply;
    private String replier;
    private String replyDate;
    private String updateDate;
}