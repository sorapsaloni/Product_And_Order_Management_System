package com.jforce.task.Product._And._Order_Management_System.dtos.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemResponsedto {
	
	private Long id; 
	
	private Long productId; 
	
	private String productName; 
	
	private Integer quantity; 
	
	private BigDecimal price; 
	
	private BigDecimal subtotal; 
	

}
