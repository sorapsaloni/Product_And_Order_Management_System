package com.jforce.task.Product._And._Order_Management_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforce.task.Product._And._Order_Management_System.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{

}
