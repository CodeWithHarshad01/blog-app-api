package com.blog.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.blog.model.User;
import com.blog.paylods.UserDTO;
import com.blog.repositories.UserRepo;
import com.blog.service.UserService;
import com.blog.exceptions.*;

@Repository
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepo userRepo;
	@Autowired
	private ModelMapper modelMapper;

//Create new user
	@Override
	public UserDTO createUser(UserDTO userdto) {

		User user = this.dtoToUser(userdto);
		User saveUser = this.userRepo.save(user);
		return this.userToDto(saveUser);
	}

//Update user
	@Override
	public UserDTO updateUser(UserDTO userDto, Integer user_id) {
		User user = this.userRepo.findById(user_id)
				.orElseThrow(() -> new ResourceNOtFoundException("user", "id", user_id));

		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		user.setAbout(userDto.getAbout());

		User updatedUser = this.userRepo.save(user);
		UserDTO userToDto1 = this.userToDto(updatedUser);
		return userToDto1;
	}

//get user by id
	@Override
	public UserDTO getUserById(Integer user_id) {

		User user = this.userRepo.findById(user_id)
				.orElseThrow(() -> new ResourceNOtFoundException("user", "id", user_id));
		return this.userToDto(user);
	}

//get all user
	@Override
	public List<UserDTO> getAllUser() {
		List<User> users = this.userRepo.findAll();
		List<UserDTO> collect = users.stream().map(user -> this.userToDto(user)).collect(Collectors.toList());
		return collect;
	}

//delete user by id 
	@Override
	public void deleteUser(Integer user_id) {
		User user = this.userRepo.findById(user_id)
				.orElseThrow(() -> new ResourceNOtFoundException("user", "id", user_id));
		this.userRepo.delete(user);
	}

//convert dto to user 
	private User dtoToUser(UserDTO dto) {
		User user =this.modelMapper.map(dto,User.class);
		return user;
	}

//convert user to dto
	public UserDTO userToDto(User user) {
		UserDTO userDTO = this.modelMapper.map(user,UserDTO.class);
		return userDTO;

	}

}
