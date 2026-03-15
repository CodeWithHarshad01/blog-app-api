package com.blog.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.blog.exceptions.ResourceNOtFoundException;
import com.blog.model.Post;
import com.blog.model.User;
import com.blog.model.Comment;
import com.blog.paylods.CommentResponce;
import com.blog.paylods.UserResponce;
import com.blog.paylods.commentDto;
import com.blog.repositories.CommentRepo;
import com.blog.repositories.PostRepo;
import com.blog.service.CommentService;

@Service
public class commentServiceImpl implements CommentService {

	@Autowired
	private CommentRepo commentRepo;
	@Autowired
	private PostRepo postRepo;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public commentDto createComment(commentDto commentDto, Integer postId) {
		Post post = postRepo.findById(postId)
				.orElseThrow(() -> new ResourceNOtFoundException("post", "postId", postId));

		Comment comment = modelMapper.map(commentDto, Comment.class);
		comment.setPost(post);
		Comment save = commentRepo.save(comment);

		return this.modelMapper.map(save, commentDto.class);
	}

	@Override
	public void deleteComment(Integer commentId) {
		commentRepo.deleteById(commentId);

	}

	@Override
	public CommentResponce getAllComment(Integer pageNumber, Integer pageSize,String sortBy,String sortDir) {
		Sort sort = null;
		if (sortDir.equalsIgnoreCase("asc")) {
			sort = Sort.by(sortBy).ascending();
		} else {
			sort = Sort.by(sortBy).descending();
		}
		Pageable p = PageRequest.of(pageNumber, pageSize, sort);
		Page<Comment> page = commentRepo.findAll(p);
		List<Comment> list = page.getContent();
		List<commentDto> collect = list.stream().map((comment) -> modelMapper.map(comment, commentDto.class))
				.collect(Collectors.toList());

		CommentResponce postResponce = new CommentResponce();
		postResponce.setContent(collect);
		postResponce.setPageNumber(page.getNumber());
		postResponce.setPageSize(page.getSize());
		postResponce.setTotalElement(page.getTotalElements());
		postResponce.setTotalPages(page.getTotalPages());
		postResponce.setLastPage(page.isLast());

		return postResponce;
	}

}
