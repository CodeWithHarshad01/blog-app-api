package com.blog.paylods;

import java.util.List;

import lombok.Data;
@Data
public class postResponce {

	private List<postDto> content;
	private int pageNumber;
	private int pageSize;
	private long totalElement;
	private int totalPages;
	private boolean lastPage;
}
