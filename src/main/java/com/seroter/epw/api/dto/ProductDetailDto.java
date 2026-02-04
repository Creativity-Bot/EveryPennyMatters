package com.seroter.epw.api.dto;

import java.util.List;
import lombok.Data;

@Data
public class ProductDetailDto {
	private Integer productId;
	private String name;
	private String brand;
	private String description;
	private String size;
	private List<ProductPriceDto> prices;
}
