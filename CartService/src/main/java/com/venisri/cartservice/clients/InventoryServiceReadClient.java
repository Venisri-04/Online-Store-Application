package com.venisri.cartservice.clients;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="InventoryServiceRead")
public interface InventoryServiceReadClient {
	@GetMapping("/products/{id}/available")
	public ResponseEntity<Boolean> checkProductAvailability(@PathVariable(name="id") UUID productId);
}
