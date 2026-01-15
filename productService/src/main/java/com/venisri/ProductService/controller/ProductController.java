package com.venisri.ProductService.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.venisri.ProductService.response.ProductResponse;
import com.venisri.ProductService.service.ProductService;
import com.venisri.core.enums.ProductCategory;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class ProductController {
  private ProductService productService;
  public ProductController(ProductService productService)
  {
	  this.productService=productService;
  }
  @GetMapping("/products")
  public ResponseEntity<List<ProductResponse>> getAllProducts(@RequestParam(value ="category",required=false) ProductCategory category)
  {
	  List<ProductResponse> productResponses;
	  if(category==null)
	  {
		productResponses= productService.getAllProducts();
	  }
	  else
	  {
		  productResponses= productService.getProductsByCategory(category);
	  }
	 ResponseEntity<List<ProductResponse>> response= ResponseEntity.ok().body(productResponses);
	 return response;
	  
  }
  @GetMapping("/products/{id}")
  public ResponseEntity<ProductResponse> getProductById(@PathVariable("id")UUID ProductId,HttpServletRequest request)
  {
	  System.out.println(request.getRequestURL());
	ProductResponse productResponse=  productService.getProductById(ProductId);
	System.out.println("inside controller");
	ResponseEntity<ProductResponse> response =ResponseEntity.ok().body(productResponse);
	return response;
  }
  @PostMapping("/products/by-ids")
  public ResponseEntity<Map<UUID,ProductResponse>> getProductsByIds(@RequestBody List<UUID> productIds)
  {
	 return ResponseEntity.ok(productService.getProductsByIds(productIds));
  }
  @PostMapping("price/by-ids")
  public ResponseEntity<Map<UUID,Double>> getCostByIds(@RequestBody List<UUID> productIds)
  {
	  return ResponseEntity.ok(productService.getPriceByIds(productIds));
  }

  
  
}
