package com.seroter.epw.api.controller;

import com.seroter.epw.api.dto.BestDealDto;
import com.seroter.epw.api.dto.TopSavingDto;
import com.seroter.epw.api.service.HomeService;
import com.seroter.epw.api.web.ApiResponse;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/home")
public class HomeController {
	private final HomeService homeService;

	public HomeController(HomeService homeService) {
		this.homeService = homeService;
	}

	@GetMapping("/best-deals")
	public ApiResponse<List<BestDealDto>> bestDeals(@RequestParam(required = false) Integer limit) {
		return ApiResponse.success(homeService.getBestDeals(limit));
	}

	@GetMapping("/top-savings")
	public ApiResponse<List<TopSavingDto>> topSavings(@RequestParam(required = false) Integer limit) {
		return ApiResponse.success(homeService.getTopSavings(limit));
	}
}
