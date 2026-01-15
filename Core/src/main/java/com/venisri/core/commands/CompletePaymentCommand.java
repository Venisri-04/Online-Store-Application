package com.venisri.core.commands;

import java.util.UUID;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

import com.venisri.core.enums.PaymentMode;
import com.venisri.core.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CompletePaymentCommand {
	@TargetAggregateIdentifier
	UUID paymentId;
    UUID transactionId;
    UUID orderId;

}
