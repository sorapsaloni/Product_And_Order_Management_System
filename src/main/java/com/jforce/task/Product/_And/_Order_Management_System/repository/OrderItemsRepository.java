package com.jforce.task.Product._And._Order_Management_System.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforce.task.Product._And._Order_Management_System.entity.OrderItems;

public interface OrderItemsRepository extends JpaRepository<OrderItems, Long> {
	
	List<OrderItems> findByOrder_Id(Long orderId);

}
