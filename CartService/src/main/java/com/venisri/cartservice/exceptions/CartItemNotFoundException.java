

package com.venisri.cartservice.exceptions;



import java.util.UUID;



public class CartItemNotFoundException extends RuntimeException{
   public CartItemNotFoundException(UUID cartId,UUID productId)
   {
	   super("Product with id:"+productId+"is not found in the cart:"+cartId);
   }
}
