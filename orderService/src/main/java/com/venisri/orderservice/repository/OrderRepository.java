package com.venisri.orderservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.venisri.orderservice.entity.Order;

public interface OrderRepository extends JpaRepository<Order, UUID> {

}
