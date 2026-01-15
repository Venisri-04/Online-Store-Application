package com.venisri.orderservice.responses;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryLocationResponse {
 private UUID inventoryId;
 private double xCoordinate;
 private double yCoordinate;
}
