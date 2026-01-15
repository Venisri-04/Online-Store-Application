package com.venisri.inventoryserviceread.responses;


import java.time.LocalDateTime;
import java.util.UUID;

import com.venisri.inventoryserviceread.entity.InventoryStockId;

import jakarta.persistence.Column;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class InventoryStockResponse {
   private UUID productId;
   private int availableQuantity;
   private int allocatedQuantity;
   private LocalDateTime createdOn;
   private LocalDateTime updatedOn;
}
