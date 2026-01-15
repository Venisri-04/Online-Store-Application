package com.venisri.inventoryserviceread.entity;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@Entity
@Table(name="inventory_stock")
public class InventoryStock {
	@EmbeddedId
	private InventoryStockId inventoryStockId;
	@Column(name="available_quantity")
   private int availableQuantity;
	@Column(name ="allocated_quantity")
   private int allocatedQuantity;
	@Column(name="created_on")
	private LocalDateTime createdOn;
	@Column(name ="last_updated_on")
   private LocalDateTime updatedOn;

	public InventoryStock(InventoryStockId inventoryStockId, int availableQuantity, int allocatedQuantity,
			LocalDateTime createdOn,LocalDateTime updatedOn) {
		super();
		this.inventoryStockId = inventoryStockId;
		this.availableQuantity = availableQuantity;
		this.allocatedQuantity = allocatedQuantity;
		this.createdOn=createdOn;
		this.updatedOn = updatedOn;
	}
   
}

