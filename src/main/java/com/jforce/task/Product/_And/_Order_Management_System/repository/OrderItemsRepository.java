package com.jforce.task.Product._And._Order_Management_System.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jforce.task.Product._And._Order_Management_System.entity.OrderItems;

public interface OrderItemsRepository extends JpaRepository<OrderItems, Long> {
	
	List<OrderItems> findByOrder_Id(Long orderId);
	
	@Query("SELECT oi FROM OrderItems oi JOIN FETCH oi.product WHERE oi.order.id = :orderId")
    List<OrderItems> findByOrderIdWithProduct(@Param("orderId") Long orderId);

}
