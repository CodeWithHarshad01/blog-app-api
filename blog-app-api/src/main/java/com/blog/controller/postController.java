package com.blog.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.blog.model.Post;
import com.blog.paylods.ApiResponce;
import com.blog.paylods.postDto;
import com.blog.paylods.postResponce;
import com.blog.service.PostService;

@RestController
@RequestMapping("/api/posts")
public class postController {
	@Autowired
	private PostService postService;

//create post
	@PostMapping("/createPost")
	public ResponseEntity<postDto> createPost(@RequestBody postDto postDto, @RequestParam Integer userId,
			@RequestParam Integer catageryId) {

		postDto post = postService.createPost(postDto, userId, catageryId);
		return new ResponseEntity<postDto>(post, HttpStatus.OK);
	}

//get post by category
	@GetMapping("/getPostByCategory/{categoryId}")
	public ResponseEntity<List<postDto>> getPostByCategory(@PathVariable Integer categoryId) {
		List<postDto> postByCategory = postService.getPostByCategory(categoryId);
		return new ResponseEntity<List<postDto>>(postByCategory, HttpStatus.OK);
	}

//get post by user
	@GetMapping("/getPostByuser/{userId}")
	public ResponseEntity<List<postDto>> getPostByuser(@PathVariable Integer userId) {
		List<postDto> postByUser = postService.getPostByUser(userId);
		return new ResponseEntity<List<postDto>>(postByUser, HttpStatus.OK);
	}

//update post
	@PutMapping("/updatePost/{postId}")
	public ResponseEntity<postDto> updatePost(@RequestBody postDto postDto, @PathVariable Integer postId) {
		postDto updatePost = postService.updatePost(postDto, postId);
		return new ResponseEntity<postDto>(updatePost, HttpStatus.OK);
	}

//get all posts
	@GetMapping("/getAllPost")
	public ResponseEntity<postResponce> getAllPost(
			@RequestParam(value = "pageNumber", defaultValue = "0", required = false) Integer pageNumber,
			@RequestParam(value = "pageSize", defaultValue = "5", required = false) Integer pageSize) {
		postResponce allPost = postService.getAllPost(pageNumber, pageSize);
		return new ResponseEntity<postResponce>(allPost, HttpStatus.OK);
	}

//get post by id
	@GetMapping("/getPostById/{postId}")
	public ResponseEntity<postDto> getPostById(@PathVariable Integer postId) {
		postDto postById = this.postService.getPostById(postId);
		return new ResponseEntity<postDto>(postById, HttpStatus.OK);
	}

//delete post by id
	@DeleteMapping("/deletePost/{postId}")
	public ResponseEntity<ApiResponce> deletePost(@PathVariable Integer postId) {
		postService.deletePost(postId);
		return new ResponseEntity<ApiResponce>(new ApiResponce("post deleted successfully..", true), HttpStatus.OK);
	}
}
