package com.venisri.inventoryserviceread.responses;

import java.util.UUID;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryLocationResponse {
 private UUID inventoryId;
 private double xCoordinate;
 private double yCoordinate;
}
