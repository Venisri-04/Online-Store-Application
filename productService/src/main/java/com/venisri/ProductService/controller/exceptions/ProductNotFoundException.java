package com.venisri.ProductService.controller.exceptions;

import java.util.UUID;

public class ProductNotFoundException extends RuntimeException {
  public ProductNotFoundException(UUID productId)
  {
	  super("Product with productId: "+productId+"is not found");
  }
}
