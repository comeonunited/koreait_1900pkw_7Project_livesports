package com.kiwoong.sports.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.kiwoong.sports.dto.Korea_K1_AttachFileDto;
import com.kiwoong.sports.dto.Korea_K1_BoardDto;
import com.kiwoong.sports.repository.Korea_K1_BoardRepository;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class FootballBoardController {

    @Autowired
    private Korea_K1_BoardRepository repository;

    // 국내축구 선택 페이지
    @GetMapping("/football/footballboard/domestic")
    public String domesticBoardSelection() {
        return "football_domestic_selection"; // 위 HTML 파일명 (football_domestic_selection.html)
    }

    // 한국 게시판 페이지
    /*@GetMapping("/football/footballboard/domestic/korea")
    public String koreaBoard(Model model) {
        // TODO: 한국 게시판 관련 데이터 조회 후 모델에 추가
        return "football_domestic_korea"; // 한국 게시판 템플릿명
    }*/

    // 아시아 게시판 페이지
    @GetMapping("/football/footballboard/domestic/asia")
    public String asiaBoard(Model model) {
        // TODO: 아시아 게시판 관련 데이터 조회 후 모델에 추가
        return "football_domestic_asia"; // 아시아 게시판 템플릿명
    }

    // K리그1 게시판 목록
    @GetMapping("/football/footballboard/domestic/k1_list")
    public String list(String type, String keyword, Model model) {
        log.info("--------------------------->");
        log.info("K리그1 게시판 목록 요청");
        model.addAttribute("test", "K리그1 게시판");
        
        if(type != null && keyword != null) {
            model.addAttribute("list", repository.getListWithKey(type, keyword));
        } else {
            model.addAttribute("list", repository.getList());
        }
        return "kleague1_board";    // 변경된 부분
    }

    // 글쓰기 페이지
    @GetMapping("/football/footballboard/domestic/k1_register")
    public String register() {
        // 실제 템플릿 위치에 맞게 "korea" 폴더를 사용
        return "football/korea/kleague1_register"; 
    }

    // 글쓰기 처리 (리다이렉트 경로는 필요시 조정하세요)
    @PostMapping("/football/footballboard/domestic/k1_register")
    public RedirectView register(Korea_K1_BoardDto board, RedirectAttributes rttr) {
        log.info("Board Information : " + board);
        
        if(repository.register(board) > 0) {
            log.info(board.getBno() + "번 글이 등록되었습니다.");
            rttr.addFlashAttribute("msg", board.getBno() + "번 글이 등록되었습니다.");
        }
        
        return new RedirectView("k1_list");  // 예: 리다이렉트 경로도 k1_list로 조정
    }

    // 글 상세 조회
    @GetMapping("/football/footballboard/domestic/k1_read")
    public String read(@RequestParam("bno") Long bno, Model model) {
        log.info("--------------------------->");
        log.info("read : bno = " + bno);
        model.addAttribute("board", repository.read(bno));
        return "kleague1_read";    // 변경된 부분
    }

    // 글 수정 페이지
    @GetMapping("/football/footballboard/domestic/k1_modify")
    public String modify(@RequestParam("bno") Long bno, Model model) {
        model.addAttribute("board", repository.read(bno));
        return "football/footballboard/domestic/kleague1_modify";
    }

    // 글 수정 처리
    @PostMapping("/football/footballboard/domestic/k1_modify")
    public RedirectView modifyPost(Korea_K1_BoardDto board, RedirectAttributes rttr) {
        if(repository.modify(board) > 0) {
            rttr.addFlashAttribute("msg", "글번호(" + board.getBno() + ") 수정되었습니다.");
        } else {
            rttr.addFlashAttribute("msg", "글 수정에 실패하였습니다.");
        }
        
        return new RedirectView("/football/footballboard/domestic/k1_list");  // 리다이렉트 경로도 맞춰서 변경 가능
    }

    // 글 삭제 처리
    @GetMapping("/football/footballboard/domestic/k1_remove")
    public RedirectView remove(@RequestParam("bno") Long bno, RedirectAttributes rttr) {
        log.info("--------------------------->");
        log.info("remove : bno = " + bno);
        
        if(repository.remove(bno) > 0) {
            rttr.addFlashAttribute("msg", "글을 삭제하였습니다.");
        } else {
            rttr.addFlashAttribute("msg", "글이 존재하지 않습니다.");
        }
        
        return new RedirectView("k1_list");  // 리다이렉트 경로
    }

    // 첨부파일 가져오기
    @GetMapping(value="/football/footballboard/domestic/k1_getAttachList", produces=MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public List<Korea_K1_AttachFileDto> getAttachList(@RequestParam("bno") Long bno) {
        log.info("getAttachList : " + bno);
        return repository.getAttachList(bno);
    }
    
	 // 예시: FootballBoardController에 추가하거나, 별도 AttachmentsController 생성
	 // 이 메서드는 `bno`와 `MultipartFile`들을 받아 파일 저장 및 DB 연결 로직을 수행합니다.
	 // FootballUploadController의 파일 저장 로직과 유사하지만, bno를 받아 AttachFileDto에 설정 후 DB에 INSERT하는 로직이 추가됩니다.

	@PostMapping(value = "/attachments/add/{bno}", produces = MediaType.TEXT_PLAIN_VALUE)
 	@ResponseBody
 	public ResponseEntity<String> addAttachmentsToPost(@PathVariable("bno") Long bno, MultipartFile[] uploadFile) {
     // 여기에 파일을 저장하고, 해당 bno와 연결하여 DB에 첨부파일 정보 INSERT하는 로직이 들어갑니다.
     // 이전에 FootballUploadController에 있던 파일 저장 및 썸네일 생성 로직을 활용하고
     // Korea_K1_BoardRepository 또는 새로운 AttachmentsRepository를 통해 bno와 함께 DB에 저장합니다.

     // 예시 로직 (자세한 구현은 기존 UploadController 및 BoardRepository 로직 참고)
     String uploadFolder = "D:/koreaIT_java/upload"; // 실제 업로드 경로
     
     for (MultipartFile f : uploadFile) {
         // 파일 유효성 검사, UUID 생성, 경로 생성 등 FootballUploadController의 로직 재활용
         // ...
         Korea_K1_AttachFileDto attachDto = new Korea_K1_AttachFileDto();
         // attachDto.setFileName, setUuid, setUploadPath, setImage 등 설정
         attachDto.setBno(bno); // **이 부분이 중요합니다.** 이 bno에 첨부파일이 연결됩니다.

         try {
             // f.transferTo(saveFile);
             // attachDto를 DB에 저장 (AttachFileMapper.insert 등 사용)
             // ex: AttachFileMapper attachFileMapper.insert(attachDto);
         } catch (Exception e) {
             log.error("파일 추가 실패: " + e.getMessage());
             return new ResponseEntity<>("FAIL", HttpStatus.INTERNAL_SERVER_ERROR);
         }
     }
     return new ResponseEntity<>("SUCCESS", HttpStatus.OK);
 }
}