package com.venisri.inventoryservice.globalController;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.venisri.inventoryservice.exceptions.InventoryNotFoundException;
import com.venisri.inventoryservice.exceptions.InventoryStockNotFoundException;

@ControllerAdvice
public class GlobalController {
	@ExceptionHandler(InventoryNotFoundException.class)
   public ResponseEntity<String> handleInventoryNotFoundException(InventoryNotFoundException exception)
   {
	   return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
   }
	
	@ExceptionHandler(InventoryStockNotFoundException.class)
	   public ResponseEntity<String> handleInventoryStockNotFoundException(InventoryStockNotFoundException exception)
	   {
		   return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
	   }
}
