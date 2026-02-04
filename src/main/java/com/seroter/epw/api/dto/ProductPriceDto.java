package com.seroter.epw.api.dto;

import java.math.BigDecimal;
import java.util.List;
import lombok.Data;

@Data
public class ProductPriceDto {
	private String supermarket;
	private BigDecimal price;
	private String logoUrl;
	private String website;
	private List<PriceHistoryDto> priceHistory;
}
