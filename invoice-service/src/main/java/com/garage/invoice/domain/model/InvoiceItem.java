package com.garage.invoice.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record InvoiceItem(
        String name,
        String description,
        BigDecimal unitPrice,
        int quantity,
        LocalDateTime createdAt
) {

    public InvoiceItem {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    public BigDecimal total() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
