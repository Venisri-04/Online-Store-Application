package com.venisri.orderservice.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.venisri.orderservice.entity.Order;
import com.venisri.orderservice.entity.OrderItem;
import com.venisri.orderservice.records.UserLocationDetailRecord;
import com.venisri.orderservice.repository.OrderRepository;
import com.venisri.orderservice.clients.InventoryClient;
import com.venisri.orderservice.clients.UserClient;
import com.venisri.orderservice.comparators.NearestInventoryComparator;
import com.venisri.orderservice.entity.Location;
import com.venisri.orderservice.responses.*;

@Service
public class OrderService {
  private OrderRepository orderRepository; 
  private InventoryClient inventoryClient;
  private UserClient userClient;
  @Autowired
  public OrderService(OrderRepository orderRepository,InventoryClient inventoryClient,UserClient userClient)
  {
	  this.orderRepository=orderRepository;
	  this.inventoryClient=inventoryClient;
	  this.userClient=userClient;
  }
  public double calculatePaymentAmount(UUID orderId)
  {
	  Optional<Order> order=orderRepository.findById(orderId);
	  double amount =order.get().getOrderItems().stream().map(orderItem->orderItem.getUnitPrice()*orderItem.getQuantity()).mapToDouble(a->a).sum();
	  return amount;
  }
  
  public UUID getInventoryToReserveProduct(UUID productId,int quantity,UUID userId)
  {
	 List<InventoryLocationResponse> inventoriesLocations=inventoryClient.getInventoryIdsWithStockAvailable(productId,quantity);
	 System.out.println(inventoriesLocations);
	 UserLocationDetailRecord userLocationDetailRecord =userClient.getUserLocation(userId);
	  Set<InventoryLocationResponse> iventoriesSet=new TreeSet<>(new NearestInventoryComparator(userLocationDetailRecord.xCoordinate(),userLocationDetailRecord.yCoordinate()));
	  for(InventoryLocationResponse inventoryLocation:inventoriesLocations)
	 {
		iventoriesSet.add(inventoryLocation);
	 }
	 InventoryLocationResponse nearestInventory= iventoriesSet.iterator().next();
	 System.out.println(nearestInventory);
	 return nearestInventory.getInventoryId();
 }
     
}
