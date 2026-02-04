package com.seroter.epw.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PriceHistoryDto {
	private String date;
	private String price;
}
