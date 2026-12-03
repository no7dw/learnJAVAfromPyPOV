"""Inventory map + price book (Python)."""
from decimal import Decimal


def reserve(stock: dict[str, int], sku: str, qty: int) -> bool:
    available = stock.get(sku, 0)
    if available < qty:
        return False
    stock[sku] = available - qty
    return True


def portfolio_value(qty: dict[str, int], prices: dict[str, Decimal]) -> Decimal:
    total = Decimal("0")
    for symbol, q in qty.items():
        total += prices.get(symbol, Decimal("0")) * q
    return total


def main() -> None:
    stock = {"SKU-TEE": 12, "SKU-HAT": 3}
    print("reserve 5 tee:", reserve(stock, "SKU-TEE", 5), "stock=", stock)
    print("reserve 4 hat:", reserve(stock, "SKU-HAT", 4), "stock=", stock)

    positions = {"AAPL": 10, "MSFT": 5}
    prices = {"AAPL": Decimal("190.50"), "MSFT": Decimal("420.00")}
    print("portfolio:", portfolio_value(positions, prices))


if __name__ == "__main__":
    main()
