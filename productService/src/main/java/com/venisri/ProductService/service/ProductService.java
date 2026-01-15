package com.venisri.ProductService.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.venisri.ProductService.controller.exceptions.ProductNotFoundException;
import com.venisri.ProductService.entity.Product;
import com.venisri.ProductService.records.PriceDetailsRecord;
import com.venisri.ProductService.repository.ProductRepository;
import com.venisri.ProductService.response.ProductResponse;
import com.venisri.core.enums.ProductCategory;

@Service
public class ProductService {
 private ProductRepository productRepository;
 private ModelMapper modelMapper;
 @Autowired
 public ProductService(ProductRepository productRepository,ModelMapper modelMapper)
 {
	 this.productRepository=productRepository;
	 this.modelMapper=modelMapper;
 }
 public List<ProductResponse> getAllProducts()
 {
	List<Product> products= productRepository.findAll();
	List<ProductResponse> productResponses=new ArrayList<>();
	for(Product product:products)
	{	
	ProductResponse productResponse=modelMapper.map(product, ProductResponse.class);
	productResponses.add(productResponse);
	System.out.println("["+product.getId()+"]");
	}
	return productResponses;
 }
 public Map<UUID,ProductResponse> getProductsByIds(List<UUID> productIds)
 {
	List<Product>products= productRepository.findByProductIds(productIds);
	Map<UUID,ProductResponse> productResponses=new HashMap<>();
	for(Product product:products)
	{
	productResponses.put(product.getId(),modelMapper.map(product, ProductResponse.class));
	}
	return productResponses;
 }
 public ProductResponse getProductById(UUID productId)
 {
	 System.out.println("inside service");
	Optional<Product> productOptional= productRepository.findById(productId);
	Product product= productOptional.orElseThrow(()->new ProductNotFoundException(productId));
	ProductResponse productResponse =modelMapper.map(product, ProductResponse.class);
	return productResponse;
 }
 public List<ProductResponse> getProductsByCategory(ProductCategory category){
		List<Product> products= productRepository.findByCategory(category);
		List<ProductResponse> productResponses=new ArrayList<>();
		for(Product product:products)
		{	
		ProductResponse productResponse=modelMapper.map(product, ProductResponse.class);
		productResponses.add(productResponse);
		}
		return productResponses;
 }
 public Map<UUID,Double> getPriceByIds(List<UUID> productIds) {
	 Map<UUID,Double> priceByIdsMap=new HashMap<>();
	 List<PriceDetailsRecord> priceDetails= productRepository.findPriceByProductIds(productIds);
	 for(PriceDetailsRecord priceDetail:priceDetails)
	 {
		 priceByIdsMap.put(priceDetail.producId(),priceDetail.price());
	 }
	return priceByIdsMap;
 }

}
