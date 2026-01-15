package com.venisri.inventoryservice.exceptions;

import java.util.UUID;

public class InventoryStockNotFoundException extends RuntimeException{
	  public InventoryStockNotFoundException(UUID inventoryStockId)
	  {
		  super("Inventory with id: " +inventoryStockId+" is not found");
	  }
	}