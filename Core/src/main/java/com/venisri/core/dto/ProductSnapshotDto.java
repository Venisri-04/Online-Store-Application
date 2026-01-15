package com.venisri.core.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductSnapshotDto {
	  UUID productId;
	  String productName;
	  String productDescription;
	  String productDetails;
	  int quantity;
	  double price;
}
