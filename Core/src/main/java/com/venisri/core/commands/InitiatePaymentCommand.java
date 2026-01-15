package com.venisri.core.commands;

import java.util.UUID;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

import com.venisri.core.enums.PaymentMode;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InitiatePaymentCommand {
  @TargetAggregateIdentifier
  UUID paymentId;
  UUID orderId;
  double amount;
  PaymentMode paymentMode;
}
