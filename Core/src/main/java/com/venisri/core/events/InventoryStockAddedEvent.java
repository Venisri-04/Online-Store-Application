package com.venisri.core.events;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryStockAddedEvent{
	  private String inventoryStockId;
	   private int quantity;
	   private LocalDateTime updatedOn;
	   public InventoryStockAddedEvent(String inventoryStockId,int quantity, LocalDateTime updatedOn) {
		this.inventoryStockId=inventoryStockId;
		this.quantity = quantity;
		this.updatedOn = updatedOn;
	   }
}