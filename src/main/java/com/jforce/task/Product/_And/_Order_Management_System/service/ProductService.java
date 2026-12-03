package com.jforce.task.Product._And._Order_Management_System.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.jforce.task.Product._And._Order_Management_System.dtos.request.ProductRequestdto;
import com.jforce.task.Product._And._Order_Management_System.dtos.response.ProductResponsedto;
import com.jforce.task.Product._And._Order_Management_System.entity.Product;
import com.jforce.task.Product._And._Order_Management_System.exception.ProductNotFoundException;
import com.jforce.task.Product._And._Order_Management_System.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	
	private final ProductRepository productRepository; 
	private final ModelMapper modelMapper; 
	
	//CREATE PRODUCT
	public ProductResponsedto createProduct(ProductRequestdto productRequestdto) {
		
		Product product = modelMapper.map(productRequestdto, Product.class); 
		product.setId(null);
		
		Product savedProduct = productRepository.save(product); 
		
		return modelMapper.map(savedProduct, ProductResponsedto.class); 
	}
	
	//GET ALL PRODUCTS
	public List<ProductResponsedto> getAllProducts() {
		
		return productRepository.findAll()
				.stream()
				.map(product -> modelMapper.map(product, ProductResponsedto.class))
				.toList();
	}
	
	// GET PRODUCT BY ID
    public ProductResponsedto getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        return modelMapper.map(product, ProductResponsedto.class);
    }
    
    //UPDATE PRODUCT
    public ProductResponsedto updateProduct(long id, ProductRequestdto productRequestdto) {
    	Product product = productRepository.findById(id)
    			.orElseThrow(() -> new ProductNotFoundException("Product not found")); 
    	
    	 Long existingId = product.getId();
    	 modelMapper.map(productRequestdto, product);     	 
    	 product.setId(existingId);
    	 
    	 Product updatedProduct = productRepository.save(product);
    	 
    	 return modelMapper.map(updatedProduct, ProductResponsedto.class);
    }
    
 // DELETE PRODUCT
    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        productRepository.delete(product);
    }	

}
