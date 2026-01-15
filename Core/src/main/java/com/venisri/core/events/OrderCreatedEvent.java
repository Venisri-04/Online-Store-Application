package com.venisri.core.events;

import java.util.List;
import java.util.UUID;

import com.venisri.core.dto.ProductSnapshotDto;
import com.venisri.core.enums.PaymentMode;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderCreatedEvent {
    private UUID orderId;
    private UUID userId;
    private PaymentMode paymentMode;
    private List<ProductSnapshotDto> productSnapshotDtos;
}
