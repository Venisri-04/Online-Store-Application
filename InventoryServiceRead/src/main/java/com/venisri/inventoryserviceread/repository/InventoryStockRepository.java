package com.venisri.inventoryserviceread.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.venisri.inventoryserviceread.entity.Inventory;
import com.venisri.inventoryserviceread.entity.InventoryStock;
import com.venisri.inventoryserviceread.entity.InventoryStockId;

public interface InventoryStockRepository extends JpaRepository<InventoryStock, InventoryStockId>{
    @Query("select count(*) from InventoryStock is where is.inventoryStockId.productId = :productId and is.availableQuantity>=1")
	public int checkProductAvailability(@Param(value="productId") UUID productId);
}