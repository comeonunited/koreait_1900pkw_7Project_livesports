package com.kiwoong.sports.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.kiwoong.sports.dto.FootballChannel;
import com.kiwoong.sports.dto.FootballLiverankmoreDomestic;
import com.kiwoong.sports.dto.FootballLiverankmoreInternationalEurope;
import com.kiwoong.sports.dto.FootballLiverankmoreInternationalOther;
import com.kiwoong.sports.service.FootballChannelService;
import com.kiwoong.sports.service.FootballLiverankmoreDomesticService;
import com.kiwoong.sports.service.FootballLiverankmoreInternationalEuropeService;
import com.kiwoong.sports.service.FootballLiverankmoreInternationalOtherService;

@Controller
public class FootballController{
	
	@Autowired
	private FootballChannelService footballChannelService;
	
	@Autowired
    private FootballLiverankmoreDomesticService service;
	
	@Autowired
    private FootballLiverankmoreInternationalEuropeService europeLeagueService;

	@Autowired
    private FootballLiverankmoreInternationalOtherService otherLeagueService;
	
	@GetMapping("/football")
    public String footballPage() {
        return "football";  // templates 폴더 내 soccer.html 렌더링
    }
	
	@GetMapping("/football/footballboard")
	public String footballBoardMain() {
	    return "football_footballboard"; // 상위 게시판 선택 페이지
	}
	
	/*
	@GetMapping("/football/footballboard/domestic")
    public String footballBoardDomestic() {
        return "football_footballboard_domestic";
    }
    */
    
    @GetMapping("/football/footballboard/international")
    public String footballBoardInternational() {
        return "football_footballboard_international";
    }

	@GetMapping("/football/footballliverank")
	public String footballLiveRank() {
	    return "football_rank";  // football_rank.html 렌더링
	}

	@GetMapping("/football/footballlive")
	public String footballLive(Model model) {
		List<FootballChannel> channels = footballChannelService.getAllFootballChannels();
		model.addAttribute("channels", channels);
	    return "football_live";  // football_live.html 렌더링
	}
	
	@GetMapping("/football/footballofficial")
	public String footballOfficial() {
	    return "football_official";  // football_official.html 렌더링
	}

	@GetMapping("/football/footballliverank/domestic")
    public String footballLiveRankDomestic(Model model) {
        List<FootballLiverankmoreDomestic> leagues = service.getAllDomesticLeagues();
        model.addAttribute("leagues", leagues); // "leagues"라는 이름으로 모델에 추가
        return "football_liverank_domestic";
    }

	@GetMapping("/football/footballliverank/international")
	public String footballLiveRankInternational() {
	    return "football_liverank_international";  // football_rank_international.html 렌더링
	}
	
	@GetMapping("/football/footballliverank/international/europe")
    public String footballLiveRankInternationalEurope(Model model) {
        List<FootballLiverankmoreInternationalEurope> europeLeagues = europeLeagueService.getAllEuropeLeagues();
        model.addAttribute("europeLeagues", europeLeagues);
        return "football_liverank_international_europe";
    }
    
	@GetMapping("/football/footballliverank/international/other")
    public String footballLiveRankInternationalOther(Model model) {
        List<FootballLiverankmoreInternationalOther> otherLeagues = otherLeagueService.getAllOtherLeagues();
        model.addAttribute("otherLeagues", otherLeagues); // 모델에 "otherLeagues"로 추가
        return "football_liverank_international_other"; // 렌더링할 HTML 파일 이름
    }
}