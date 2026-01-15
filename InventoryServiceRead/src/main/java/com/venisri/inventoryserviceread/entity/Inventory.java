package com.venisri.inventoryserviceread.entity;


import jakarta.persistence.ManyToOne;
import java.sql.Types;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.JoinColumn;

@Data
@NoArgsConstructor
@Entity
@Table(name="inventories")
public class Inventory {
	@Id
	@Column(name = "id", columnDefinition = "VARCHAR(36)")
	@JdbcTypeCode(Types.VARCHAR)
   private UUID id;
   private String code;
   private String address;
   @ManyToOne
   @JoinColumn(name="city_id")
   private Location location;
   @OneToMany(mappedBy ="inventoryStockId.inventory")
   List<InventoryStock> inventoryStocks;
   public void addInventoryStocks(InventoryStock inventoryStock)
   {
	   this.inventoryStocks.add(inventoryStock);
   }
}

