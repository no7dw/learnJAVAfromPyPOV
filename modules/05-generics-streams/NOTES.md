# 05 — Generics & Streams

## Domain
Filter paid orders, sum GMV, group by status — classic e-com analytics.

## Generics
Like Python `list[Order]`, but **enforced at compile time**:

```java
List<Order> orders = new ArrayList<>();
```

Type erasure means runtime has limits vs Python typing — but the compiler catches mistakes early.

## Streams ≈ comprehensions + generators + functools

| Python | Java Stream |
|--------|-------------|
| `[f(x) for x in xs if p(x)]` | `xs.stream().filter(p).map(f).toList()` |
| `sum(...)` | `.map(...).reduce(0, Integer::sum)` or `mapToInt.sum()` |
| `any(p for ...)` | `.anyMatch(p)` |
| `sorted(xs, key=)` | `.sorted(Comparator.comparing(...))` |
| `itertools.groupby` (sorted) | `Collectors.groupingBy` |

## Important
Streams are **not** always faster. Prefer readability. For simple loops, a for-loop is fine.

Terminal ops: `toList`, `collect`, `reduce`, `forEach`, `count`...

## Try this
- Average order value for PAID only
- Top 3 orders by total
