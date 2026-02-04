package com.seroter.epw.api.service;

import com.seroter.epw.api.dto.CategoryDto;
import com.seroter.epw.api.dto.ProductSummaryDto;
import com.seroter.epw.api.web.PagedResponse;
import java.util.List;

public interface CategoryService {
	List<CategoryDto> getCategoryTree();

	PagedResponse<ProductSummaryDto> getProductsByCategory(int categoryId, Integer page, Integer size);
}
