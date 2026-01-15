package com.venisri.core.events;



import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class InventoryStockCreatedEvent {
	   private String inventoryStockId;
	   private int availableQuantity;
	   private LocalDateTime createdOn;
	   private LocalDateTime updatedOn;
	   public InventoryStockCreatedEvent(String inventoryStockId, int availableQuantity, LocalDateTime createdOn,
			LocalDateTime updatedOn) {
        this.inventoryStockId=inventoryStockId;
		this.availableQuantity = availableQuantity;
		this.createdOn = createdOn;
		this.updatedOn = updatedOn;
	   }
	   
       
}
