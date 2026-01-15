package com.venisri.cartservice.enity;


import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity(name="cart_items")
public class CartItem {
    @EmbeddedId
	private CartItemId cartItemId;
	private int quantity;
	@Column(name="added_on")
	private LocalDateTime addedOn;
	@Column(name="updated_on")
	private LocalDateTime updatedOn;
	public void increaseQuantity()
	{
		this.quantity=++quantity;
	}
	public void decreaseQuantity()
	{
		if(quantity<0)
		{
			throw new IllegalStateException("Quantity must be positive");
		}
		this.quantity=--quantity;
	}
    public UUID getProductId()
    {
    	return this.cartItemId.getProductId();
    }
}
