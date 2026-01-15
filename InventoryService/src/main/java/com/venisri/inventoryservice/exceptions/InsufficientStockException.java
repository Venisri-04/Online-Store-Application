package com.venisri.inventoryservice.exceptions;

public class InsufficientStockException extends RuntimeException{

	public InsufficientStockException(String string) {
		super(string);
	}
 
}
