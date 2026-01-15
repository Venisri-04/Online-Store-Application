package com.venisri.ProductService.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.venisri.ProductService.entity.Product;
import com.venisri.ProductService.records.PriceDetailsRecord;
import com.venisri.core.enums.ProductCategory;

public interface ProductRepository extends JpaRepository<Product,UUID>{
	public List<Product> findByCategory(ProductCategory category);
	@Query("select p from Product p where p.id in :productIds")
	public List<Product> findByProductIds(@Param(value="productIds")List<UUID> productIds);
	
	@Query("select new com.venisri.ProductService.records.PriceDetailsRecord(p.id,p.price) from Product p where p.id in:productIds")
	public List<PriceDetailsRecord> findPriceByProductIds(@Param (value="productIds")List<UUID> productIds);

}
