"""E-com: compute order line total with volume discount (Python baseline)."""
from decimal import Decimal


def line_total(unit_price: Decimal, qty: int) -> Decimal:
    subtotal = unit_price * qty
    if qty >= 10:
        return subtotal * Decimal("0.90")  # 10% off
    if subtotal >= Decimal("100"):
        return subtotal * Decimal("0.95")  # 5% off
    return subtotal


def main() -> None:
    cases = [
        (Decimal("29.90"), 2),
        (Decimal("29.90"), 10),
        (Decimal("60.00"), 2),
    ]
    for price, qty in cases:
        total = line_total(price, qty)
        print(f"price={price} qty={qty} -> total={total}")


if __name__ == "__main__":
    main()
