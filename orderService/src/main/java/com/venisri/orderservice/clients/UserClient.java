package com.venisri.orderservice.clients;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.venisri.orderservice.records.UserLocationDetailRecord;

@FeignClient(name="userService")
public interface UserClient {
	 @GetMapping("/users/{userId}/location")
	 public UserLocationDetailRecord getUserLocation(@PathVariable(name="userId") UUID userId);
}
