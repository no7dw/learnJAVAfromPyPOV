package com.learn.ecom;

import java.math.BigDecimal;

public final class Order {
    private final String id;
    private final BigDecimal total;
    private OrderStatus status;

    public Order(String id, BigDecimal total) {
        this.id = id;
        this.total = total;
        this.status = OrderStatus.PENDING;
    }

    public void transitionTo(OrderStatus next) {
        if (!status.canTransitionTo(next)) {
            throw new IllegalStateException(status + " cannot go to " + next);
        }
        this.status = next;
    }

    public String id() { return id; }
    public BigDecimal total() { return total; }
    public OrderStatus status() { return status; }
}
