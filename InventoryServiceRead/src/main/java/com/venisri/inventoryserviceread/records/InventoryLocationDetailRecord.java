package com.venisri.inventoryserviceread.records;

import java.util.UUID;

import com.venisri.inventoryserviceread.entity.Location;

public record InventoryLocationDetailRecord(UUID inventoryId,Location location) {

}
