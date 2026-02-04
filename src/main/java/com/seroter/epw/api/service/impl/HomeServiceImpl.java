package com.seroter.epw.api.service.impl;

import com.seroter.epw.api.dto.BestDealDto;
import com.seroter.epw.api.dto.TopSavingDto;
import com.seroter.epw.api.mapper.ProductMapper;
import com.seroter.epw.api.service.HomeService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class HomeServiceImpl implements HomeService {
	private static final int DEFAULT_BEST_DEALS_LIMIT = 10;
	private static final int DEFAULT_TOP_SAVING_LIMIT = 5;

	private final ProductMapper productMapper;

	public HomeServiceImpl(ProductMapper productMapper) {
		this.productMapper = productMapper;
	}

	@Override
	public List<BestDealDto> getBestDeals(Integer limit) {
		int size = limit == null ? DEFAULT_BEST_DEALS_LIMIT : limit;
		return productMapper.findBestDeals(size);
	}

	@Override
	public List<TopSavingDto> getTopSavings(Integer limit) {
		int size = limit == null ? DEFAULT_TOP_SAVING_LIMIT : limit;
		return productMapper.findTopSavings(size);
	}
}
