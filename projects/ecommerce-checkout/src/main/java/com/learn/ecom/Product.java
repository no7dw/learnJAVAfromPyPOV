package com.learn.ecom;

import java.math.BigDecimal;

public record Product(String sku, String name, BigDecimal unitPrice) {}
