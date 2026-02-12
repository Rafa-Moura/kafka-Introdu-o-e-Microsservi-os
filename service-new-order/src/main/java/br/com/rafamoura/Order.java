package br.com.rafamoura;

import java.math.BigDecimal;
import java.util.UUID;

public class Order {

    private final UUID userId;
    private final UUID orderId;
    private final BigDecimal value;

    public Order(UUID userId, UUID orderId, BigDecimal value) {
        this.userId = userId;
        this.orderId = orderId;
        this.value = value;
    }

    public UUID getUserId() {
        return userId;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public BigDecimal getValue() {
        return value;
    }
}
