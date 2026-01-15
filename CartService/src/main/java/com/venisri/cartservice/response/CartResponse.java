package com.venisri.cartservice.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.venisri.cartservice.enity.CartItem;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CartResponse {
	private UUID id;
	private UUID userId;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
	private List<CartItemResponse> cartItemResponses;
}
