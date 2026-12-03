package com.jforce.task.Product._And._Order_Management_System.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jforce.task.Product._And._Order_Management_System.dtos.request.UserRequestdto;
import com.jforce.task.Product._And._Order_Management_System.dtos.response.UserResponsedto;
import com.jforce.task.Product._And._Order_Management_System.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService; 
	
	//CREATE USER
	@PostMapping
	public ResponseEntity<UserResponsedto> createUser(@Valid @RequestBody UserRequestdto userRequestdto) {
		return  ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userRequestdto)); 
	}
	
	//GET USER
	@GetMapping("/{id}")
	public ResponseEntity<UserResponsedto> getUserId(@PathVariable Long id) {
		return ResponseEntity.ok(userService.getUserById(id)); 
		
	}
	
	// GET ALL USERS
    @GetMapping
    public ResponseEntity<List<UserResponsedto>> getAllUsers() {

        return ResponseEntity.ok(userService.getAllUsers());
    }
	
}

