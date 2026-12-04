package com.jforce.task.Product._And._Order_Management_System.service;

import java.math.BigDecimal;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jforce.task.Product._And._Order_Management_System.dtos.request.CartItemsRequestdto;
import com.jforce.task.Product._And._Order_Management_System.dtos.response.CartItemResponsedto;
import com.jforce.task.Product._And._Order_Management_System.dtos.response.CartResponsedto;
import com.jforce.task.Product._And._Order_Management_System.entity.Cart;
import com.jforce.task.Product._And._Order_Management_System.entity.CartItems;
import com.jforce.task.Product._And._Order_Management_System.entity.Product;
import com.jforce.task.Product._And._Order_Management_System.entity.User;
import com.jforce.task.Product._And._Order_Management_System.exception.CartNotFoundException;
import com.jforce.task.Product._And._Order_Management_System.exception.ProductNotFoundException;
import com.jforce.task.Product._And._Order_Management_System.exception.UserNotFoundException;
import com.jforce.task.Product._And._Order_Management_System.repository.CartItemsRepository;
import com.jforce.task.Product._And._Order_Management_System.repository.CartRepository;
import com.jforce.task.Product._And._Order_Management_System.repository.ProductRepository;
import com.jforce.task.Product._And._Order_Management_System.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {
	
	private final CartRepository cartRepository; 
	private final CartItemsRepository cartItemsRepository; 
	private final UserRepository userRepository; 
	private final ProductRepository productRepository; 
	private final ModelMapper modelMapper; 
	
	// TO ADD ITEMS TO CART
    @Transactional
    public CartResponsedto addToCart(Long userId, CartItemsRequestdto cartItemsRequestdto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User Not Found!"));

        Product product = productRepository.findById(cartItemsRequestdto.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("Product Not Found!"));

        if (!product.isEnabled()) {
            throw new IllegalArgumentException("Product Not available");
        }

        Cart cart = cartRepository.findByUser_Id(userId);

        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
            cart = cartRepository.save(cart);
        }

        CartItems cartItems = cartItemsRepository
                .findByCart_IdAndProduct_Id(cart.getId(), product.getId())
                .orElse(null);

        if (cartItems == null) {
            cartItems = new CartItems();
            cartItems.setCart(cart);
            cartItems.setProduct(product);
            cartItems.setQuantity(cartItemsRequestdto.getQuantity());
        } else {
            cartItems.setQuantity(
                    cartItems.getQuantity() + cartItemsRequestdto.getQuantity());
        }

        cartItemsRepository.save(cartItems);

        return getCart(userId);
    }

    // TO GET CART
    @Transactional(readOnly = true)
    public CartResponsedto getCart(Long userId) {

        Cart cart = cartRepository.findByUser_Id(userId);

        if (cart == null) {
            throw new CartNotFoundException("Cart Not Found");
        }

        return mapCartToResponse(cart);
    }

    // UPDATE THE CART
    @Transactional
    public CartResponsedto updateCartItem(
            Long userId, Long itemId, CartItemsRequestdto cartItemsRequestdto) {

        Cart cart = cartRepository.findByUser_Id(userId);

        if (cart == null) {
            throw new CartNotFoundException("Cart not found!");
        }

        CartItems cartItems = cartItemsRepository
                .findByCart_IdAndId(cart.getId(), itemId)
                .orElseThrow(() -> new CartNotFoundException("Cart item not found"));

        cartItems.setQuantity(cartItemsRequestdto.getQuantity());
        cartItemsRepository.save(cartItems);

        return getCart(userId);
    }

    // REMOVE THE CART ITEMS
    @Transactional
    public void removeCartItem(Long userId, Long itemId) {

        Cart cart = cartRepository.findByUser_Id(userId);

        if (cart == null) {
            throw new CartNotFoundException("Cart Not found!");
        }

        CartItems cartItems = cartItemsRepository
                .findByCart_IdAndId(cart.getId(), itemId)
                .orElseThrow(() -> new CartNotFoundException("Cart item not found"));

        cartItemsRepository.delete(cartItems);
    }

    // MAP CART ENTITY TO RESPONSE DTO
    private CartResponsedto mapCartToResponse(Cart cart) {

        List<CartItems> items =
                cartItemsRepository.findByCartIdWithProduct(cart.getId());

        List<CartItemResponsedto> itemDtos = items.stream()
                .map(item -> {
                    CartItemResponsedto cartItemResponsedto =
                            modelMapper.map(item, CartItemResponsedto.class);

                    cartItemResponsedto.setProductId(item.getProduct().getId());
                    cartItemResponsedto.setProductName(item.getProduct().getName());
                    cartItemResponsedto.setPrice(item.getProduct().getPrice());

                    BigDecimal subtotal = item.getProduct().getPrice()
                            .multiply(BigDecimal.valueOf(item.getQuantity()));

                    cartItemResponsedto.setSubtotal(subtotal);

                    return cartItemResponsedto;
                })
                .toList();

        BigDecimal totalAmount = itemDtos.stream()
                .map(CartItemResponsedto::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        CartResponsedto cartResponsedto = new CartResponsedto();
        cartResponsedto.setId(cart.getId());
        cartResponsedto.setUserId(cart.getUser().getId());
        cartResponsedto.setCartItems(itemDtos);
        cartResponsedto.setTotalAmount(totalAmount);

        return cartResponsedto;
    }

}

