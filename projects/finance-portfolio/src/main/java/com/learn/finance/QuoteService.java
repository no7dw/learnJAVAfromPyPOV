package com.learn.finance;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class QuoteService {
    private final Map<String, BigDecimal> board = Map.of(
            "AAPL", new BigDecimal("190.50"),
            "MSFT", new BigDecimal("420.00"),
            "JPM", new BigDecimal("198.30"),
            "XOM", new BigDecimal("110.15")
    );

    public Map<String, BigDecimal> fetchAll(List<String> symbols) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(Math.min(4, Math.max(1, symbols.size())));
        try {
            Map<String, Future<BigDecimal>> futures = new HashMap<>();
            for (String s : symbols) {
                futures.put(s, pool.submit(() -> {
                    Thread.sleep(80);
                    BigDecimal q = board.get(s);
                    if (q == null) throw new IllegalArgumentException("no quote for " + s);
                    return q;
                }));
            }
            Map<String, BigDecimal> out = new HashMap<>();
            for (var e : futures.entrySet()) {
                out.put(e.getKey(), e.getValue().get(1, TimeUnit.SECONDS));
            }
            return out;
        } finally {
            pool.shutdown();
        }
    }
}
