package com.learn.ecom;

import java.math.BigDecimal;
import java.util.Map;

public class CheckoutApp {
    public static void main(String[] args) throws Exception {
        Map<String, Product> catalog = new CatalogLoader().loadFromClasspath("catalog.json");
        Cart cart = new Cart();
        cart.add(catalog.get("SKU-TEE"), 2);
        cart.add(catalog.get("SKU-HAT"), 1);

        BigDecimal tax = new BigDecimal("0.08");
        BigDecimal total = cart.totalWithTax(tax);
        Order order = new Order("ORD-1001", total);
        order.transitionTo(OrderStatus.PAID);

        System.out.println("items=" + cart.items().size());
        System.out.println("subtotal=" + cart.subtotal());
        System.out.println("total=" + total);
        System.out.println("order=" + order.id() + " status=" + order.status());
    }
}
