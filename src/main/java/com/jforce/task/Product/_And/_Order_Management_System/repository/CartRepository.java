package com.jforce.task.Product._And._Order_Management_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforce.task.Product._And._Order_Management_System.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long>{
	
	Cart findByUser_Id(Long userId); 

}
