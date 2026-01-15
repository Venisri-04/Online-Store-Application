package com.venisri.orderservice.responses;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CartItemResponse {
	private UUID productId;
	private int quantity;
	private LocalDateTime addedOn;
	private LocalDateTime updatedOn;
}
