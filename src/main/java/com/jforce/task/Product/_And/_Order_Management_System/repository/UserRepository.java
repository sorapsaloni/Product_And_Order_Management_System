package com.jforce.task.Product._And._Order_Management_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforce.task.Product._And._Order_Management_System.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	boolean existsByEmail(String email); 

}
