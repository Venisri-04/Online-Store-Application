package com.venisri.cartservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.venisri.cartservice.enity.CartItem;
import com.venisri.cartservice.enity.CartItemId;

public interface CartItemRepository extends JpaRepository<CartItem,CartItemId>{

}
