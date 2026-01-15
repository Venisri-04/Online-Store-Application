package com.venisri.inventoryserviceread.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.venisri.inventoryserviceread.entity.Location;
import com.venisri.inventoryserviceread.responses.InventoryLocationResponse;
import com.venisri.inventoryserviceread.responses.InventoryResponse;
import com.venisri.inventoryserviceread.service.InventoryService;

@RestController
public class InventoryController {
   private InventoryService inventoryService;
   @Autowired
   public void InventoryController(InventoryService inventoryService)
   {
	   this.inventoryService=inventoryService;
   }
   @GetMapping("/inventories/{id}")
   public ResponseEntity<InventoryResponse> getInventory(@PathVariable(name="id")UUID inventoryId)
   {
	  return ResponseEntity.ok(inventoryService.getInventory(inventoryId));
   }
   @GetMapping("/inventories")
   public ResponseEntity<List<InventoryResponse>> getInventories()
   {
	   return ResponseEntity.ok(inventoryService.getInventories());
   }
   @GetMapping("/products/{productId}")
   public ResponseEntity<List<InventoryLocationResponse>> getInventoryWithStockAvailable(@PathVariable(name ="productId") UUID productId,@RequestParam(name="quantity") int quantity)
   {
	   System.out.println("inside controller");
	   return ResponseEntity.ok(inventoryService.getInventoryWithStockAvailable(productId,quantity));
   }
}
