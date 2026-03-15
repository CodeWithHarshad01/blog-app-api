package com.blog.paylods;


import java.util.Date;

import lombok.Data;
@Data
public class postDto {

	private int postId;
	 
	private String postTitle;
	
	private String postContent;
	
	private String postImageName;
	
	private Date addedDate;
	
	private CatageryDto catagery;

	private UserDTO user;
}
