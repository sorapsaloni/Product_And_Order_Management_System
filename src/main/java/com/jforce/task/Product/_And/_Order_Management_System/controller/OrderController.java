package com.jforce.task.Product._And._Order_Management_System.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jforce.task.Product._And._Order_Management_System.dtos.response.OrderResponsedto;
import com.jforce.task.Product._And._Order_Management_System.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
	
	private final OrderService orderService; 
	
	@PostMapping("/{userId}")
	public ResponseEntity<OrderResponsedto> placeOrder(@PathVariable Long userId) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(orderService.placeOrder(userId)); 
	}
	

}