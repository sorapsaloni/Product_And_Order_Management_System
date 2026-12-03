package com.jforce.task.Product._And._Order_Management_System.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jforce.task.Product._And._Order_Management_System.dtos.request.ProductRequestdto;
import com.jforce.task.Product._And._Order_Management_System.dtos.response.ProductResponsedto;
import com.jforce.task.Product._And._Order_Management_System.service.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

	    private final ProductService productService;

	    // CREATE PRODUCT
	    @PostMapping
	    public ResponseEntity<ProductResponsedto> createProduct(@Valid @RequestBody ProductRequestdto productRequestdto) {

	        return ResponseEntity.status(HttpStatus.CREATED)
	                .body(productService.createProduct(productRequestdto));
	    }

	    // GET ALL PRODUCTS
	    @GetMapping
	    public ResponseEntity<List<ProductResponsedto>> getAllProducts() {

	        return ResponseEntity.ok(productService.getAllProducts());
	    }

	    // GET PRODUCT BY ID
	    @GetMapping("/{id}")
	    public ResponseEntity<ProductResponsedto> getProductById(
	            @PathVariable Long id) {

	        return ResponseEntity.ok(productService.getProductById(id));
	    }

	    // UPDATE PRODUCT
	    @PutMapping("/{id}")
	    public ResponseEntity<ProductResponsedto> updateProduct(@PathVariable Long id, 
	    		@Valid @RequestBody ProductRequestdto productRequestdto) {

	        return ResponseEntity.ok(productService.updateProduct(id, productRequestdto));
	    }

	    // DELETE PRODUCT
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {

	        productService.deleteProduct(id);

	        return ResponseEntity.noContent().build();
	    }
}
