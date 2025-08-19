package com.kiwoong.sports.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kiwoong.sports.dto.Korea_K1_ReplyDto;
import com.kiwoong.sports.repository.Korea_K1_ReplyRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/replies")
@RequiredArgsConstructor
@Slf4j
public class FootballReplyController {

    private final Korea_K1_ReplyRepository replyRepository;

    // 댓글 등록
    @PostMapping(value = "/new", 
                consumes = MediaType.APPLICATION_JSON_VALUE, 
                produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> register(@RequestBody Korea_K1_ReplyDto replyDto) {
        log.info("댓글 등록: " + replyDto);
        
        try {
            replyRepository.register(replyDto);
            return new ResponseEntity<>("SUCCESS", HttpStatus.OK);
        } catch (Exception e) {
            log.error("댓글 등록 실패: " + e.getMessage());
            return new ResponseEntity<>("FAIL", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 특정 게시글의 댓글 목록 조회
    @GetMapping(value = "/pages/{bno}", 
               produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Korea_K1_ReplyDto>> getList(@PathVariable("bno") Long bno) {
        log.info("게시글 " + bno + "번의 댓글 목록 조회");
        
        List<Korea_K1_ReplyDto> replies = replyRepository.getList(bno);
        return new ResponseEntity<>(replies, HttpStatus.OK);
    }

    // 댓글 조회 (단일)
    @GetMapping(value = "/{rno}", 
               produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Korea_K1_ReplyDto> get(@PathVariable("rno") Long rno) {
        log.info("댓글 " + rno + "번 조회");
        
        Korea_K1_ReplyDto reply = replyRepository.get(rno);
        if (reply != null) {
            return new ResponseEntity<>(reply, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 댓글 삭제
    @DeleteMapping(value = "/{rno}", 
                 produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> remove(@PathVariable("rno") Long rno) {
        log.info("댓글 " + rno + "번 삭제");
        
        try {
            replyRepository.remove(rno);
            return new ResponseEntity<>("SUCCESS", HttpStatus.OK);
        } catch (Exception e) {
            log.error("댓글 삭제 실패: " + e.getMessage());
            return new ResponseEntity<>("FAIL", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 댓글 수정
    @PutMapping(value = "/{rno}", 
               consumes = MediaType.APPLICATION_JSON_VALUE, 
               produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> modify(@PathVariable("rno") Long rno, 
                                        @RequestBody Korea_K1_ReplyDto replyDto) {
        log.info("댓글 " + rno + "번 수정");
        log.info("수정 내용: " + replyDto);
        
        replyDto.setRno(rno); // URL의 rno 값을 DTO에 설정

        try {
            replyRepository.modify(replyDto);
            return new ResponseEntity<>("SUCCESS", HttpStatus.OK);
        } catch (Exception e) {
            log.error("댓글 수정 실패: " + e.getMessage());
            return new ResponseEntity<>("FAIL", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}