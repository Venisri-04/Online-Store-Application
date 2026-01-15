package com.venisri.orderservice.clients;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import com.venisri.orderservice.responses.*;
import com.venisri.orderservice.entity.Location;

@FeignClient(name="inventoryServiceRead")
public interface InventoryClient {
	@GetMapping("/products/{productId}")
   public List<InventoryLocationResponse> getInventoryIdsWithStockAvailable(@PathVariable UUID productId,@RequestParam int quantity);
}
