package com.venisri.paymentservice.service;

import java.util.UUID;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.springframework.stereotype.Service;

import com.venisri.core.commands.CompletePaymentCommand;
import com.venisri.core.commands.FailPaymentCommand;
import com.venisri.core.commands.InitiatePaymentCommand;
import com.venisri.core.enums.PaymentStatus;
import com.venisri.core.events.PaymentInitiatedEvent;
import com.venisri.paymentservice.client.OrderClient;
import com.venisri.paymentservice.commands.CreateOrderCommand;
import com.venisri.paymentservice.enums.PaymentMode;

@Service
public class PaymentService {
	CommandGateway commandGateway;
	OrderClient orderClient;
	public PaymentService(CommandGateway commandGateway,OrderClient orderClient)
	{
		this.commandGateway=commandGateway;
		this.orderClient=orderClient;
	}

    @EventHandler
	public void handlePayemntInitiatedEvent(PaymentInitiatedEvent paymentInitiatedEvent)
	{
		double amount= orderClient.getPaymentAmount(paymentInitiatedEvent.getOrderId());
		UUID transactionId=UUID.randomUUID();
		System.out.println(paymentInitiatedEvent.getAmount());
	   if(paymentInitiatedEvent.getAmount()<30000)
		{
			System.out.println("Payment failed command going to raise");
		  commandGateway.send(new FailPaymentCommand(paymentInitiatedEvent.getPaymentId()));
		}
		else
		{
		System.out.println("Inside transaction with id"+transactionId);
		System.out.println(paymentInitiatedEvent.getPaymentId().getClass());
		commandGateway.sendAndWait(new CompletePaymentCommand(paymentInitiatedEvent.getPaymentId(),transactionId,paymentInitiatedEvent.getOrderId()));
		}
        
	}
    
}
