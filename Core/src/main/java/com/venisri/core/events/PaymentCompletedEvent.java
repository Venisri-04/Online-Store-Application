package com.venisri.core.events;

import java.util.UUID;

import com.venisri.core.enums.PaymentMode;
import com.venisri.core.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentCompletedEvent {
	UUID paymentId;
	UUID transactionId;
    UUID orderId;
}
