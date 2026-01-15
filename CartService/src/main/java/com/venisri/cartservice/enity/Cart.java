package com.venisri.cartservice.enity;

import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;

import com.venisri.cartservice.enums.CartStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name="carts")
public class Cart {
	@Id
	@Column(name = "id", columnDefinition = "VARCHAR(36)")
	@JdbcTypeCode(Types.VARCHAR)
	private UUID id;
	@Column(name="user_id",columnDefinition = "VARCHAR(36)")
	@JdbcTypeCode(Types.VARCHAR)
	private UUID userId;
	@Column(name="created_on")
	private LocalDateTime createdOn;
	@Column(name="updated_on")
	private LocalDateTime updatedOn;
	@Column(name="cart_status")
	@Enumerated(EnumType.STRING)
	private CartStatus cartStatus;
	@OneToMany(mappedBy="cartItemId.cart")
	private List<CartItem> cartItems=new ArrayList<>();
	public void addCartItem(CartItem cartItem)
	{
	this.cartItems.add(cartItem);
	}
	public Cart(UUID id,UUID userId,LocalDateTime createdOn, LocalDateTime updatedOn)
	{
		this.id=id;
		this.userId=userId;
		this.createdOn=createdOn;
		this.updatedOn=updatedOn;
		this.cartStatus=CartStatus.ACTIVE;
		this.cartItems=new ArrayList();
	}
}
