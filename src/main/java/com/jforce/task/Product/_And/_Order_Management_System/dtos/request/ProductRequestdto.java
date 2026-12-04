package com.jforce.task.Product._And._Order_Management_System.dtos.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequestdto {
	
	@NotBlank
	private String name; 
	
	@NotNull
	@Positive
	private BigDecimal price; 
	
	@NotNull
	@Positive
	private Integer quantity; 
	
	private boolean enabled; 

}
