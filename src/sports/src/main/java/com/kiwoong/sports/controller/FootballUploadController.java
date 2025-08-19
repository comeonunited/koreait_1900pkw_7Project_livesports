package com.kiwoong.sports.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.kiwoong.sports.dto.Korea_K1_AttachFileDto;

import lombok.extern.slf4j.Slf4j;
import net.coobird.thumbnailator.Thumbnailator;

@Controller
@Slf4j
public class FootballUploadController {

    private final String uploadRoot = "D:/koreaIT_java/upload";

    @PostMapping(value="/uploadAjaxPost", produces=MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public List<Korea_K1_AttachFileDto> uploadAjaxPost(MultipartFile[] uploadFile) {
        List<Korea_K1_AttachFileDto> fileList = new ArrayList<>();

        File uploadPath = new File(uploadRoot, getFolder());
        if (!uploadPath.exists()) uploadPath.mkdirs();

        for (MultipartFile f : uploadFile) {
            log.info("업로드 파일명: " + f.getOriginalFilename());
            log.info("파일 사이즈: " + f.getSize());

            String originalFileName = f.getOriginalFilename();
            UUID uuid = UUID.randomUUID();
            String storedFileName = uuid.toString() + "_" + originalFileName;

            File saveFile = new File(uploadPath, storedFileName);

            Korea_K1_AttachFileDto attach = new Korea_K1_AttachFileDto();
            attach.setFileName(originalFileName);
            attach.setUuid(uuid.toString());
            attach.setUploadPath(getFolder());

            try {
                f.transferTo(saveFile);

                if (checkImageType(saveFile)) {
                    attach.setImage(true);
                    try (FileOutputStream thumbnail = new FileOutputStream(new File(uploadPath, "s_" + storedFileName))) {
                        Thumbnailator.createThumbnail(f.getInputStream(), thumbnail, 100, 100);
                    }
                } else {
                    attach.setImage(false);
                }

                fileList.add(attach);
            } catch (Exception e) {
                log.error("파일 업로드 중 오류 발생: " + e.getMessage());
            }
        }

        return fileList;
    }

    private String getFolder() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
        return sdf.format(new Date());
    }

    private boolean checkImageType(File file) {
        try {
            String contentType = Files.probeContentType(file.toPath());
            log.info("파일 타입: " + contentType);
            return contentType != null && contentType.startsWith("image");
        } catch (Exception e) {
            log.error("이미지 타입 확인 실패: " + e.getMessage());
        }
        return false;
    }
}