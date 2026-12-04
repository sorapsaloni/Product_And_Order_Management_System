package com.jforce.task.Product._And._Order_Management_System.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jforce.task.Product._And._Order_Management_System.dtos.response.OrderItemResponsedto;
import com.jforce.task.Product._And._Order_Management_System.dtos.response.OrderResponsedto;
import com.jforce.task.Product._And._Order_Management_System.entity.Cart;
import com.jforce.task.Product._And._Order_Management_System.entity.CartItems;
import com.jforce.task.Product._And._Order_Management_System.entity.Order;
import com.jforce.task.Product._And._Order_Management_System.entity.OrderItems;
import com.jforce.task.Product._And._Order_Management_System.entity.Product;
import com.jforce.task.Product._And._Order_Management_System.exception.CartNotFoundException;
import com.jforce.task.Product._And._Order_Management_System.exception.InsufficientQuantityException;
import com.jforce.task.Product._And._Order_Management_System.repository.CartItemsRepository;
import com.jforce.task.Product._And._Order_Management_System.repository.CartRepository;
import com.jforce.task.Product._And._Order_Management_System.repository.OrderItemsRepository;
import com.jforce.task.Product._And._Order_Management_System.repository.OrderRepository;
import com.jforce.task.Product._And._Order_Management_System.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
	
	private final OrderRepository orderRepository; 
	private final OrderItemsRepository orderItemsRepository; 
	private final CartRepository cartRepository; 
	private final CartItemsRepository cartItemsRepository; 
	private final ProductRepository productRepository; 
	private final ModelMapper modelMapper; 
	
	// PLACE THE ORDER
    @Transactional
    public OrderResponsedto placeOrder(Long userId) {

        Cart cart = cartRepository.findByUser_Id(userId);

        if (cart == null) {
            throw new CartNotFoundException("Cart not found");
        }

        List<CartItems> cartItems =
                cartItemsRepository.findByCartIdWithProduct(cart.getId());

        if (cartItems.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        BigDecimal totalAmount = BigDecimal.ZERO;

        // CHECK PRODUCT AVAILABILITY AND CALCULATE TOTAL
        for (CartItems cartItem : cartItems) {

            Product product = cartItem.getProduct();

            if (!product.isEnabled()) {
                throw new InsufficientQuantityException(
                        product.getName() + " is not available");
            }

            if (product.getQuantity() < cartItem.getQuantity()) {
                throw new InsufficientQuantityException(
                        "Insufficient quantity for " + product.getName());
            }

            BigDecimal subtotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

            totalAmount = totalAmount.add(subtotal);
        }

        // CREATE ORDER
        Order order = new Order();
        order.setUser(cart.getUser());
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);

        // CREATE ORDER ITEMS AND REDUCE PRODUCT QUANTITY
        for (CartItems cartItem : cartItems) {

            Product product = cartItem.getProduct();

            OrderItems orderItem = new OrderItems();
            orderItem.setOrder(savedOrder);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(product.getPrice());

            orderItemsRepository.save(orderItem);

            product.setQuantity(
                    product.getQuantity() - cartItem.getQuantity());

            productRepository.save(product);
        }

        // CLEAR CART AFTER SUCCESSFUL ORDER
        cartItemsRepository.deleteAll(cartItems);

        // RETURN ORDER RESPONSE
        return mapOrderToResponse(savedOrder);
    }

    // MAP ORDER ENTITY TO RESPONSE DTO
    private OrderResponsedto mapOrderToResponse(Order order) {

        List<OrderItems> orderItems =
                orderItemsRepository.findByOrderIdWithProduct(order.getId());

        List<OrderItemResponsedto> itemDtos = new ArrayList<>();

        for (OrderItems orderItem : orderItems) {

            OrderItemResponsedto orderItemResponsedto =
                    modelMapper.map(orderItem, OrderItemResponsedto.class);

            orderItemResponsedto.setProductId(
                    orderItem.getProduct().getId());

            orderItemResponsedto.setProductName(
                    orderItem.getProduct().getName());

            BigDecimal subtotal = orderItem.getPrice()
                    .multiply(BigDecimal.valueOf(orderItem.getQuantity()));

            orderItemResponsedto.setSubtotal(subtotal);

            itemDtos.add(orderItemResponsedto);
        }

        OrderResponsedto orderResponsedto =
                modelMapper.map(order, OrderResponsedto.class);

        orderResponsedto.setUserId(order.getUser().getId());
        orderResponsedto.setOrderItems(itemDtos);

        return orderResponsedto;
    }

}
