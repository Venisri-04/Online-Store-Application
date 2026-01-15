package com.venisri.inventoryserviceread.queries;

import java.util.UUID;

import com.venisri.inventoryserviceread.entity.InventoryStockId;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class FindInventoryStockByIdQuery {
  private UUID inventoryId;
  private UUID productId;
  public FindInventoryStockByIdQuery(UUID inventoryId, UUID productId)
  {
	  this.inventoryId=inventoryId;
	  this.productId=productId;
  }
}
