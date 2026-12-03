"""Parallel FX quote fetch simulation (Python)."""
from concurrent.futures import ThreadPoolExecutor, as_completed
from decimal import Decimal
import time


def fetch_quote(pair: str) -> tuple[str, Decimal]:
    time.sleep(0.15)  # fake network
    table = {
        "USDJPY": Decimal("151.20"),
        "EURUSD": Decimal("1.08"),
        "GBPUSD": Decimal("1.27"),
    }
    return pair, table[pair]


def main() -> None:
    pairs = ["USDJPY", "EURUSD", "GBPUSD"]
    t0 = time.perf_counter()
    with ThreadPoolExecutor(max_workers=3) as ex:
        futs = [ex.submit(fetch_quote, p) for p in pairs]
        for f in as_completed(futs):
            pair, px = f.result()
            print(pair, px)
    print(f"elapsed_sec={time.perf_counter() - t0:.2f}")


if __name__ == "__main__":
    main()
