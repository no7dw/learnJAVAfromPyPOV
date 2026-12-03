# 09 — Enums & Annotations

## Domain
`OrderStatus` lifecycle and a tiny `@Money` documentation/marker pattern.

## Enums (stronger than Python Enum for switch)
Java enums can have fields and methods — perfect for status machines.

```java
public enum OrderStatus {
    PENDING, PAID, SHIPPED, CANCELLED;
}
```

## Annotations
Metadata for compilers/frameworks:
- `@Override` — catch signature mistakes
- `@Deprecated`
- JUnit `@Test`
- Jackson `@JsonProperty`
- Spring `@Service` (later)

Custom annotations appear in frameworks more than app code.

## Try this
- Add allowed transitions map on the enum
