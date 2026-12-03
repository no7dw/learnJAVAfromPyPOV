# 03 — OOP: class, interface, composition

## Domain
Cart with `Product`, `CartItem`, and a `PricingService` interface.

## Python → Java

| Python | Java |
|--------|------|
| `class A:` | `public class A` |
| `__init__` | constructor `A(...)` |
| `@dataclass` | `record` or Lombok / manual fields |
| `@abstractmethod` | `interface` / `abstract class` |
| multiple inheritance | one class + many interfaces |
| duck typing | explicit interface type |

## Design preference in modern Java

1. **`record`** for pure data (Product, Money DTO)
2. **interface** for behavior contracts
3. **composition** (`Cart` has items) over deep inheritance trees

## Visibility
- `private` field + accessor methods (or record components)
- package-private (no modifier) for internal collab
- `public` for API surface

## Try this
- Add `GiftCardPayment` implementing `PaymentMethod`
- Make cart reject qty <= 0
