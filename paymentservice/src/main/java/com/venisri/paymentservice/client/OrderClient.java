package com.venisri.paymentservice.client;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="orderService")
public interface OrderClient {
    @GetMapping("/calculatePaymentAmount/{order-id}")
	public double getPaymentAmount(@PathVariable("order-id")UUID orderId);

	
}
