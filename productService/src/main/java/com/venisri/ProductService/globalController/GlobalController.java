package com.venisri.ProductService.globalController;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.venisri.ProductService.controller.exceptions.ProductNotFoundException;

@ControllerAdvice
public class GlobalController {
	@ExceptionHandler(ProductNotFoundException.class)
   public ResponseEntity<String> handleProductNotFoundException(ProductNotFoundException exception)
   {
	   return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
   }
}
