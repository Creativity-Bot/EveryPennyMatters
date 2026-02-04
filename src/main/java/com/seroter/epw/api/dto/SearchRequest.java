package com.seroter.epw.api.dto;

import lombok.Data;

@Data
public class SearchRequest {
	private String keyword;
	private Integer page;
	private Integer size;
}
