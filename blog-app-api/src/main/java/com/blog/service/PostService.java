package com.blog.service;

import java.util.List;

import com.blog.model.Post;
import com.blog.model.User;
import com.blog.paylods.postDto;
import com.blog.paylods.postResponce;

public interface PostService {

//create
	postDto createPost(postDto postDto, Integer userId, Integer categoryId);

//update post	
	postDto updatePost(postDto postDto, Integer postId);

//delete post
	void deletePost(Integer postId);

//get all post
	postResponce getAllPost(Integer pageNumber, Integer pageSize);

//get post by id
	postDto getPostById(Integer postId);

//get all post by category
	List<postDto> getPostByCategory(Integer categoryId);

//get all post by user
	List<postDto> getPostByUser(Integer userId);

//search 
	List<Post> searchPosts(String keyword);
}
