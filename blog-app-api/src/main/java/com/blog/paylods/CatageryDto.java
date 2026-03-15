package com.blog.paylods;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class CatageryDto {

	
	private int catageryId;
	@NotEmpty(message = "Plz Enter Category Title ")
	private String catageryTitle;
	@NotEmpty(message = "Plz Enter Category description")
	private String catageryDescription;
}
