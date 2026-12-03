# 01 — Basics: syntax, methods, control flow

## Domain
E-commerce **order line total** with simple discount.

## Python → Java map

| Concept | Python | Java |
|---------|--------|------|
| entrypoint | top-level script | `public static void main(String[] args)` |
| function | `def f():` | `static` method or instance method |
| string format | f-string | `String.formatted` / `String.format` |
| boolean ops | `and/or/not` | `&&` `\|\|` `!` |
| equality | `==` value | primitives `==`; objects use `.equals` |
| null check | `if x is None` | `if (x == null)` |
| loops | `for x in xs` | enhanced for / index for |
| blocks | indentation | `{ }` braces |

## Gotchas for Pythonistas

1. **Every statement ends with `;`** (you'll forget this once).
2. **`==` on String is reference equality** — use `"a".equals(b)` or `Objects.equals`.
3. **`main` signature is fixed**.
4. **Types are required** on method params/returns (locals can use `var`).
5. **No truthiness** — only `boolean` in conditions (not `if (list)`).

## Try this

- Change discount threshold from 100 → 200
- Add a coupon percent parameter
