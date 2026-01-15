package com.venisri.core.commands;

import java.util.UUID;

import org.axonframework.modelling.command.TargetAggregateIdentifier; 
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConfirmOrderCommand {
	@TargetAggregateIdentifier
   private UUID orderId;
}
