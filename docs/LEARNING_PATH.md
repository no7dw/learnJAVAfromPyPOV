# Learning Path: Python Developer → Productive Java

## Week-style pacing (flexible)

| Stage | Module | Focus | Domain example |
|------|--------|-------|----------------|
| 1 | 01-basics | variables, methods, if/for | order line total |
| 2 | 02-types-collections | types, List/Map/Set | SKU inventory map |
| 3 | 03-oop | class/interface/composition | Product, CartItem |
| 4 | 04-exceptions | checked vs unchecked, try-with | payment failure |
| 5 | 05-generics-streams | generics + Stream API | filter/sort orders |
| 6 | 06-concurrency | threads & async | parallel FX quotes |
| 7 | 07-io-json | files, JSON, resources | load price book |
| 8 | 08-modern-java | records, switch, text blocks | trade ticket DTO |
| 9 | 09-enums-annotations | enums, annotations | OrderStatus |
| 10 | projects | integrate everything | checkout + portfolio |

## Study loop (15–25 min per topic)

1. **Python first** — confirm the business idea
2. **Read NOTES.md** — “what changes in Java”
3. **Type the Java yourself** (don’t only read)
4. **Compile/run** — fix compiler errors (they are teachers)
5. **Change one requirement** — e.g. add tax, add fee tier

## Python habits to unlearn carefully

| Python habit | Java reality |
|--------------|--------------|
| “It runs, types later” | Compiler forces types early |
| duck typing | interfaces / generics |
| `None` everywhere | prefer `Optional` or fail fast |
| one file scripts | packages + build tool (Maven/Gradle) |
| `pip install` anytime | declare deps in `pom.xml` |
| exceptions are casual | some APIs force handling (IO) |

## Java habits worth adopting early

1. **Name types in public APIs** — clarity over cleverness
2. **Immutable data when possible** (`record`, `final` fields)
3. **Prefer composition** over deep inheritance
4. **Fail with meaningful exceptions**
5. **Use collections + streams** instead of manual index loops when readable
6. **Write a test for money math** (e-commerce/finance always)

## Success checklist

You are “ready for real Java work” when you can:

- [ ] Read a class and explain fields/methods/visibility
- [ ] Use `List`/`Map` without googling every method
- [ ] Model a domain with interfaces + records
- [ ] Handle errors without swallowing exceptions
- [ ] Write a Stream pipeline for filter/map/reduce
- [ ] Call an async task and join results
- [ ] Parse JSON into objects
- [ ] Run Maven tests and main class
