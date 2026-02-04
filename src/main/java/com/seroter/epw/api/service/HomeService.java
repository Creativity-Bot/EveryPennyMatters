package com.seroter.epw.api.service;

import com.seroter.epw.api.dto.BestDealDto;
import com.seroter.epw.api.dto.TopSavingDto;
import java.util.List;

public interface HomeService {
	List<BestDealDto> getBestDeals(Integer limit);

	List<TopSavingDto> getTopSavings(Integer limit);
}
