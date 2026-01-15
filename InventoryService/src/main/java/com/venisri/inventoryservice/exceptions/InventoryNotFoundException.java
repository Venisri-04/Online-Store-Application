package com.venisri.inventoryservice.exceptions;

import java.util.UUID;

public class InventoryNotFoundException extends RuntimeException{
  public InventoryNotFoundException(UUID inventoryId)
  {
	  super("Inventory with id: " +inventoryId+" is not found");
  }

}
