# 08 — Modern Java (17 LTS features you'll actually use)

## Domain
Finance **trade ticket** and e-com **payment variants** modeled with modern syntax.

## Features

### `record` ≈ frozen dataclass
Compact immutable data carriers with equals/hashCode/toString.

### `var` local inference
Only for **local** variables — not fields/params.

### Switch expressions
```java
String label = switch (status) {
    case "PAID" -> "green";
    case "PENDING" -> "yellow";
    case "CANCELLED", "FAILED" -> "red";
    default -> "gray";
};
```

### Text blocks
```java
String sql = """
    select id, total
    from orders
    where status = 'PAID'
    """;
```

### Sealed classes/interfaces
Restrict who can implement a type — great for domain models.

### Pattern matching for instanceof (Java 16+)
```java
if (p instanceof WireTransfer wt) {
    System.out.println(wt.iban());
}
```

### Switch pattern matching (Java 21+, preview in 17)
```java
return switch (p) {
    case CardPayment c -> "card ****" + c.last4();
    case WireTransfer w -> "wire " + w.iban();
};
```
This repo targets **Java 17**, so demos use `instanceof` patterns.

## Try this
- Add `CryptoTransfer` payment subtype to the sealed hierarchy
