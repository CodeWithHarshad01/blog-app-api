package com.blog.paylods;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data

public class commentDto {

	private int commentId;

	@NotEmpty(message = "content should not be null or empty.")
	private String content;
	
	private postDto post;

}
