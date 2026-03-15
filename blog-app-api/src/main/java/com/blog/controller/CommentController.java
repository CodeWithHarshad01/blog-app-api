package com.blog.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.blog.config.AppConstants;
import com.blog.paylods.ApiResponce;
import com.blog.paylods.CommentResponce;
import com.blog.paylods.commentDto;
import com.blog.service.CommentService;

@RestController
@RequestMapping("/api/comment")
public class CommentController {
	@Autowired
	private CommentService commentService;

	@PostMapping("/createComment/{postId}")
	public ResponseEntity<commentDto> createComment(@RequestBody commentDto commentdto, @PathVariable Integer postId) {
		commentDto dto = commentService.createComment(commentdto, postId);
		return new ResponseEntity<commentDto>(dto, HttpStatus.CREATED);

	}

	@DeleteMapping("/deleteComment/{commentId}")
	public ResponseEntity<ApiResponce> deleteComment(@PathVariable Integer commentId) {
		commentService.deleteComment(commentId);
		return new ResponseEntity<ApiResponce>(new ApiResponce("comment deleted successfully..", true), HttpStatus.OK);
	}

	@GetMapping("/getAllComment")
	public CommentResponce getAllComment(
			@RequestParam(value = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
			@RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
			@RequestParam(value = "sortBy",defaultValue = AppConstants.SORT_BY )String sortBy,
			@RequestParam(value = "sortDir",defaultValue = AppConstants.SORT_DIR)String sortDir) {
		CommentResponce allComment = commentService.getAllComment(pageNumber, pageSize,sortBy,sortDir);
		return allComment;
	}
}
