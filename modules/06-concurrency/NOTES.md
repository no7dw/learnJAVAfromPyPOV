# 06 — Concurrency

## Domain
Fetch multiple **FX quotes** or **stock prices** in parallel (finance).

## Python → Java

| Python | Java |
|--------|------|
| `ThreadPoolExecutor` | `ExecutorService` |
| `Future.result()` | `Future.get()` |
| `asyncio` / await | `CompletableFuture` |
| GIL limits CPU threads | true parallel CPU possible |

## Patterns to know
1. **thread pool** for many IO-bound tasks
2. **CompletableFuture** for composition (`thenCombine`, `allOf`)
3. Always **shutdown** executors
4. Prefer immutable results between threads

## Pitfalls
- shared mutable `ArrayList` without sync
- blocking `get()` without timeout in production
- creating unlimited threads

## Try this
- Add timeout per quote
- Fail whole batch if any quote fails (`allOf`)
