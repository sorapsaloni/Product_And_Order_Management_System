package com.jforce.task.Product._And._Order_Management_System.dtos.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponsedto {
	
	private Long id; 
	private LocalDateTime orderDate; 
	private BigDecimal totalAmount; 
	private Long userId; 
	private List<OrderItemResponsedto> orderItems; 

}
