package com.venisri.inventoryserviceread.queryHandler;

import java.util.List;
import org.slf4j.Logger;

import org.axonframework.queryhandling.QueryHandler;


import com.venisri.inventoryserviceread.queries.FindInventoryStockByIdQuery;
import com.venisri.inventoryserviceread.queries.FindInventoryStocksQuery;
import com.venisri.inventoryserviceread.responses.InventoryStockResponse;
import com.venisri.inventoryserviceread.service.InventoryStockService;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

@Component
@Slf4j
public class InventoryStockQueryHandler {
	private InventoryStockService inventoryStockService;
	public InventoryStockQueryHandler(InventoryStockService inventoryStockService)
	{
		this.inventoryStockService=inventoryStockService;
	}
	@QueryHandler
    public InventoryStockResponse handleFindInventoryStockByIdQuery(FindInventoryStockByIdQuery  findInventoryStockByIdQuery)
    {
      return inventoryStockService.getInventoryStockResponseById(findInventoryStockByIdQuery.getInventoryId(),findInventoryStockByIdQuery.getProductId());
    }
    @QueryHandler
    public List<InventoryStockResponse> handleFindInventoryStocksQuery(FindInventoryStocksQuery  findInventoryStocksQuery)
    {
	  log.info("Inside Query Handler");
      return inventoryStockService.getInventoryStocksResponse();
    }
}
