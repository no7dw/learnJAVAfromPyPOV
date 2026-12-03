package com.learn.ecom;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Money {
    private Money() {}

    public static BigDecimal of(String v) {
        return new BigDecimal(v).setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal round(BigDecimal v) {
        return v.setScale(2, RoundingMode.HALF_UP);
    }
}
