package com.venisri.core.events;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StockReleasedEvent {
    private String inventoryStockId;
    private int quantity;
    private UUID orderId;
    private LocalDateTime updatedOn;
}
