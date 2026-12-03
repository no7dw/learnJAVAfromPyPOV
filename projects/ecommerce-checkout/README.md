# Project: E-commerce Checkout

Integrates modules into one small app:

- `Product` / `Cart` / money math (`BigDecimal`)
- `OrderStatus` transitions
- JSON catalog load (Jackson)
- JUnit tests

## Run

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@17
mvn -q test
mvn -q exec:java
```

## Python twin

```bash
python3 python/checkout.py
```
