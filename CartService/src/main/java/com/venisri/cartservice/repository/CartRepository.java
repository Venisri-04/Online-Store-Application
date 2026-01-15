package com.venisri.cartservice.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.venisri.cartservice.enity.Cart;

public interface CartRepository extends JpaRepository<Cart,UUID>{
   @Query("Select c.id from Cart c where c.userId=:userId and c.cartStatus='ACTIVE'") 
   public Optional<UUID> getCartId(@Param(value = "userId")UUID userId);
}
