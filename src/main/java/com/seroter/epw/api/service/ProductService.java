package com.seroter.epw.api.service;

import com.seroter.epw.api.dto.ProductDetailDto;
import com.seroter.epw.api.dto.ProductSummaryDto;
import com.seroter.epw.api.dto.SearchRequest;
import com.seroter.epw.api.web.PagedResponse;

public interface ProductService {
	PagedResponse<ProductSummaryDto> searchProducts(SearchRequest request);

	ProductDetailDto getProductDetail(int productId);
}
