package com.venisri.orderservice.clients;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.venisri.cartservice.enity.Cart;
import com.venisri.cartservice.response.CartResponse;

@FeignClient(name="cartService")
public interface CartClient {
  
	@GetMapping("/cart/{cartId}")
	public CartResponse getCart(@PathVariable UUID cartId);
}
