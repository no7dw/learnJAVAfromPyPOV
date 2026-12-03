package com.learn.finance;

import java.math.BigDecimal;

public record Position(String symbol, String sector, int qty, BigDecimal avgCost) {
    public BigDecimal marketValue(BigDecimal last) {
        return last.multiply(BigDecimal.valueOf(qty));
    }

    public BigDecimal unrealizedPnl(BigDecimal last) {
        return last.subtract(avgCost).multiply(BigDecimal.valueOf(qty));
    }
}
