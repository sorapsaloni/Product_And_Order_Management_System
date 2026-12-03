package com.jforce.task.Product._And._Order_Management_System.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItemsRequestdto {
	
	@NotBlank
	@Positive
	private Long productId; 
	
	@NotBlank
	@Positive
	private Integer quantity; 

}
