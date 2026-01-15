package com.venisri.core.commands;

import java.util.UUID;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class ReserveStockCommand {
	     private UUID orderId;
	     @TargetAggregateIdentifier
         private String inventoryStockId;
	     private int quantity;
	     
}
