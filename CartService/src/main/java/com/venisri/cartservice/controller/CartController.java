package com.venisri.cartservice.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.venisri.core.enums.PaymentMode;
import com.venisri.cartservice.response.CartItemResponse;
import com.venisri.cartservice.response.CartResponse;
import com.venisri.cartservice.service.CartService;

@RestController
public class CartController {
     private CartService cartService;
     @Autowired 
     public CartController(CartService cartService)
     {
    	 this.cartService=cartService;
     }
    @GetMapping("carts/{cartId}")
    public ResponseEntity<CartResponse> getCartResponse(@PathVariable(name="cartId")UUID cartId)
    {
        CartResponse cartResponse=cartService.getCartResponse(cartId);
        return ResponseEntity.ok(cartResponse);
    }
    @PostMapping("users/{userId}/products/{productId}/add-cart")
    @ResponseStatus(HttpStatus.CREATED)
    public void addProductToCart(@PathVariable(name = "userId") UUID userId,@PathVariable(name ="productId")UUID productId)
    {
    	cartService.addProductToCart(userId,productId);
    }
    @PostMapping("carts/{cartId}/check-out")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ResponseEntity<Void> CheckoutCart(@PathVariable(name="cartId") UUID cartId,@RequestParam(name="payment-mode") PaymentMode paymentMode)
    {
    	cartService.checkOutCart(cartId,paymentMode);
    	return ResponseEntity.accepted().build();
    }
    @GetMapping("carts/{cartId}/amount")
    public ResponseEntity<Double> getCalculatedAmount(@PathVariable(name="cartId") UUID cartId)
    {
    	double amount=cartService.getCalculatedAmount(cartId);
    	return ResponseEntity.ok(amount);
    }
}
