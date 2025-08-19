package com.kiwoong.sports.dto;

import lombok.Data;

@Data
public class Korea_K1_AttachFileDto {
    private String fileName;
    private String uploadPath;
    private String uuid;
    private boolean image;
    private Long bno;
}