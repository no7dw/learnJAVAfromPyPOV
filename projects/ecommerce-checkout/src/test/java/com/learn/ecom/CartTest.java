package com.learn.ecom;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CartTest {
    @Test
    void subtotalAndTax() {
        Product tee = new Product("SKU-TEE", "Tee", Money.of("29.90"));
        Cart cart = new Cart();
        cart.add(tee, 2);
        assertEquals(Money.of("59.80"), cart.subtotal());
        assertEquals(Money.of("64.58"), cart.totalWithTax(new BigDecimal("0.08")));
    }

    @Test
    void rejectsBadQty() {
        Product tee = new Product("SKU-TEE", "Tee", Money.of("10.00"));
        Cart cart = new Cart();
        assertThrows(IllegalArgumentException.class, () -> cart.add(tee, 0));
    }

    @Test
    void statusMachine() {
        Order o = new Order("o1", Money.of("10.00"));
        o.transitionTo(OrderStatus.PAID);
        assertEquals(OrderStatus.PAID, o.status());
        assertThrows(IllegalStateException.class, () -> o.transitionTo(OrderStatus.PENDING));
    }
}
