package com.jforce.task.Product._And._Order_Management_System.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jforce.task.Product._And._Order_Management_System.entity.CartItems;

public interface CartItemsRepository extends JpaRepository<CartItems, Long> {
	
	List<CartItems> findByCart_Id(Long cartId);

    Optional<CartItems> findByCart_IdAndProduct_Id(Long cartId, Long productId);

    Optional<CartItems> findByCart_IdAndId(Long cartId, Long itemId);

    // Fetch CartItems along with their associated Products
    @Query("SELECT ci FROM CartItems ci JOIN FETCH ci.product WHERE ci.cart.id = :cartId")
    List<CartItems> findByCartIdWithProduct(@Param("cartId") Long cartId); 
	
	

}

