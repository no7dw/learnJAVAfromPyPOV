package com.learn.finance;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class PortfolioApp {
    public static void main(String[] args) throws Exception {
        Portfolio pf = new Portfolio();
        pf.add(new Position("AAPL", "Tech", 10, new BigDecimal("170.00")));
        pf.add(new Position("MSFT", "Tech", 5, new BigDecimal("390.00")));
        pf.add(new Position("JPM", "Finance", 8, new BigDecimal("180.00")));
        pf.add(new Position("XOM", "Energy", 12, new BigDecimal("100.00")));

        QuoteService qs = new QuoteService();
        List<String> symbols = pf.positions().stream().map(Position::symbol).toList();
        Map<String, BigDecimal> quotes = qs.fetchAll(symbols);

        System.out.println("MV=" + pf.marketValue(quotes));
        System.out.println("PnL=" + pf.unrealizedPnl(quotes));
        System.out.println("weights=" + pf.sectorWeights(quotes));
    }
}
