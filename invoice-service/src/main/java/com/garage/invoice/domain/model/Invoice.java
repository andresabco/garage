package com.garage.invoice.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Getter
@ToString
@EqualsAndHashCode(of = "id")
public class Invoice {

    private UUID id;
    private String customerName;
    private Integer invoiceNumber;
    private String vehiclePlate;
    private String description;
    private LocalDateTime createdAt;
    private List<InvoiceItem> items = new ArrayList<>();

    protected Invoice() {
    }

    public Invoice(
            UUID id,
            String customerName,
            Integer invoiceNumber,
            String vehiclePlate,
            String description,
            List<InvoiceItem> items,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.customerName = customerName;
        this.invoiceNumber = invoiceNumber;
        this.vehiclePlate = vehiclePlate;
        this.description = description;
        this.items = new ArrayList<>(items != null ? items : List.of());
        this.createdAt = createdAt;
    }

    public void addItem(InvoiceItem item) {
        addItems(List.of(item));
    }

    public void addItems(List<InvoiceItem> newItems) {
        List<InvoiceItem> nonNullItems =
                newItems.stream()
                        .filter(Objects::nonNull)
                        .toList();
        items.addAll(nonNullItems);
    }

    public void removeItem(InvoiceItem item) {
        removeItems(List.of(item));
    }

    public void removeItems(List<InvoiceItem> itemsToDelete) {
        items.removeAll(itemsToDelete);
    }

    public BigDecimal totalAmount() {
        return items.stream()
                .map(InvoiceItem::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    
}
