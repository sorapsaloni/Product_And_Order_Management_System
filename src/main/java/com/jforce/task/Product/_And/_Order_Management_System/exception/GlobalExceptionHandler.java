package com.jforce.task.Product._And._Order_Management_System.exception;



import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<Map<String, String>> handleUserAlreadyExists(UserAlreadyExistsException userAlreadyExistsException) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", userAlreadyExistsException.getMessage())); 
	}
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<Map<String, String>> handleUserNotFound(UserNotFoundException userNotFoundException) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", userNotFoundException.getMessage())); 
	}
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<Map<String, String>> handleProductNotFound(ProductNotFoundException ex) {

	    return ResponseEntity.status(HttpStatus.NOT_FOUND)
	            .body(Map.of("error", ex.getMessage()));
	}

}
