package com.venisri.core.commands;

import java.time.LocalDateTime;
import java.util.UUID;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class AddStockCommand{
	   @TargetAggregateIdentifier
	   private String inventoryStockId;
	   private int quantity;
	   public AddStockCommand(String inventoryStockId, int quantity) {
		this.inventoryStockId=inventoryStockId;
		this.quantity = quantity;
	   }
}