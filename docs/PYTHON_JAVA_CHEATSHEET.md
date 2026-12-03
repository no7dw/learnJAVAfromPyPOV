# Python ↔ Java Cheat Sheet

## Types

| Python | Java |
|--------|------|
| `int` (unlimited) | `int` (32-bit) / `long` / `BigInteger` |
| `float` | `double` (prefer `BigDecimal` for money) |
| `str` | `String` |
| `bool` | `boolean` |
| `None` | `null` |
| `list` | `List` / `ArrayList` |
| `dict` | `Map` / `HashMap` |
| `set` | `Set` / `HashSet` |
| `tuple` | often `record` or simple class |
| `Optional` (typing) | `java.util.Optional` |

## Money rule (critical for ecom/finance)

```text
Python:  Decimal('10.99')
Java:    new BigDecimal("10.99")   // never new BigDecimal(10.99) from double
```

## Syntax snippets

### Variables

```python
name = "SKU-1"
qty = 3
```

```java
String name = "SKU-1";
int qty = 3;
var total = qty; // local type inference (Java 10+)
```

### Functions / methods

```python
def line_total(price, qty):
    return price * qty
```

```java
static BigDecimal lineTotal(BigDecimal price, int qty) {
    return price.multiply(BigDecimal.valueOf(qty));
}
```

### Classes

```python
class Product:
    def __init__(self, sku: str, price: Decimal):
        self.sku = sku
        self.price = price
```

```java
public class Product {
    private final String sku;
    private final BigDecimal price;
    public Product(String sku, BigDecimal price) {
        this.sku = sku;
        this.price = price;
    }
    public String getSku() { return sku; }
    public BigDecimal getPrice() { return price; }
}
// or modern:
public record Product(String sku, BigDecimal price) {}
```

### List comprehension → Stream

```python
[o.id for o in orders if o.total > 100]
```

```java
orders.stream()
      .filter(o -> o.total().compareTo(new BigDecimal("100")) > 0)
      .map(Order::id)
      .toList();
```

### dict get

```python
stock.get(sku, 0)
```

```java
stock.getOrDefault(sku, 0);
```

### Exceptions

```python
try:
    pay()
except PaymentError as e:
    ...
```

```java
try {
    pay();
} catch (PaymentException e) {
    ...
}
```

### Concurrency

```python
# concurrent.futures
with ThreadPoolExecutor() as ex:
    f = ex.submit(fetch, symbol)
```

```java
ExecutorService ex = Executors.newFixedThreadPool(4);
Future<Quote> f = ex.submit(() -> fetch(symbol));
```

### JSON

```python
json.loads(text)
```

```java
// Jackson ObjectMapper (see module 07 / projects)
mapper.readValue(text, Order.class);
```

## Visibility

| Python | Java |
|--------|------|
| `name` public-by-convention | `public` |
| `_name` internal | package-private / `protected` |
| `__name` name-mangled | `private` |

## Packages / modules

| Python | Java |
|--------|------|
| `from shop.cart import Cart` | `import com.shop.cart.Cart;` |
| file `shop/cart.py` | file `com/shop/cart/Cart.java` + package decl |

## Build & deps

| Python | Java |
|--------|------|
| `requirements.txt` / poetry | `pom.xml` (Maven) / `build.gradle` |
| `pip install` | `mvn dependency:resolve` |
| `pytest` | JUnit 5 |
