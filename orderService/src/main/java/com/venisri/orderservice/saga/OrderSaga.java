package com.venisri.orderservice.saga;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.modelling.saga.EndSaga;
import org.axonframework.modelling.saga.SagaEventHandler;
import org.axonframework.modelling.saga.SagaLifecycle;
import org.axonframework.modelling.saga.StartSaga;
import org.axonframework.spring.stereotype.Saga;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.venisri.core.commands.CancelOrderCommand;
import com.venisri.core.commands.ConfirmOrderCommand;
import com.venisri.core.commands.CreateOrderCommand;
import com.venisri.core.commands.InitiatePaymentCommand;
import com.venisri.core.commands.ReleaseStockCommand;
import com.venisri.core.commands.ReserveStockCommand;
import com.venisri.core.events.OrderCancelledEvent;
import com.venisri.core.events.OrderConfirmedEvent;
import com.venisri.core.events.OrderCreatedEvent;
import com.venisri.core.events.PaymentCompletedEvent;
import com.venisri.core.events.PaymentFailedEvent;
import com.venisri.core.events.StockReleasedEvent;
import com.venisri.core.events.StockReservedEvent;
import com.venisri.orderservice.service.OrderService;
import com.venisri.core.dto.AllocateStockInfoDto;
import com.venisri.core.dto.ProductSnapshotDto;
import com.venisri.core.enums.PaymentMode;



@Saga
public class OrderSaga {
	@Autowired
	 CommandGateway commandGateway;
	private UUID orderId;
	private int reservedItems;
	private int releasedItems;
	private int totalItems;
	private PaymentMode paymentMode;
	private Map<UUID,UUID> productInventoryMap;
	@Autowired
	private OrderService orderService;
	private List<AllocateStockInfoDto> allocateStockInfoDtos;
     @StartSaga
     @SagaEventHandler(associationProperty = "orderId")
   public void handleOrderCreatedEvent(OrderCreatedEvent orderCreatedEvent)
     {
    	 System.out.println("inside saga");
    	 this.orderId=orderCreatedEvent.getOrderId();
    	 this.paymentMode=orderCreatedEvent.getPaymentMode();
    	 List<AllocateStockInfoDto> allocateStockInfoDtos=orderCreatedEvent.getProductSnapshotDtos().stream().map(productSnapshotDto->{
             return new AllocateStockInfoDto(productSnapshotDto.getProductId(),productSnapshotDto.getQuantity());
    	 }).toList();
    	 this.allocateStockInfoDtos=allocateStockInfoDtos;
    	 totalItems=allocateStockInfoDtos.size();
    	 productInventoryMap=new HashMap<>();
       	 for(AllocateStockInfoDto allocateStockInfoDto:allocateStockInfoDtos)
       	 {
       	     UUID inventoryIdToReserve=	orderService.getInventoryToReserveProduct(allocateStockInfoDto.getProductId(),allocateStockInfoDto.getQuantity(),orderCreatedEvent.getUserId());
       		 productInventoryMap.put(allocateStockInfoDto.getProductId(), inventoryIdToReserve);
       		 System.out.println("inside for loop");
       		 commandGateway.send(new ReserveStockCommand(orderCreatedEvent.getOrderId(),inventoryIdToReserve+" "+allocateStockInfoDto.getProductId(),allocateStockInfoDto.getQuantity()));
       	 }
     }
     @SagaEventHandler(associationProperty = "orderId")
     public void handleStockReservedEvent(StockReservedEvent stockReservedEvent)
     { 
    	 System.out.println("Order saga -handled stockreservedEvent"+totalItems);
    	 UUID paymentId =UUID.randomUUID();
    	 reservedItems++;
    	 if(reservedItems==totalItems)
    	 {
    		 System.out.println("Order saga -handled stockreservedEvent - inside if");
    		 double paymentAmount=orderService.calculatePaymentAmount(stockReservedEvent.getOrderId());
    		 SagaLifecycle.associateWith("paymentId",paymentId.toString());
    		 commandGateway.send(new InitiatePaymentCommand(paymentId,stockReservedEvent.getOrderId(),paymentAmount,this.paymentMode));
    	 }
     }
     @SagaEventHandler(associationProperty="paymentId")
     public void handlePaymentCompletedEvent(PaymentCompletedEvent paymentCompletedEvent)
     {
    	 System.out.println("payment Completed");
    	 commandGateway.send(new ConfirmOrderCommand(paymentCompletedEvent.getOrderId()));
     }
     @EndSaga
     @SagaEventHandler(associationProperty="orderId")
     public void handleOrderConfirmedEvent(OrderConfirmedEvent orderConfirmedEvent)
     {
    	 
     }
     @SagaEventHandler(associationProperty="paymentId")
     public void handlePaymentFailedEvent(PaymentFailedEvent paymentFailedEvent)
     {
    	 System.out.println("Inside payment failed event handler");
    	 for(AllocateStockInfoDto allocateStockInfoDto:allocateStockInfoDtos)
    	 {
    		 commandGateway.send(new ReleaseStockCommand(productInventoryMap.get(allocateStockInfoDto.getProductId())+" "+allocateStockInfoDto.getProductId(),allocateStockInfoDto.getQuantity(),this.orderId));
    	 }
     }
     @SagaEventHandler(associationProperty="orderId")
     public void handleStockReleasedEvent(StockReleasedEvent stockReleasedEvent)
     {
    	 System.out.println("Inside stock released event handler");
    	releasedItems++;
    	 if(releasedItems==totalItems)
    	 {
    		 commandGateway.send(new CancelOrderCommand(stockReleasedEvent.getOrderId()));
    	 }
     }
     @EndSaga
     @SagaEventHandler(associationProperty="orderId")
     public void handleOrderCancelledEvent(OrderCancelledEvent orderCancelledEvent)
     {
    	 System.out.println("Inside order cancelled saga flow");
     }

}
