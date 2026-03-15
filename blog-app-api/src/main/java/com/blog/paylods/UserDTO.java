package com.blog.paylods;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class UserDTO {

	private int user_id;

	@NotEmpty(message = " plz Enter Name,username not be null.")
	private String name;

	@Email(message = "Plz Enter Valid Email Id")
	private String email;

	
	@NotEmpty(message = " Plz Enter valid password.Password must be 8 to 12 charactors")
	private String password;

	@NotEmpty
	private String about;

}
