package com.jforce.task.Product._And._Order_Management_System.controller;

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

import com.jforce.task.Product._And._Order_Management_System.dtos.request.CartItemsRequestdto;
import com.jforce.task.Product._And._Order_Management_System.dtos.response.CartResponsedto;
import com.jforce.task.Product._And._Order_Management_System.service.CartService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
	
	private final CartService cartService; 
	
	@PostMapping("/{userId}/items")
	public ResponseEntity<CartResponsedto> addToCart(
			@PathVariable Long userId, 
			@Valid @RequestBody CartItemsRequestdto cartItemsRequestdto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(cartService.addToCart(userId, cartItemsRequestdto)); 
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<CartResponsedto> getCart(
			@PathVariable Long userId) 
	{
		return ResponseEntity.ok(cartService.getCart(userId));
	}
	
	@PutMapping("{userId}/items/{itemId}")
	public ResponseEntity<CartResponsedto> updateCartItem(
			@PathVariable Long userId,
			@PathVariable Long itemId, 
			@Valid @RequestBody CartItemsRequestdto cartItemsRequestdto) 
	{
		return ResponseEntity.ok(cartService.updateCartItem(userId, itemId, cartItemsRequestdto)); 
	}
	
	@DeleteMapping("/{userId}/items/{itemId}")
	public ResponseEntity<Void> removeCartItem(
			@PathVariable Long userId, 
			@PathVariable Long itemId) 
	{
		
		cartService.removeCartItem(userId, itemId);
		return ResponseEntity.noContent().build(); 
	}
	

}
