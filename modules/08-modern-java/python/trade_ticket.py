"""Trade ticket + payment variants (Python baseline)."""
from dataclasses import dataclass
from decimal import Decimal
from typing import Literal, Union


@dataclass(frozen=True)
class TradeTicket:
    symbol: str
    side: Literal["BUY", "SELL"]
    qty: int
    price: Decimal

    def notional(self) -> Decimal:
        return self.price * self.qty


@dataclass(frozen=True)
class CardPayment:
    last4: str


@dataclass(frozen=True)
class WireTransfer:
    iban: str


Payment = Union[CardPayment, WireTransfer]


def describe(p: Payment) -> str:
    match p:
        case CardPayment(last4=last4):
            return f"card ****{last4}"
        case WireTransfer(iban=iban):
            return f"wire {iban}"


def main() -> None:
    t = TradeTicket("AAPL", "BUY", 10, Decimal("190.5"))
    print(t, "notional", t.notional())
    print(describe(CardPayment("4242")))
    print(describe(WireTransfer("DE00")))


if __name__ == "__main__":
    main()
