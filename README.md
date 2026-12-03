# Python → Java Learning Lab

Learn **Java from a Python mindset**, using **e-commerce** and **finance** examples you already understand.

## Why this layout

| Path | Purpose |
|------|---------|
| `docs/` | Mental model, cheat sheet, learning path |
| `modules/0N-*/` | Side-by-side Python + Java snippets + notes |
| `projects/` | Small Maven apps you can run/test |
| `scripts/` | Environment helpers |

## Prerequisites

- Python 3.10+ (you already have it)
- JDK 17+ (recommended LTS)
- Maven 3.8+

```bash
# one-time setup
./scripts/setup_env.sh

# verify
java -version
javac -version
mvn -v
```

## How to study (recommended order)

1. Read [docs/LEARNING_PATH.md](docs/LEARNING_PATH.md)
2. Skim [docs/PYTHON_JAVA_CHEATSHEET.md](docs/PYTHON_JAVA_CHEATSHEET.md)
3. Work modules **01 → 09** in order:
   - open `NOTES.md`
   - run Python first (familiar)
   - run Java second (map each concept)
4. Build the two mini-projects:
   - `projects/ecommerce-checkout` — cart, pricing, payment status
   - `projects/finance-portfolio` — positions, PnL, risk summary

## Run a module example

```bash
# Python
python3 modules/01-basics/python/order_total.py

# Java (simple single-file style modules)
./scripts/run_java_module.sh 01-basics OrderTotal
```

## Run projects

```bash
cd projects/ecommerce-checkout && mvn -q test exec:java
cd projects/finance-portfolio && mvn -q test exec:java
```

## What this covers (common day-to-day Java)

- Syntax & control flow
- Static typing, primitives vs objects, `null` / `Optional`
- Collections (`List`, `Map`, `Set`)
- OOP: class, interface, inheritance, composition
- Exceptions & try-with-resources
- Generics
- Streams / lambdas (Python list/dict comprehensions cousin)
- Concurrency (`ExecutorService`, `CompletableFuture`)
- Files + JSON
- Enums & annotations
- Modern Java 17: `record`, `var`, switch expressions, text blocks, sealed types
- Maven + JUnit5

## Mental model in one sentence

**Python is dynamic and concise; Java is explicit, statically typed, and package/tooling-oriented — same business logic, more structure.**
# learnJAVAfromPyPOV
