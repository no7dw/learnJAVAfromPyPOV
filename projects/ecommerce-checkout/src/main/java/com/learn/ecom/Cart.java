package com.learn.ecom;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void add(Product product, int qty) {
        items.add(new CartItem(product, qty));
    }

    public BigDecimal subtotal() {
        return items.stream()
                .map(CartItem::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal totalWithTax(BigDecimal taxRate) {
        BigDecimal sub = subtotal();
        return Money.round(sub.add(sub.multiply(taxRate)));
    }

    public List<CartItem> items() {
        return List.copyOf(items);
    }
}
