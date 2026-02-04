package com.seroter.epw.api.controller;

import com.seroter.epw.api.dto.ProductDetailDto;
import com.seroter.epw.api.dto.ProductSummaryDto;
import com.seroter.epw.api.dto.SearchRequest;
import com.seroter.epw.api.service.ProductService;
import com.seroter.epw.api.web.ApiResponse;
import com.seroter.epw.api.web.PagedResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@PostMapping("/search")
	public ApiResponse<PagedResponse<ProductSummaryDto>> search(@RequestBody(required = false) SearchRequest request) {
		return ApiResponse.success(productService.searchProducts(request));
	}

	@GetMapping("/{productId}")
	public ApiResponse<ProductDetailDto> getProductDetail(@PathVariable int productId) {
		return ApiResponse.success(productService.getProductDetail(productId));
	}
}
