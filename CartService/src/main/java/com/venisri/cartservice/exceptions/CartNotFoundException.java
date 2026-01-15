
package com.venisri.cartservice.exceptions;

import java.util.UUID;

public class CartNotFoundException extends RuntimeException{
  public CartNotFoundException(UUID cartId)
  {
	  super("Cart with"+cartId+"not found");
  }
  
}
