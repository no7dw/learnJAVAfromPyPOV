# 02 — Types & Collections

## Domain
E-com **inventory** (`sku -> qty`) and finance **symbol -> last price**.

## Core idea
Java collections are **interfaces + implementations**:
- `List` → `ArrayList` (like Python list)
- `Map` → `HashMap` (like dict)
- `Set` → `HashSet` (like set)

```java
List<String> skus = new ArrayList<>();
Map<String, Integer> stock = new HashMap<>();
```

Prefer programming to the interface type on the left.

## Python → Java

| Python | Java |
|--------|------|
| `xs.append(x)` | `xs.add(x)` |
| `xs[i]` | `xs.get(i)` |
| `xs[i] = v` | `xs.set(i, v)` |
| `len(xs)` | `xs.size()` |
| `x in xs` | `xs.contains(x)` |
| `d[k]` | `d.get(k)` (null if missing!) |
| `d[k] = v` | `d.put(k, v)` |
| `d.get(k, default)` | `d.getOrDefault(k, default)` |
| `for k,v in d.items()` | `for (var e : d.entrySet())` |

## Primitives vs wrappers

| primitive | wrapper | notes |
|-----------|---------|-------|
| `int` | `Integer` | collections need wrappers |
| `long` | `Long` | |
| `double` | `Double` | avoid for money |
| `boolean` | `Boolean` | |

Autoboxing converts `int` ↔ `Integer` automatically — watch for NPE on null `Integer`.

## Money
Use `BigDecimal` + `String` constructor. Compare with `compareTo`, not `equals` only (scale matters).

## Try this
- Reserve stock atomically-looking method: decrease only if enough
- Find top-N prices
