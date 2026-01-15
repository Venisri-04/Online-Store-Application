package com.venisri.cartservice.exceptions;

import java.util.UUID;

public class ProductOutOfStockException extends RuntimeException {
   public ProductOutOfStockException(UUID productId)
   {
	   super("Product with productId: "+productId+" is out of stock");
   }
}
