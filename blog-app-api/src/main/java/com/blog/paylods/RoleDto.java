package com.blog.paylods;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class RoleDto {

	private int id;

	@NotEmpty(message = "role name is not null or empty.")
	private String name;
}
