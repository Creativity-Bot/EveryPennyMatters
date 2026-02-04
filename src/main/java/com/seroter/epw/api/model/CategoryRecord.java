package com.seroter.epw.api.model;

import lombok.Data;

@Data
public class CategoryRecord {
	private Integer id;
	private String name;
	private Integer parentId;
}
