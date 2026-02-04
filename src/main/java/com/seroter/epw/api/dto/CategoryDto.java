package com.seroter.epw.api.dto;

import java.util.List;
import lombok.Data;

@Data
public class CategoryDto {
	private Integer id;
	private String name;
	private List<CategoryDto> children;
}
