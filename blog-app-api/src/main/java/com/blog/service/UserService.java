package com.blog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blog.paylods.UserDTO;
@Service
public interface UserService {

	public UserDTO createUser(UserDTO user);
	public UserDTO updateUser(UserDTO user,Integer user_id);
	public UserDTO getUserById(Integer user_id);
	public List<UserDTO> getAllUser();
	public void deleteUser(Integer user_id);
	
}
