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
import org.springframework.web.bind.annotation.RestController;

import com.blog.paylods.ApiResponce;
import com.blog.paylods.UserDTO;
import com.blog.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;

//create new user
	@PostMapping("/createUser")
	public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserDTO dto) {
		UserDTO user = userService.createUser(dto);
		return new ResponseEntity<>(user, HttpStatus.CREATED);
	}

//update user
	@PutMapping("/updateUser/{userId}")
	public ResponseEntity<UserDTO> updateUser(@Valid @RequestBody UserDTO userDTO, @PathVariable Integer userId) {
		UserDTO updateUser = userService.updateUser(userDTO, userId);
		return new ResponseEntity<>(updateUser, HttpStatus.OK);
	}

//get user by id
	@GetMapping("/getUserById/{userId}")
	public ResponseEntity<UserDTO> getUserById(@PathVariable Integer userId) {
		UserDTO userById = userService.getUserById(userId);
		return new ResponseEntity<>(userById, HttpStatus.OK);
	}

//get all user
	@GetMapping("/getUserById")
	public List<UserDTO> getAllUser() {
		List<UserDTO> allUser = userService.getAllUser();
		return allUser;
	}

//delete user
	@DeleteMapping("/deleteUser/{userId}")
	public ResponseEntity<ApiResponce> deleteUser(@PathVariable Integer userId) {
		userService.deleteUser(userId);
		return new ResponseEntity<ApiResponce>(new ApiResponce("user deleted succesfully",true),HttpStatus.OK);
		
	}
}
