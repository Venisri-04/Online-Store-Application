package com.venisri.ProductService.entity;

import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;


import com.venisri.core.enums.ProductCategory;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

@Entity
@Table(name="products")
public class Product {
	@Id
	 @Column(name = "id", columnDefinition = "VARCHAR(36)")
	@JdbcTypeCode(Types.VARCHAR)
    private UUID id;
    private String name;
    private String description;
    private double price;
    @Enumerated(EnumType.STRING)
    private ProductCategory category;
    private String details;
    @Column(name="created_on")
    private LocalDateTime createdOn;
    @Column(name ="updated_on")
    private LocalDateTime updatedOn;
}
