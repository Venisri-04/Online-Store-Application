package com.venisri.orderservice.entity;

import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.hibernate.annotations.JdbcTypeCode;

import com.venisri.core.commands.CancelOrderCommand;
import com.venisri.core.commands.ConfirmOrderCommand;
import com.venisri.core.commands.CreateOrderCommand;
import com.venisri.orderservice.enums.OrderStatus;
import com.venisri.core.events.OrderCancelledEvent;
import com.venisri.core.events.OrderConfirmedEvent;
import com.venisri.core.events.OrderCreatedEvent;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PostPersist;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Aggregate(repository="axonOrderRepository")
@Entity(name="orders")
public class Order {
    @Id
	@AggregateIdentifier
	@Column(name="order_id", columnDefinition = "VARCHAR(36)")
	@JdbcTypeCode(Types.VARCHAR)
	private UUID orderId;
   @Column(name="user_id", columnDefinition = "VARCHAR(36)")
   @JdbcTypeCode(Types.VARCHAR)
	private UUID userId;
	@Column(name= "created_on")
	private LocalDateTime createdOn;
	@Enumerated(EnumType.STRING)
	@Column(name ="order_status")
	private OrderStatus orderStatus;
   @Column(name="paymentId")
	private UUID paymentId;
   @OneToMany(mappedBy="order",cascade=CascadeType.PERSIST)
   private List<OrderItem> orderItems;
	
	@CommandHandler
	public  Order(CreateOrderCommand createOrderCommand)
	{
		System.out.println("create order command received");
		AggregateLifecycle.apply(new OrderCreatedEvent(createOrderCommand.getOrderId(),createOrderCommand.getUserId(),createOrderCommand.getPaymentMode(),createOrderCommand.getProductSnapshotDtos()));
	}
	@CommandHandler
	public void handleConfirmOrderCommand(ConfirmOrderCommand confirmOrderCommand)
	{
		AggregateLifecycle.apply(new OrderConfirmedEvent(confirmOrderCommand.getOrderId()));
	}
	@CommandHandler
	public void handleCancelOrderCoammand(CancelOrderCommand cancelOrderCommand)
	{
		AggregateLifecycle.apply(new OrderCancelledEvent(cancelOrderCommand.getOrderId()));
	}
	@EventHandler
	public void on(OrderCreatedEvent orderCreatedEvent)
	{
		this.orderId=orderCreatedEvent.getOrderId();
		System.out.println("OrderId*******************"+orderId);
		this.userId=  orderCreatedEvent.getUserId();
		this.createdOn=LocalDateTime.now();
		this.orderStatus=OrderStatus.PENDING;
		this.orderItems=orderCreatedEvent.getProductSnapshotDtos().stream().map(p->
		{
			OrderItem orderItem=new OrderItem();
			orderItem.setId(UUID.randomUUID());
			orderItem.setProductId(p.getProductId());
		    orderItem.setProductName(p.getProductName());
		    orderItem.setProductDescription(p.getProductDescription());
		    orderItem.setProductDetails(p.getProductDetails());
		    orderItem.setUnitPrice(p.getPrice());
		    orderItem.setQuantity(p.getQuantity());
		    orderItem.setOrder(this);
		    return orderItem;
		}).toList();
		System.out.println("Order persisted");
	}
	@EventHandler
	public void on(OrderConfirmedEvent orderConfirmedEvent)
	{
		System.out.println("Order Confirmed");
		this.orderStatus=orderStatus.CONFIMRED;
	}
	@EventHandler
	public void on(OrderCancelledEvent orderCancelledEvent)
	{
		System.out.println("Inside Order Cancelled Event");
		this.orderStatus=orderStatus.CANCELLED;
	} 
 

}
