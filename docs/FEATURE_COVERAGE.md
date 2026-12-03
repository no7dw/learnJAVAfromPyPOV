# Feature coverage checklist

| Common Java feature | Where |
|---------------------|-------|
| `main`, methods, if/for | `modules/01-basics` |
| primitives / wrappers / `BigDecimal` | 01, 02, projects |
| `List` `Map` `Set` | 02, 05, projects |
| classes, interfaces, records | 03, 08, projects |
| exceptions | 04 |
| generics | 05 |
| lambdas + Stream API | 05, projects |
| concurrency ExecutorService | 06, finance project |
| files / classpath resources | 07, ecommerce project |
| JSON (Jackson) | ecommerce project |
| enums + state machine | 09, ecommerce |
| switch expressions, text blocks, sealed | 08 |
| Maven + JUnit 5 | both projects |
| packages | projects (`com.learn.*`) |

## Intentionally light (learn next)

- Spring Boot / DI containers
- JDBC / JPA
- Java Module System (`module-info`) deep dive
- Reactive (WebFlux/Reactor)
- Virtual threads (Java 21+) — easy upgrade path later
