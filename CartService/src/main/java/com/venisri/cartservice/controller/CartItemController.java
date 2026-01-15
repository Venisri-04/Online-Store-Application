package com.venisri.cartservice.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.venisri.cartservice.response.CartItemResponse;
import com.venisri.cartservice.service.CartItemService;

@RestController
public class CartItemController {
  private CartItemService cartItemService;
  public CartItemController(CartItemService cartItemService)
  {
	  this.cartItemService=cartItemService;
  }
  @GetMapping("/carts/{cartId}/products/{productId}")
  public ResponseEntity<CartItemResponse> getCartItem(@PathVariable(name="cartId") UUID cartId,@PathVariable(name="productId") UUID productId)
  {
	 CartItemResponse cartItemResponse=cartItemService.getCartItem(cartId, productId);
	 return ResponseEntity.ok(cartItemResponse);
  }
  @PatchMapping("/carts/{cartId}/products/{productId}/increase")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void increaseQuantityInCartItem(@PathVariable(name="cartId") UUID cartId,@PathVariable(name="productId") UUID productId)
  {
	  cartItemService.increaseQuantityInCartItem(cartId, productId);
	  ResponseEntity.status(HttpStatusCode.valueOf(204));
  }
  @PatchMapping("/carts/{cartId}/products/{productId}/decrease")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void decreaseQuantityInCartItem(@PathVariable(name="cartId") UUID cartId,@PathVariable(name="productId") UUID productId)
  {
	  cartItemService.decreaseQuantityInCartItem(cartId, productId);
  }
  @DeleteMapping("/carts/{cartId}/products/{productId}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteCartItem(@PathVariable(name="cartId") UUID cartId,@PathVariable(name="productId") UUID productId)
  {
	  cartItemService.removeCartItem(cartId, productId);
  }
  
 
}
