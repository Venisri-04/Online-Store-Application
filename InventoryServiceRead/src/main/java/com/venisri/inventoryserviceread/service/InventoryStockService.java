package com.venisri.inventoryserviceread.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;

import com.venisri.inventoryserviceread.exceptions.InventoryStockNotFoundException;
import com.venisri.inventoryserviceread.entity.Inventory;
import com.venisri.inventoryserviceread.entity.InventoryStock;
import com.venisri.inventoryserviceread.entity.InventoryStockId;
import com.venisri.inventoryserviceread.exceptions.InventoryNotFoundException;
import com.venisri.inventoryserviceread.repository.InventoryRepository;
import com.venisri.inventoryserviceread.repository.InventoryStockRepository;
import com.venisri.inventoryserviceread.responses.InventoryStockResponse;

import jakarta.transaction.Transactional;

@Service
public class InventoryStockService {
	 private InventoryRepository inventoryRepository;
	 private InventoryStockRepository inventoryStockRepository;
	 private ModelMapper modelMapper;
	 public InventoryStockService(InventoryStockRepository inventoryStockRepository,InventoryRepository inventoryRepository,ModelMapper modelMapper)
	 {
		 this.inventoryStockRepository=inventoryStockRepository;
		 this.inventoryRepository=inventoryRepository;
		 this.modelMapper=modelMapper;
	 }
	 @Transactional
	  public void createInventoryStock(UUID inventoryId,UUID productId,int quantity,LocalDateTime createdOn,LocalDateTime updatedOn)
	  {
		  System.out.println("Inside Inventory Service create"+productId);
		  Optional<Inventory> inventoryOptional=inventoryRepository.findById(inventoryId);
		 Inventory inventory= inventoryOptional.orElseThrow(()->new InventoryNotFoundException(inventoryId));
		  InventoryStockId inventoryStockId=new InventoryStockId(inventory,productId);
		  InventoryStock inventoryStock=new InventoryStock(inventoryStockId,quantity,0,createdOn,updatedOn);
		  inventory.addInventoryStocks(inventoryStock);
		  inventoryStockRepository.save(inventoryStock);
		  
	  }
	  @Transactional
	  public void addStock(UUID inventoryId, UUID productId,int quantity,LocalDateTime updatedOn)
	  {
		  System.out.println("add stock service");
		  InventoryStock inventoryStock= getInventoryStockById(inventoryId,productId);
		  inventoryStock.setAvailableQuantity(inventoryStock.getAvailableQuantity()+quantity);
		  inventoryStock.setUpdatedOn(updatedOn);
	  }
	  @Transactional
	  public void reserveStock(UUID inventoryId, UUID productId,int quantity,LocalDateTime updatedOn)
	  {
		  InventoryStock inventoryStock= getInventoryStockById(inventoryId,productId);
			  inventoryStock.setAllocatedQuantity(inventoryStock.getAllocatedQuantity()+quantity);
			  inventoryStock.setAvailableQuantity(inventoryStock.getAvailableQuantity()-quantity);
			  inventoryStock.setUpdatedOn(updatedOn);

	  }
	  @Transactional
	  public void releaseStock(UUID inventoryId, UUID productId,int quantity,LocalDateTime updatedOn)
	  {
          InventoryStock inventoryStock= getInventoryStockById(inventoryId,productId);
			  inventoryStock.setAvailableQuantity(inventoryStock.getAvailableQuantity()+quantity);
			  inventoryStock.setAllocatedQuantity(inventoryStock.getAllocatedQuantity()-quantity);
			  inventoryStock.setUpdatedOn(updatedOn);
		  
	  }
	  
	  public InventoryStock getInventoryStockById(UUID inventoryId, UUID productId)
	  {
		  Optional<Inventory> inventoryOptional=inventoryRepository.findById(inventoryId);
		  Inventory inventory= inventoryOptional.orElseThrow(()->new InventoryNotFoundException(inventoryId));
		  InventoryStockId inventoryStockId=new InventoryStockId(inventory,productId);
		  Optional<InventoryStock> inventoryStockOptional=inventoryStockRepository.findById(inventoryStockId);
		  InventoryStock inventoryStock = inventoryStockOptional.orElseThrow(()->new InventoryStockNotFoundException(inventoryId,productId));
		 return inventoryStock;
		  
	  }
	  public InventoryStockResponse getInventoryStockResponseById(UUID inventoryId, UUID productId)
	  {
		  Optional<Inventory> inventoryOptional=inventoryRepository.findById(inventoryId);
		  Inventory inventory= inventoryOptional.orElseThrow(()->new InventoryNotFoundException(inventoryId));
		  InventoryStockId inventoryStockId=new InventoryStockId(inventory,productId);
		  Optional<InventoryStock> inventoryStockOptional=inventoryStockRepository.findById(inventoryStockId);
		  InventoryStock inventoryStock = inventoryStockOptional.get();
		  return  modelMapper.map(inventoryStock, InventoryStockResponse.class);
		  
	  }
	  public List<InventoryStockResponse> getInventoryStocksResponse()
	  {
		 List<InventoryStock> inventoryStocks= inventoryStockRepository.findAll();
		 List<InventoryStockResponse> inventoryStocksResponse=new ArrayList<>();
		 for(InventoryStock inventoryStock:inventoryStocks)
		 {
			 inventoryStocksResponse.add(modelMapper.map(inventoryStock, InventoryStockResponse.class));
		 }
		 return inventoryStocksResponse;
	  }
	  public boolean checkProductAvailability(UUID productId) {
		// TODO Auto-generated method stub
		 if(inventoryStockRepository.checkProductAvailability(productId)>=1)
		 {
			 return true;
		 }
		 return false;
	  }
}
