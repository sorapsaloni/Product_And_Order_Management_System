package com.jforce.task.Product._And._Order_Management_System.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.jforce.task.Product._And._Order_Management_System.dtos.request.UserRequestdto;
import com.jforce.task.Product._And._Order_Management_System.dtos.response.UserResponsedto;
import com.jforce.task.Product._And._Order_Management_System.entity.User;
import com.jforce.task.Product._And._Order_Management_System.exception.UserAlreadyExistsException;
import com.jforce.task.Product._And._Order_Management_System.exception.UserNotFoundException;
import com.jforce.task.Product._And._Order_Management_System.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository; 
	private final ModelMapper modelMapper; 
	
	//CREATE USER
	public UserResponsedto createUser(UserRequestdto userRequestdto) {
		
		if(userRepository.existsByEmail(userRequestdto.getEmail())) {
			throw new UserAlreadyExistsException("Email already exists"); 
		}
		
		User user = modelMapper.map(userRequestdto, User.class); 
		
		User savedUser = userRepository.save(user); 
		
		return modelMapper.map(savedUser, UserResponsedto.class); 
	}
	
	//GET USER BY ID
	
	public UserResponsedto getUserById(Long id) {
		
		User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User Not Found!")); 
		
		return modelMapper.map(user, UserResponsedto.class); 
	}
	
	// GET ALL USERS
    public List<UserResponsedto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> modelMapper.map(user, UserResponsedto.class))
                .toList();
    }

}
