package com.venisri.inventoryserviceread.responses;


import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.venisri.inventoryserviceread.entity.InventoryStock;

import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class InventoryResponse {
	   private UUID id;
	   private String code;
	   private String address;
	   private String city;
	   List<InventoryStockResponse> inventoryStockResponses;
}
