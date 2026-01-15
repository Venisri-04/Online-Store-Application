package com.venisri.inventoryserviceread.entity;


import java.sql.Types;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class InventoryStockId {
 @ManyToOne(fetch=FetchType.LAZY)
 @JoinColumn(name="inventory_id",insertable=false,updatable=false)
 private Inventory inventory;
@Column(name="product_id",columnDefinition = "VARCHAR(36)")
@JdbcTypeCode(Types.VARCHAR)
 private UUID productId;
}
