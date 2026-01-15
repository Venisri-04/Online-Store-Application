package com.venisri.core.commands;

import java.util.List;
import java.util.UUID;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

import com.venisri.core.dto.ProductSnapshotDto;
import com.venisri.core.enums.PaymentMode;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateOrderCommand {
	@TargetAggregateIdentifier
	private UUID orderId;
	private UUID userId;
	private PaymentMode paymentMode;
	private List<ProductSnapshotDto> productSnapshotDtos;
}

