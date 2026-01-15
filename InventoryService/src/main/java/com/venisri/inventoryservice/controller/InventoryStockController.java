


package com.venisri.inventoryservice.controller;

import java.time.LocalDateTime;
import java.util.UUID;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.venisri.core.commands.AddStockCommand;
import com.venisri.core.commands.CreateInventoryStockCommand;


@RestController
public class InventoryStockController {
   private CommandGateway commandGateway;
   
  public InventoryStockController(CommandGateway commandGateway)
  {
	  this.commandGateway=commandGateway;
  }
  @PostMapping("/inventories/{inventoryId}/products/{productId}")
  @ResponseStatus(HttpStatus.CREATED)
  public void createInventoryStock(@PathVariable(name="inventoryId")UUID inventoryId,@PathVariable(name="productId")UUID productId,@RequestBody(required=true) int quantity)
  {
	  commandGateway.send(new CreateInventoryStockCommand(inventoryId+" "+productId,quantity));
  }
  @PatchMapping("/inventories/{inventoryId}/products/{productId}/add-stock") 
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void addStock(@PathVariable(name="inventoryId") UUID inventoryId,@PathVariable(name="productId")UUID productId,@RequestBody(required=true) int quantity)
  {
	  commandGateway.send(new AddStockCommand(inventoryId+" "+productId,quantity));
  }

}
