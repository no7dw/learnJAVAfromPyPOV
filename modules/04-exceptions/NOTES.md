# 04 — Exceptions & try-with-resources

## Domain
Payment charge that can fail (insufficient funds, gateway timeout).

## Big mental shift
Java has **checked** exceptions (must declare/handle) and **unchecked** (`RuntimeException`).

| Kind | Example | Python analog |
|------|---------|---------------|
| unchecked | `IllegalArgumentException` | most Python exceptions |
| checked | `IOException` | no direct forced equivalent |

For domain errors, many teams use **unchecked** custom exceptions to avoid noisy signatures — still document them.

## try-with-resources ≈ context manager

```python
with open(path) as f:
    ...
```

```java
try (var reader = Files.newBufferedReader(path)) {
    ...
} // auto-close
```

## Rules of thumb
1. Don't catch and ignore
2. Translate low-level errors at boundaries
3. Keep messages actionable (orderId, amount)
4. Prefer specific types over generic `Exception`

## Try this
- Add retry only for `GatewayTimeoutException`
