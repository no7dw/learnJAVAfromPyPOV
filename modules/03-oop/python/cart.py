"""Simple cart OOP model (Python)."""
from __future__ import annotations
from dataclasses import dataclass
from decimal import Decimal
from typing import Protocol


@dataclass(frozen=True)
class Product:
    sku: str
    name: str
    unit_price: Decimal


@dataclass
class CartItem:
    product: Product
    qty: int

    def line_total(self) -> Decimal:
        return self.product.unit_price * self.qty


class Pricing(Protocol):
    def tax_rate(self) -> Decimal: ...


class UsOnlinePricing:
    def tax_rate(self) -> Decimal:
        return Decimal("0.08")


class Cart:
    def __init__(self) -> None:
        self.items: list[CartItem] = []

    def add(self, product: Product, qty: int) -> None:
        if qty <= 0:
            raise ValueError("qty must be positive")
        self.items.append(CartItem(product, qty))

    def subtotal(self) -> Decimal:
        return sum((i.line_total() for i in self.items), Decimal("0"))

    def total_with_tax(self, pricing: Pricing) -> Decimal:
        sub = self.subtotal()
        return sub + sub * pricing.tax_rate()


def main() -> None:
    tee = Product("SKU-TEE", "Logo Tee", Decimal("29.90"))
    hat = Product("SKU-HAT", "Cap", Decimal("15.00"))
    cart = Cart()
    cart.add(tee, 2)
    cart.add(hat, 1)
    print("subtotal", cart.subtotal())
    print("total", cart.total_with_tax(UsOnlinePricing()))


if __name__ == "__main__":
    main()
