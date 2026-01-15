package com.venisri.cartservice.response;

import java.time.LocalDateTime;
import java.util.UUID;

import com.venisri.cartservice.enity.Cart;
import com.venisri.cartservice.enity.CartItemId;
import com.venisri.core.enums.ProductCategory;


import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class CartItemResponse {
	private UUID productId;
	private String productName;
	private String productDiscription;
	private ProductCategory productCategory;
	private double productPrice;
	private String productDetails;
	private int quantity;
	private LocalDateTime addedOn;
	private LocalDateTime updatedOn;
}
