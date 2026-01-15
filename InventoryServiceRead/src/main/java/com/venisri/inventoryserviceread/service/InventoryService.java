package com.venisri.inventoryserviceread.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.venisri.inventoryserviceread.responses.InventoryLocationResponse;
import com.venisri.inventoryserviceread.responses.InventoryResponse;
import com.venisri.inventoryserviceread.responses.InventoryStockResponse;

import com.venisri.inventoryserviceread.entity.Inventory;
import com.venisri.inventoryserviceread.entity.InventoryStock;
import com.venisri.inventoryserviceread.entity.Location;
import com.venisri.inventoryserviceread.exceptions.InventoryNotFoundException;
import com.venisri.inventoryserviceread.records.InventoryLocationDetailRecord;
import com.venisri.inventoryserviceread.repository.InventoryRepository;

@Service
public class InventoryService {
  private InventoryRepository inventoryRepository;
  private ModelMapper modelMapper;
  @Autowired
  public void InventoryService(InventoryRepository inventoryRepository, ModelMapper modelMapper)
  {
	  this.inventoryRepository=inventoryRepository;
	  this.modelMapper=modelMapper;
  }
  
  public InventoryResponse getInventory(UUID inventoryId)
  {
	 Optional<Inventory> inventoryOptional= inventoryRepository.findById(inventoryId);
	 Inventory inventory=inventoryOptional.orElseThrow(()->new InventoryNotFoundException(inventoryId));
	 InventoryResponse inventoryResponse = modelMapper.map(inventory, InventoryResponse.class);
	 inventoryResponse.setCity(inventory.getLocation().getCity());
	 List<InventoryStockResponse> inventoryStockResponses=	toListOfInventoryStockResponses(inventory.getInventoryStocks());
		inventoryResponse.setInventoryStockResponses(inventoryStockResponses);
		return inventoryResponse;
  }

  public List<InventoryResponse> getInventories() {
	  List<Inventory> inventories=inventoryRepository.findAll();
	  List<InventoryResponse> inventoryResponses=new ArrayList<>();
	  for(Inventory inventory:inventories)
	  {
		 InventoryResponse inventoryResponse= modelMapper.map(inventory, InventoryResponse.class);
		 inventoryResponse.setCity(inventory.getLocation().getCity());
		 List<InventoryStockResponse> inventoryStockResponses=	toListOfInventoryStockResponses(inventory.getInventoryStocks());
		inventoryResponse.setInventoryStockResponses(inventoryStockResponses);
		inventoryResponses.add(inventoryResponse);
	  }
	return inventoryResponses;
  }
  public List<InventoryStockResponse> toListOfInventoryStockResponses(List<InventoryStock> inventoryStocks)
  {
	  List<InventoryStockResponse> inventoryStockResponses=  inventoryStocks.stream().map(is->
	   { InventoryStockResponse inventoryStockResponse =modelMapper.map(is,InventoryStockResponse.class);
	     inventoryStockResponse.setProductId(is.getInventoryStockId().getProductId());
	     inventoryStockResponse.setAvailableQuantity(is.getAvailableQuantity());
	     inventoryStockResponse.setAllocatedQuantity(is.getAllocatedQuantity());
	     inventoryStockResponse.setUpdatedOn(is.getUpdatedOn());
	     return inventoryStockResponse;
	   }).toList();
	  return inventoryStockResponses;
  }

  public List<InventoryLocationResponse> getInventoryWithStockAvailable(UUID productId, int quantity) {
   List<InventoryLocationDetailRecord> inventoryLocaionDeailRecords= inventoryRepository.getInventoryIdsWithStockAvailable(productId, quantity);
   List<InventoryLocationResponse> inventoryLocationResponses=new ArrayList<>();
   for(InventoryLocationDetailRecord inventoryLocationDetailRecord:inventoryLocaionDeailRecords)
   {
	   inventoryLocationResponses.add(new InventoryLocationResponse(inventoryLocationDetailRecord.inventoryId(),inventoryLocationDetailRecord.location().getXCoordinate(),inventoryLocationDetailRecord.location().getYCoordinate()));
   }
	return inventoryLocationResponses;
  }
}
