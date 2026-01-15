package com.venisri.core.events;

import java.util.UUID;

import com.venisri.core.enums.PaymentMode;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentInitiatedEvent {
	  private UUID paymentId;
	  private  UUID orderId;
	  private double amount;
	  private PaymentMode paymentMode;
}
