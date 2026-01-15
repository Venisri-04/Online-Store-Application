package com.venisri.paymentservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.venisri.paymentservice.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment,UUID>{

}
