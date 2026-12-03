"""Load price book JSON (Python)."""
import json
from decimal import Decimal
from pathlib import Path

DATA = Path(__file__).resolve().parent.parent / "data" / "pricebook.json"


def load_prices(path: Path) -> dict[str, Decimal]:
    raw = json.loads(path.read_text(encoding="utf-8"))
    return {k: Decimal(str(v)) for k, v in raw.items()}


def main() -> None:
    prices = load_prices(DATA)
    for sku, px in prices.items():
        print(f"{sku}={px}")
    cart = [("SKU-TEE", 2), ("SKU-MUG", 1)]
    total = sum((prices[s] * q for s, q in cart), Decimal("0"))
    print("cart_total", total)


if __name__ == "__main__":
    main()
