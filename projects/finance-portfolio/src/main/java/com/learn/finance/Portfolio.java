package com.learn.finance;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Portfolio {
    private final List<Position> positions = new ArrayList<>();

    public void add(Position p) {
        positions.add(p);
    }

    public BigDecimal marketValue(Map<String, BigDecimal> quotes) {
        return positions.stream()
                .map(p -> p.marketValue(quotes.get(p.symbol())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal unrealizedPnl(Map<String, BigDecimal> quotes) {
        return positions.stream()
                .map(p -> p.unrealizedPnl(quotes.get(p.symbol())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<String, BigDecimal> sectorWeights(Map<String, BigDecimal> quotes) {
        BigDecimal total = marketValue(quotes);
        if (total.signum() == 0) return Map.of();
        Map<String, BigDecimal> sectorMv = positions.stream()
                .collect(Collectors.groupingBy(
                        Position::sector,
                        LinkedHashMap::new,
                        Collectors.mapping(
                                p -> p.marketValue(quotes.get(p.symbol())),
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)
                        )
                ));
        Map<String, BigDecimal> weights = new LinkedHashMap<>();
        sectorMv.forEach((sec, mv) ->
                weights.put(sec, mv.divide(total, 4, RoundingMode.HALF_UP)));
        return weights;
    }

    public List<Position> positions() {
        return List.copyOf(positions);
    }
}
