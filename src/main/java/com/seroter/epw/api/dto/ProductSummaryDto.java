package com.seroter.epw.api.dto;

import java.math.BigDecimal;
import java.util.List;
import lombok.Data;

@Data
public class ProductSummaryDto {
	private Integer productId;
	private String name;
	private String imageUrl;
	private BigDecimal lowestPrice;
	private String size;
	private String description;
	private String brand;
	private List<ProductPriceDto> prices;
}
