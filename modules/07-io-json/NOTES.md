# 07 — Files, resources, JSON

## Domain
Load a **price book** JSON for SKUs (e-com) or symbols (finance).

## Python → Java

| Python | Java |
|--------|------|
| `pathlib.Path.read_text` | `Files.readString(path)` |
| `json.load` | Jackson / Gson / `JsonParser` |
| package data files | classpath resources |

Modules here use **manual lightweight parse** for zero deps, while projects use **Jackson**.

## try-with-resources
Always close streams/readers.

## Encoding
Prefer UTF-8 explicitly.

## Try this
- Write updated prices back to a file
