package com.venisri.paymentservice.entity;

import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.venisri.core.commands.CompletePaymentCommand;
import com.venisri.core.commands.FailPaymentCommand;
import com.venisri.core.commands.InitiatePaymentCommand;
import com.venisri.core.enums.PaymentMode;
import com.venisri.core.events.PaymentCompletedEvent;
import com.venisri.core.events.PaymentFailedEvent;
import com.venisri.core.events.PaymentInitiatedEvent;

import com.venisri.paymentservice.enums.PaymentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity(name = "payments")

@Aggregate(repository = "axonPaymentRepository")
public class Payment {
	@Id
	@AggregateIdentifier
	@Column(name="payment_id",columnDefinition = "BINARY(16)")
	@JdbcTypeCode(SqlTypes.BINARY)
  private UUID paymentId;
	@Column(name="order_id", columnDefinition = "VARCHAR(36)")
	@JdbcTypeCode(Types.VARCHAR)
  private UUID orderId;
	@Column(name="payment_mode")
	@Enumerated(value=EnumType.STRING)
  private PaymentMode paymentMode;
  private double amount;
  @Column(name="paid_on")
  private LocalDateTime paidOn;
  @Column(name="transaction_id",columnDefinition = "VARCHAR(36)")
  @JdbcTypeCode(Types.VARCHAR)
  private UUID transactionId;
  @Enumerated(EnumType.STRING)
  @Column(name="payment_status")
  private PaymentStatus paymentStatus;
  @CommandHandler
  public Payment(InitiatePaymentCommand initiatePaymentCommand)
  {
	  System.out.println("Inside initiate payment command handler");
	  AggregateLifecycle.apply(new PaymentInitiatedEvent(initiatePaymentCommand.getPaymentId(),initiatePaymentCommand.getOrderId(),initiatePaymentCommand.getAmount(), initiatePaymentCommand.getPaymentMode()));
  }
  @CommandHandler
  public void handlePaymentCompletedCommand(CompletePaymentCommand completePaymentCommand)
  {
	  System.out.println("Inside complete payment");
	  AggregateLifecycle.apply(new PaymentCompletedEvent(completePaymentCommand.getPaymentId(), completePaymentCommand.getTransactionId(),completePaymentCommand.getOrderId())) ;
  }
  @CommandHandler
  public void handlePaymentFailedCommand(FailPaymentCommand failPaymentCommand)
  {
	  AggregateLifecycle.apply(new PaymentFailedEvent(failPaymentCommand.getPaymentId()));
  }
  @EventHandler
  public void on(PaymentInitiatedEvent paymentInitiatedEvent)
  {
	  this.paymentId=paymentInitiatedEvent.getPaymentId();
	  this.orderId=paymentInitiatedEvent.getOrderId();
	  this.paymentMode=paymentInitiatedEvent.getPaymentMode();
	  this.paidOn=LocalDateTime.now();
	  this.paymentStatus=PaymentStatus.INITIATED;
	  System.out.println("Inside payment initiated event handler");
  }
  @EventHandler
  public void on(PaymentCompletedEvent paymentCompletedEvent)
  {
	  System.out.println("Inside payment completed event handler");
	  this.transactionId=paymentCompletedEvent.getTransactionId();
	  this.paymentStatus=PaymentStatus.COMPLETED;  
  }
  @EventHandler
  public void on(PaymentFailedEvent paymentFailedEvent)
  {
	  System.out.println("Inside payment failed event handler");
	  this.paymentStatus=PaymentStatus.FAILED;
  }

}
