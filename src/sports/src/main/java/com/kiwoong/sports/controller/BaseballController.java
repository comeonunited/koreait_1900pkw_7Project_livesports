package com.kiwoong.sports.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.kiwoong.sports.dto.BaseballChannel;
import com.kiwoong.sports.dto.WatchingBaseballliverank;
import com.kiwoong.sports.service.BaseballChannelService;
import com.kiwoong.sports.service.WatchingBaseballliverankService;

@Controller
public class BaseballController {
	
	@Autowired // BaseballChannelService 인스턴스를 주입받습니다.
    private BaseballChannelService baseballChannelService;
	
	@Autowired
	private WatchingBaseballliverankService watchingBaseballliverankService;
	
	@GetMapping("/baseball")
    public String baseballPage() {
        return "baseball";  // templates/baseball.html 렌더링
    }
	
	@GetMapping("/baseball/baseballboard")
	public String baseballBoard() {
	    return "baseball_baseballboard";  // templates/baseball_board.html 렌더링
	}

	@GetMapping("/baseball/baseballliverank") // 실시간 순위보기 버튼 클릭 시 호출될 경로
    public String baseballLiveRank(Model model) {
        // WatchingBaseballliverankService를 통해 DB에서 데이터를 가져옴
		List<WatchingBaseballliverank> ranksDetails = watchingBaseballliverankService.getAllBaseballLiveRanksDetails();
		model.addAttribute("ranksDetails", ranksDetails); // "ranksDetails"라는 이름으로 모델에 추가
        return "baseball_liverank";  // templates/baseball_liverank.html 렌더링
    }

	// 라이브 정보 페이지 요청 처리
	@GetMapping("/baseball/live")
	public String baseballLive(Model model) { // Model 객체를 파라미터로 받습니다.
        List<BaseballChannel> channels = baseballChannelService.getAllBaseballChannels(); // 서비스에서 채널 목록 가져오기
        model.addAttribute("channels", channels); // Model에 "channels"라는 이름으로 데이터 추가
	    return "baseball_live";  // templates/baseball_live.html 렌더링
	}

    @GetMapping("/baseball/baseballofficial")
    public String baseballOfficialPage() {
        return "baseball_official"; // templates/baseball_official.html 렌더링
    }
}