package com.venisri.inventoryserviceread.exceptions;


import java.util.UUID;

public class InventoryStockNotFoundException extends RuntimeException{
	  public InventoryStockNotFoundException(UUID inventoryId,UUID productId)
	  {
		  super("Product with id: "+productId+" is not found in the inventory with Id: "+inventoryId);
	  }
	}