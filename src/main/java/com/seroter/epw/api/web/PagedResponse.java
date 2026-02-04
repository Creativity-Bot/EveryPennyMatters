package com.seroter.epw.api.web;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PagedResponse<T> {
	private int total;
	private List<T> list;
}
