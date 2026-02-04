package com.seroter.epw.api.controller;

import com.seroter.epw.api.dto.CategoryDto;
import com.seroter.epw.api.dto.ProductSummaryDto;
import com.seroter.epw.api.service.CategoryService;
import com.seroter.epw.api.web.ApiResponse;
import com.seroter.epw.api.web.PagedResponse;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
	private final CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@GetMapping("/tree")
	public ApiResponse<List<CategoryDto>> getTree() {
		return ApiResponse.success(categoryService.getCategoryTree());
	}

	@GetMapping("/{categoryId}/products")
	public ApiResponse<PagedResponse<ProductSummaryDto>> getProducts(
		@PathVariable int categoryId,
		@RequestParam(required = false) Integer page,
		@RequestParam(required = false) Integer size
	) {
		return ApiResponse.success(categoryService.getProductsByCategory(categoryId, page, size));
	}
}
