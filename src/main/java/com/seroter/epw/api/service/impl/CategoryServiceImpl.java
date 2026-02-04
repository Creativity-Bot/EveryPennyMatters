package com.seroter.epw.api.service.impl;

import com.seroter.epw.api.dto.CategoryDto;
import com.seroter.epw.api.dto.ProductPriceDto;
import com.seroter.epw.api.dto.ProductSummaryDto;
import com.seroter.epw.api.mapper.CategoryMapper;
import com.seroter.epw.api.mapper.ProductMapper;
import com.seroter.epw.api.model.CategoryRecord;
import com.seroter.epw.api.service.CategoryService;
import com.seroter.epw.api.web.PagedResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {
	private static final int DEFAULT_PAGE = 1;
	private static final int DEFAULT_SIZE = 10;

	private final CategoryMapper categoryMapper;
	private final ProductMapper productMapper;

	public CategoryServiceImpl(CategoryMapper categoryMapper, ProductMapper productMapper) {
		this.categoryMapper = categoryMapper;
		this.productMapper = productMapper;
	}

	@Override
	public List<CategoryDto> getCategoryTree() {
		List<CategoryRecord> records = categoryMapper.findAllCategories();
		Map<Integer, CategoryDto> nodes = new HashMap<>();
		List<CategoryDto> roots = new ArrayList<>();

		for (CategoryRecord record : records) {
			CategoryDto node = new CategoryDto();
			node.setId(record.getId());
			node.setName(record.getName());
			node.setChildren(new ArrayList<>());
			nodes.put(record.getId(), node);
		}

		for (CategoryRecord record : records) {
			CategoryDto node = nodes.get(record.getId());
			if (record.getParentId() == null) {
				roots.add(node);
			} else {
				CategoryDto parent = nodes.get(record.getParentId());
				if (parent != null) {
					parent.getChildren().add(node);
				} else {
					roots.add(node);
				}
			}
		}
		return roots;
	}

	@Override
	public PagedResponse<ProductSummaryDto> getProductsByCategory(int categoryId, Integer page, Integer size) {
		int actualPage = page == null ? DEFAULT_PAGE : page;
		int actualSize = size == null ? DEFAULT_SIZE : size;
		int offset = Math.max(actualPage - 1, 0) * actualSize;

		List<ProductSummaryDto> items = categoryMapper.findProductsByCategory(categoryId, offset, actualSize);
		for (ProductSummaryDto item : items) {
			attachPrices(item);
		}
		int total = categoryMapper.countProductsByCategory(categoryId);
		return new PagedResponse<>(total, items);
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
