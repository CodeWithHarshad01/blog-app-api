package com.blog.paylods;

import java.util.List;

import lombok.Data;
@Data
public class UserResponce {
	private List<UserDTO> content;
	private int pageNumber;
	private int pageSize;
	private long totalElement;
	private int totalPages;
	private boolean lastPage;
}
