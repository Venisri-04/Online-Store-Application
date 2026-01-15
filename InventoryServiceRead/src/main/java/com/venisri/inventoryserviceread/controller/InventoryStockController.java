package com.venisri.inventoryserviceread.controller;

import java.util.List;
import java.util.UUID;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.venisri.core.commands.CreateInventoryStockCommand;
import com.venisri.inventoryserviceread.entity.InventoryStock;
import com.venisri.inventoryserviceread.entity.InventoryStockId;
import com.venisri.inventoryserviceread.queries.FindInventoryStockByIdQuery;
import com.venisri.inventoryserviceread.queries.FindInventoryStocksQuery;
import com.venisri.inventoryserviceread.responses.InventoryStockResponse;
import com.venisri.inventoryserviceread.service.InventoryStockService;

@RestController
public class InventoryStockController {
	
	 private QueryGateway queryGateway;
	 private InventoryStockService inventoryStockService;
	 public InventoryStockController(QueryGateway queryGateway,InventoryStockService inventoryStockService)
	 {
		 this.queryGateway=queryGateway;
		 this.inventoryStockService=inventoryStockService;
	 }
	  @GetMapping("/inventories/{inventoryId}/products/{productId}")
	  public ResponseEntity<InventoryStockResponse> getInventoryStock(@PathVariable(name="inventoryId")UUID inventoryId,@PathVariable(name="productId")UUID productId)
	  {
		 InventoryStockResponse inventoryStockResponse = queryGateway.query(new FindInventoryStockByIdQuery(inventoryId,productId),ResponseTypes.instanceOf(InventoryStockResponse.class)).join();
		 return ResponseEntity.ok(inventoryStockResponse);
	  }
	  @GetMapping("/inventoryStocks")
	  public ResponseEntity<List<InventoryStockResponse>> getInventoryStocks()
	  {
		  System.out.println("inside cpntroller");
		  List<InventoryStockResponse> inventoryStockResponses=queryGateway.query(new FindInventoryStocksQuery(),ResponseTypes.multipleInstancesOf(InventoryStockResponse.class)).join();
		  return ResponseEntity.ok(inventoryStockResponses);
	  }
	  
	  @GetMapping("/products/{id}/available")
	  public ResponseEntity<Boolean> checkProductAvailability(@PathVariable(name="id") UUID productId)
	  {
		  System.out.println("inside cpntroller");
		 boolean isAvailable= inventoryStockService.checkProductAvailability(productId);
		 return ResponseEntity.ok(isAvailable);
		  
	  }
}
