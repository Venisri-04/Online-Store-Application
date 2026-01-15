package com.venisri.cartservice.globalController;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.venisri.cartservice.exceptions.CartItemNotFoundException;
import com.venisri.cartservice.exceptions.CartNotFoundException;
import com.venisri.cartservice.exceptions.ProductOutOfStockException;

@ControllerAdvice
public class GlobalExceptionHandler {

	 @ExceptionHandler(CartNotFoundException.class)
	public ResponseEntity<String> handleCartNotfoundException(CartNotFoundException exception)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
	}
	 
	 @ExceptionHandler(CartItemNotFoundException.class)
	public ResponseEntity<String> handleCartItemNotfoundException(CartItemNotFoundException exception)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
	}
	 @ExceptionHandler(ProductOutOfStockException.class)
	 public ResponseEntity<String> handleProductOutOfStockException(ProductOutOfStockException exception)
	 {
		 return ResponseEntity.status(HttpStatus.CONFLICT).body(exception.getMessage());
	 }
}
