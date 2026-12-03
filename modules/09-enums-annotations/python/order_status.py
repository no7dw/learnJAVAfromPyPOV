"""Order status enum (Python)."""
from enum import Enum, auto


class OrderStatus(Enum):
    PENDING = auto()
    PAID = auto()
    SHIPPED = auto()
    CANCELLED = auto()

    def can_transition_to(self, new: "OrderStatus") -> bool:
        allowed = {
            OrderStatus.PENDING: {OrderStatus.PAID, OrderStatus.CANCELLED},
            OrderStatus.PAID: {OrderStatus.SHIPPED, OrderStatus.CANCELLED},
            OrderStatus.SHIPPED: set(),
            OrderStatus.CANCELLED: set(),
        }
        return new in allowed[self]


def main() -> None:
    s = OrderStatus.PENDING
    print(s, "-> PAID", s.can_transition_to(OrderStatus.PAID))
    print(s, "-> SHIPPED", s.can_transition_to(OrderStatus.SHIPPED))


if __name__ == "__main__":
    main()
