

package com.venisri.cartservice.clients;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.venisri.cartservice.response.ProductResponse;

@FeignClient(name="productService")
public interface ProductClient{
	@GetMapping("/products/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable(name="id") UUID productId);
	@PostMapping("/products/by-ids")
	public ResponseEntity<Map<UUID,ProductResponse>> getProductsByIds(@RequestBody List<UUID> productIds);
	@PostMapping("/price/by-ids")
	public ResponseEntity<Map<UUID,Double>> getPriceByIds(@RequestBody List<UUID> productIds);

}
