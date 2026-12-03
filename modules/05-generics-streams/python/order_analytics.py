"""Order analytics with comprehensions (Python)."""
from collections import defaultdict
from dataclasses import dataclass
from decimal import Decimal


@dataclass(frozen=True)
class Order:
    id: str
    status: str
    total: Decimal


def paid_gmv(orders: list[Order]) -> Decimal:
    return sum((o.total for o in orders if o.status == "PAID"), Decimal("0"))


def count_by_status(orders: list[Order]) -> dict[str, int]:
    out: dict[str, int] = defaultdict(int)
    for o in orders:
        out[o.status] += 1
    return dict(out)


def main() -> None:
    orders = [
        Order("o1", "PAID", Decimal("120.00")),
        Order("o2", "PENDING", Decimal("40.00")),
        Order("o3", "PAID", Decimal("80.50")),
        Order("o4", "CANCELLED", Decimal("10.00")),
    ]
    print("paid gmv", paid_gmv(orders))
    print("by status", count_by_status(orders))
    big = [o.id for o in orders if o.total >= Decimal("100")]
    print("big orders", big)


if __name__ == "__main__":
    main()
