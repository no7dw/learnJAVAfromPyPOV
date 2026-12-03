package com.learn.ecom;

import java.math.BigDecimal;

public record CartItem(Product product, int qty) {
    public CartItem {
        if (qty <= 0) throw new IllegalArgumentException("qty must be positive");
    }

    public BigDecimal lineTotal() {
        return Money.round(product.unitPrice().multiply(BigDecimal.valueOf(qty)));
    }
}
