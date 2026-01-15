package com.venisri.inventoryservice.aggregate;

import java.time.LocalDateTime;
import java.util.UUID;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import com.venisri.core.commands.AddStockCommand;
import com.venisri.core.commands.CreateInventoryStockCommand;
import com.venisri.core.commands.ReleaseStockCommand;
import com.venisri.core.commands.ReserveStockCommand;
import com.venisri.core.events.StockReleasedEvent;
import com.venisri.core.events.StockReservedEvent;
import com.venisri.core.events.InventoryStockAddedEvent;
import com.venisri.core.events.InventoryStockCreatedEvent;
import com.venisri.inventoryservice.exceptions.InsufficientStockException;

import lombok.Data;

@Data
@Aggregate
public class InventoryStockAggregate {
   @AggregateIdentifier
   private String inventoryStockId;
   private int availableQuantity;
   private int allocatedQuantity;
   private LocalDateTime createOn;
   private LocalDateTime updatedOn;
   public InventoryStockAggregate()
   {
   }
   @CommandHandler
   public InventoryStockAggregate(CreateInventoryStockCommand createInventoryStockCommand)
   {
	   if(createInventoryStockCommand.getAvailableQuantity()>0)
	   {
	   AggregateLifecycle.apply(new InventoryStockCreatedEvent(createInventoryStockCommand.getInventoryStockId(),createInventoryStockCommand.getAvailableQuantity(),LocalDateTime.now(),LocalDateTime.now()));
	   }
   }
   @CommandHandler
   public void handleAddStockCommand(AddStockCommand addStockCommand)
   {
	   System.out.println("Inside Add Stock Command Handler");
	   if(addStockCommand.getQuantity()<=0)
	   {
		   throw new IllegalStateException("Quantity must be greater than 0");
	   }
	   AggregateLifecycle.apply(new InventoryStockAddedEvent(addStockCommand.getInventoryStockId(),addStockCommand.getQuantity(),LocalDateTime.now()));
   }
   @CommandHandler
   public void handleReserveStockCommand(ReserveStockCommand reserveStockCommand)
   {
	   if(this.availableQuantity<reserveStockCommand.getQuantity())
	   {
		   throw new InsufficientStockException("Quantity must be lesser or equal to available Quantity");
	   }
	   AggregateLifecycle.apply(new StockReservedEvent(reserveStockCommand.getOrderId(),reserveStockCommand.getInventoryStockId(),reserveStockCommand.getQuantity(),LocalDateTime.now()));
   }
   @CommandHandler
   public void handleReleaseStockCommand(ReleaseStockCommand releaseStockCommand)
   {
	   if(this.allocatedQuantity<releaseStockCommand.getQuantity())
	   {
		   throw new IllegalStateException("Quantity must be lesser or equal to allocated Quantity");
	   }
	   AggregateLifecycle.apply(new StockReleasedEvent(releaseStockCommand.getInventoryStockId(),releaseStockCommand.getQuantity(),releaseStockCommand.getOrderId(),LocalDateTime.now()));
   }

   @EventSourcingHandler
   public void on(InventoryStockCreatedEvent inventoryStockCreatedEvent)
   {
	   this.setInventoryStockId(inventoryStockCreatedEvent.getInventoryStockId());
	   this.setAvailableQuantity(inventoryStockCreatedEvent.getAvailableQuantity());
	   this.setCreateOn(inventoryStockCreatedEvent.getCreatedOn());
	   this.setUpdatedOn(inventoryStockCreatedEvent.getUpdatedOn());
   }
   @EventSourcingHandler
   public void on(InventoryStockAddedEvent inventoryStockAddedEvent)
   {
	   System.out.println("Inside Add Stock event Handler");
	   this.inventoryStockId=inventoryStockAddedEvent.getInventoryStockId();
	   this.availableQuantity+=inventoryStockAddedEvent.getQuantity();
	   this.updatedOn=inventoryStockAddedEvent.getUpdatedOn();
   }
   @EventSourcingHandler
   public void on(StockReservedEvent stockReservedEvent)
   {
	   System.out.println("reserve stock event handler");
	   this.inventoryStockId=stockReservedEvent.getInventoryStockId();
	   this.allocatedQuantity+=stockReservedEvent.getQuantity();
	   this.availableQuantity-=stockReservedEvent.getQuantity();
	   this.updatedOn=stockReservedEvent.getUpdatedOn();
   }
   @EventSourcingHandler
   public void on(StockReleasedEvent releaseStockEvent)
   {
	   System.out.println("Stock released");
	   this.inventoryStockId=releaseStockEvent.getInventoryStockId();
	   this.allocatedQuantity-=releaseStockEvent.getQuantity();
	   this.availableQuantity+=releaseStockEvent.getQuantity();
	   this.updatedOn=releaseStockEvent.getUpdatedOn();
   }
}
