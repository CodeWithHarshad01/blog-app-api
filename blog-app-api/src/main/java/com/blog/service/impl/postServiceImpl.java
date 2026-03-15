package com.blog.service.impl;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.blog.exceptions.ResourceNOtFoundException;
import com.blog.model.Catagery;
import com.blog.model.Post;
import com.blog.model.User;
import com.blog.paylods.postDto;
import com.blog.paylods.postResponce;
import com.blog.repositories.CatageryRepo;
import com.blog.repositories.PostRepo;
import com.blog.repositories.UserRepo;
import com.blog.service.PostService;

@Service
public class postServiceImpl implements PostService {

	@Autowired
	private PostRepo postRepo;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private UserRepo userRepo;
	@Autowired
	private CatageryRepo catageryRepo;

//create Post
	@Override
	public postDto createPost(postDto postDto, Integer userId, Integer categoryId) {
		User user = userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNOtFoundException("user", "userId", userId));
		Catagery catagery = catageryRepo.findById(categoryId)
				.orElseThrow(() -> new ResourceNOtFoundException("category", "categoryId", categoryId));

		Post post = modelMapper.map(postDto, Post.class);
		post.setPostImageName("degault.png");
		post.setAddedDate(new Date());
		post.setUser(user);
		post.setCatagery(catagery);
		Post savePost = postRepo.save(post);

		return this.modelMapper.map(savePost, postDto.class);
	}

//update post
	@Override
	public postDto updatePost(postDto postDto, Integer postId) {
		Post post = postRepo.findById(postId)
				.orElseThrow(() -> new ResourceNOtFoundException("post", "postId", postId));
		post.setPostTitle(postDto.getPostTitle());
		post.setPostContent(postDto.getPostContent());
		post.setPostImageName(postDto.getPostImageName());
		Post updatedPost = postRepo.save(post);
		return this.modelMapper.map(updatedPost, postDto.class);
	}

//delete post
	@Override
	public void deletePost(Integer postId) {
		Post post = postRepo.findById(postId)
				.orElseThrow(() -> new ResourceNOtFoundException("posts", "postId", postId));
		postRepo.delete(post);

	}

//get all post
	@Override
	public postResponce getAllPost(Integer pageNumber, Integer pageSize) {

		Pageable p = PageRequest.of(pageNumber, pageSize);
		Page<Post> page = postRepo.findAll(p);
		List<Post> list = page.getContent();

		List<postDto> collect = list.stream().map((posts) -> this.modelMapper.map(posts, postDto.class))
				.collect(Collectors.toList());

		postResponce postResponce = new postResponce();
		postResponce.setContent(collect);
		postResponce.setPageNumber(page.getNumber());
		postResponce.setPageSize(page.getSize());
		postResponce.setTotalElement(page.getTotalElements());
		postResponce.setTotalPages(page.getTotalPages());
		postResponce.setLastPage(page.isLast());

		return postResponce;
	}

//get post by id
	@Override
	public postDto getPostById(Integer postId) {
		Post post = this.postRepo.findById(postId)
				.orElseThrow(() -> new ResourceNOtFoundException("post", "postId", postId));

		return this.modelMapper.map(post, postDto.class);
	}

//get post by  category
	@Override
	public List<postDto> getPostByCategory(Integer categoryId) {
		Catagery catagery = this.catageryRepo.findById(categoryId)
				.orElseThrow(() -> new ResourceNOtFoundException("category", "categoryId", categoryId));
		List<Post> byCatagery = postRepo.findByCatagery(catagery);

		List<postDto> collect = byCatagery.stream().map((post) -> modelMapper.map(post, postDto.class))
				.collect(Collectors.toList());
		return collect;
	}

//get post by user
	@Override
	public List<postDto> getPostByUser(Integer userId) {
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNOtFoundException("user", "userId", userId));

		List<Post> byUser = postRepo.findByUser(user);

		List<postDto> collect = byUser.stream().map((post) -> modelMapper.map(post, postDto.class))
				.collect(Collectors.toList());
		return collect;
	}

//search post
	@Override
	public List<Post> searchPosts(String keyword) {
		// TODO Auto-generated method stub
		return null;
	}

}
