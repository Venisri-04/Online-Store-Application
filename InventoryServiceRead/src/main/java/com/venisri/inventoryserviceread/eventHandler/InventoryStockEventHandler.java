package com.venisri.inventoryserviceread.eventHandler;

import java.util.UUID;

import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

import com.venisri.core.events.InventoryStockCreatedEvent;
import com.venisri.core.events.StockReleasedEvent;
import com.venisri.core.events.StockReservedEvent;
import com.venisri.core.events.InventoryStockAddedEvent;
import com.venisri.inventoryserviceread.service.InventoryStockService;

@Component
public class InventoryStockEventHandler {
   InventoryStockService inventoryStockService;
   public InventoryStockEventHandler(InventoryStockService inventoryStockService)
   {
	   this.inventoryStockService=inventoryStockService;
   }
   @EventHandler
   public void handleInventoryStockCreatedEvent(InventoryStockCreatedEvent inventoryStockCreatedEvent)
   {
	   System.out.println("Inside inventoryaSTock CreateEvnt");
	String[] id=inventoryStockCreatedEvent.getInventoryStockId().split(" ");
	inventoryStockService.createInventoryStock(UUID.fromString(id[0]),UUID.fromString(id[1]),inventoryStockCreatedEvent.getAvailableQuantity(),inventoryStockCreatedEvent.getCreatedOn(),inventoryStockCreatedEvent.getUpdatedOn());
   }
	@EventHandler
	public void handleInventoryStockAddedEvent(InventoryStockAddedEvent inventoryStockAddedEvent)
	{
		 System.out.println("Inside inventoryaSTock add Evnt");
		String[] id=inventoryStockAddedEvent.getInventoryStockId().split(" ");
		inventoryStockService.addStock(UUID.fromString(id[0]),UUID.fromString(id[1]),inventoryStockAddedEvent.getQuantity(),inventoryStockAddedEvent.getUpdatedOn());
	}
	@EventHandler
	  public void handleReserveStockEvent(StockReservedEvent stockReservedEvent)
	  {
			System.out.println("inside inventoryevent Handler");
		  String[] id=stockReservedEvent.getInventoryStockId().split(" ");
		  inventoryStockService.reserveStock(UUID.fromString(id[0]),UUID.fromString(id[1]),stockReservedEvent.getQuantity(),stockReservedEvent.getUpdatedOn());
	  }
	   @EventHandler
	   public void handleStockReleasedEvent(StockReleasedEvent stockReleasedEvent)
	   {
		   String[] id=stockReleasedEvent.getInventoryStockId().split(" ");
		   inventoryStockService.releaseStock(UUID.fromString(id[0]),UUID.fromString(id[1]), stockReleasedEvent.getQuantity(),stockReleasedEvent.getUpdatedOn());
	   }
}