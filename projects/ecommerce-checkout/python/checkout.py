"""Python twin of ecommerce-checkout main flow."""
from __future__ import annotations
from dataclasses import dataclass
from decimal import Decimal, ROUND_HALF_UP
from enum import Enum, auto
from pathlib import Path
import json


def money(v: Decimal | str) -> Decimal:
    return Decimal(v).quantize(Decimal("0.01"), rounding=ROUND_HALF_UP)


class OrderStatus(Enum):
    PENDING = auto()
    PAID = auto()
    SHIPPED = auto()
    CANCELLED = auto()

    def can_transition_to(self, new: OrderStatus) -> bool:
        allowed = {
            OrderStatus.PENDING: {OrderStatus.PAID, OrderStatus.CANCELLED},
            OrderStatus.PAID: {OrderStatus.SHIPPED, OrderStatus.CANCELLED},
            OrderStatus.SHIPPED: set(),
            OrderStatus.CANCELLED: set(),
        }
        return new in allowed[self]


@dataclass(frozen=True)
class Product:
    sku: str
    name: str
    unit_price: Decimal


@dataclass(frozen=True)
class CartItem:
    product: Product
    qty: int

    def line_total(self) -> Decimal:
        return money(self.product.unit_price * self.qty)


class Cart:
    def __init__(self) -> None:
        self.items: list[CartItem] = []

    def add(self, product: Product, qty: int) -> None:
        if qty <= 0:
            raise ValueError("qty")
        self.items.append(CartItem(product, qty))

    def subtotal(self) -> Decimal:
        return money(sum((i.line_total() for i in self.items), Decimal("0")))

    def total_with_tax(self, tax_rate: Decimal) -> Decimal:
        sub = self.subtotal()
        return money(sub + sub * tax_rate)


def main() -> None:
    catalog_path = Path(__file__).resolve().parents[1] / "src/main/resources/catalog.json"
    rows = json.loads(catalog_path.read_text())
    catalog = {r["sku"]: Product(r["sku"], r["name"], Decimal(r["unitPrice"])) for r in rows}
    cart = Cart()
    cart.add(catalog["SKU-TEE"], 2)
    cart.add(catalog["SKU-HAT"], 1)
    total = cart.total_with_tax(Decimal("0.08"))
    print("items", len(cart.items))
    print("subtotal", cart.subtotal())
    print("total", total)


if __name__ == "__main__":
    main()
