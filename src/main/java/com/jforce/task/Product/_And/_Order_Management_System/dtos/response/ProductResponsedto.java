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
public class ProductResponsedto {
	
	private Long id;
	private String name;
	private BigDecimal price;
	private Integer quantity; 
	private boolean enabled;

}
