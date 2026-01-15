package com.venisri.core.dto;

import java.util.UUID;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AllocateStockInfoDto {
	   private UUID productId;
	   private int quantity;
}
