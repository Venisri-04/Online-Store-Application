package com.venisri.orderservice.responses;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.venisri.cartservice.response.CartItemResponse;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CartResponse {
	private UUID id;
	private UUID userId;
	private LocalDateTime created_on;
	private LocalDateTime updated_on;
	private List<CartItemResponse> cartItemResponse;
}
