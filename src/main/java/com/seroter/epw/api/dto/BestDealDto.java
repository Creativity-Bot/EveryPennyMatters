package com.seroter.epw.api.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class BestDealDto {
	private Integer productId;
	private String name;
	private String imageUrl;
	private BigDecimal lowestPrice;
}
