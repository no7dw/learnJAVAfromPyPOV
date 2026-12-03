package com.learn.finance;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PortfolioTest {
    @Test
    void pnlAndWeights() {
        Portfolio pf = new Portfolio();
        pf.add(new Position("AAPL", "Tech", 10, new BigDecimal("100")));
        pf.add(new Position("JPM", "Finance", 10, new BigDecimal("100")));
        Map<String, BigDecimal> q = Map.of(
                "AAPL", new BigDecimal("110"),
                "JPM", new BigDecimal("90")
        );
        assertEquals(new BigDecimal("2000"), pf.marketValue(q));
        assertEquals(BigDecimal.ZERO, pf.unrealizedPnl(q));
        Map<String, BigDecimal> w = pf.sectorWeights(q);
        assertEquals(new BigDecimal("0.5500"), w.get("Tech"));
        assertEquals(new BigDecimal("0.4500"), w.get("Finance"));
    }

    @Test
    void quotesParallel() throws Exception {
        QuoteService qs = new QuoteService();
        Map<String, BigDecimal> q = qs.fetchAll(java.util.List.of("AAPL", "MSFT"));
        assertTrue(q.containsKey("AAPL"));
        assertTrue(q.containsKey("MSFT"));
    }
}
