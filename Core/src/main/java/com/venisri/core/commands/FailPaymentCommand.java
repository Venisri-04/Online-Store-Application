package com.venisri.core.commands;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FailPaymentCommand {
	@TargetAggregateIdentifier
  private UUID paymentId;
}
