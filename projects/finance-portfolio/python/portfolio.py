"""Python twin of finance portfolio core math."""
from __future__ import annotations
from dataclasses import dataclass
from decimal import Decimal, ROUND_HALF_UP
from concurrent.futures import ThreadPoolExecutor
import time


@dataclass(frozen=True)
class Position:
    symbol: str
    sector: str
    qty: int
    avg_cost: Decimal

    def market_value(self, last: Decimal) -> Decimal:
        return last * self.qty

    def unrealized_pnl(self, last: Decimal) -> Decimal:
        return (last - self.avg_cost) * self.qty


BOARD = {
    "AAPL": Decimal("190.50"),
    "MSFT": Decimal("420.00"),
    "JPM": Decimal("198.30"),
    "XOM": Decimal("110.15"),
}


def fetch(symbol: str) -> tuple[str, Decimal]:
    time.sleep(0.08)
    return symbol, BOARD[symbol]


def main() -> None:
    positions = [
        Position("AAPL", "Tech", 10, Decimal("170")),
        Position("MSFT", "Tech", 5, Decimal("390")),
        Position("JPM", "Finance", 8, Decimal("180")),
        Position("XOM", "Energy", 12, Decimal("100")),
    ]
    with ThreadPoolExecutor(max_workers=4) as ex:
        quotes = dict(ex.map(lambda p: fetch(p.symbol), positions))
    mv = sum((p.market_value(quotes[p.symbol]) for p in positions), Decimal("0"))
    pnl = sum((p.unrealized_pnl(quotes[p.symbol]) for p in positions), Decimal("0"))
    print("MV", mv)
    print("PnL", pnl)


if __name__ == "__main__":
    main()
