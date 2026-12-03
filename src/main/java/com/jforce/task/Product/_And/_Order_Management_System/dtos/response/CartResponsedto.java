package com.jforce.task.Product._And._Order_Management_System.dtos.response;

import java.math.BigDecimal;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartResponsedto {
	
	private Long id; 
	private Long userId; 
	private List<CartItemResponsedto> cartItems; 
	private BigDecimal totalAmount; 

}
