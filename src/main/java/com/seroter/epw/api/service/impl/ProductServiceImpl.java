package com.seroter.epw.api.service.impl;

import com.seroter.epw.api.dto.ProductDetailDto;
import com.seroter.epw.api.dto.ProductPriceDto;
import com.seroter.epw.api.dto.ProductSummaryDto;
import com.seroter.epw.api.dto.SearchRequest;
import com.seroter.epw.api.mapper.ProductMapper;
import com.seroter.epw.api.service.ProductService;
import com.seroter.epw.api.web.PagedResponse;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {
	private static final int DEFAULT_PAGE = 1;
	private static final int DEFAULT_SIZE = 10;

	private final ProductMapper productMapper;

	public ProductServiceImpl(ProductMapper productMapper) {
		this.productMapper = productMapper;
	}

	@Override
	public PagedResponse<ProductSummaryDto> searchProducts(SearchRequest request) {
		String keyword = request == null ? null : request.getKeyword();
		int page = request == null || request.getPage() == null ? DEFAULT_PAGE : request.getPage();
		int size = request == null || request.getSize() == null ? DEFAULT_SIZE : request.getSize();
		int offset = Math.max(page - 1, 0) * size;

		List<ProductSummaryDto> items = productMapper.searchProducts(keyword, offset, size);
		for (ProductSummaryDto item : items) {
			attachPrices(item);
		}
		int total = productMapper.countProducts(keyword);
		return new PagedResponse<>(total, items);
	}

	@Override
	public ProductDetailDto getProductDetail(int productId) {
		ProductDetailDto detail = productMapper.findProductDetail(productId);
		if (detail == null) {
			return null;
		}
		List<ProductPriceDto> prices = productMapper.findPricesByProductId(productId);
		for (ProductPriceDto price : prices) {
			price.setPriceHistory(Collections.emptyList());
		}
		detail.setPrices(prices);
		return detail;
	}

	private void attachPrices(ProductSummaryDto item) {
		if (item == null || item.getProductId() == null) {
			return;
		}
		List<ProductPriceDto> prices = productMapper.findPricesByProductId(item.getProductId());
		for (ProductPriceDto price : prices) {
			price.setPriceHistory(Collections.emptyList());
		}
		item.setPrices(prices);
	}
}
