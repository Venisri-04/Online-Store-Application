package com.venisri.inventoryserviceread.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.venisri.inventoryserviceread.entity.Inventory;
import com.venisri.inventoryserviceread.records.InventoryLocationDetailRecord;

public interface InventoryRepository extends JpaRepository<Inventory, UUID> {
    @Query("select new com.venisri.inventoryserviceread.records.InventoryLocationDetailRecord(i.id,i.location) from Inventory i join InventoryStock is on i.id=is.inventoryStockId.inventory.id and is.inventoryStockId.productId=:productId and is.availableQuantity>=:quantity")
    public List<InventoryLocationDetailRecord> getInventoryIdsWithStockAvailable(@Param(value = "productId") UUID productId,@Param(value="quantity") int quanity);
}
