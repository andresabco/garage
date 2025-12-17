package com.garage.invoice.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Invoice {
    private final UUID id;
    private final String customerName;
    private final String vehiclePlate;
    private final String description;
    private final BigDecimal amount;
    private final LocalDateTime createdAt;

    public Invoice(UUID id, String customerName, String vehiclePlate, String description, BigDecimal amount, LocalDateTime createdAt) {
        this.id = id;
        this.customerName = customerName;
        this.vehiclePlate = vehiclePlate;
        this.description = description;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
