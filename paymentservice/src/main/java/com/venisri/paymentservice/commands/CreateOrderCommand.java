package com.venisri.paymentservice.commands;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateOrderCommand {
    private UUID cartId;
    private UUID paymentId;
}
