package com.venisri.core.commands;


import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class CreateInventoryStockCommand {
	private String inventoryStockId;
   private int availableQuantity;
   public CreateInventoryStockCommand(String inventoryStockId,int availableQuantity) {
	this.inventoryStockId=inventoryStockId;
	this.availableQuantity = availableQuantity;
   }
}
