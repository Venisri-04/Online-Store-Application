package com.venisri.cartservice.response;

import java.time.LocalDateTime;
import java.util.UUID;

import com.venisri.core.enums.ProductCategory;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class ProductResponse {

    private UUID id;
    private String name;
    private String description;
    private double price;
    private ProductCategory category;
    private String details;
    private LocalDateTime createdOn;
    private LocalDateTime updatedOn;

}
