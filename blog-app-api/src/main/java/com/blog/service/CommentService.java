package com.blog.service;

import java.util.List;

import com.blog.paylods.CommentResponce;
import com.blog.paylods.commentDto;

public interface CommentService {

	public commentDto createComment(commentDto commentDto, Integer postId);

	public void deleteComment(Integer commentId);
	
	public CommentResponce getAllComment(Integer pageNumber, Integer pageSize,String sortBy,String sortDir);
}
