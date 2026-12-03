"""Payment failures (Python)."""
from decimal import Decimal


class PaymentError(Exception):
    pass


class InsufficientFunds(PaymentError):
    pass


class GatewayTimeout(PaymentError):
    pass


class Wallet:
    def __init__(self, balance: Decimal) -> None:
        self.balance = balance

    def charge(self, amount: Decimal, *, fail_timeout: bool = False) -> Decimal:
        if fail_timeout:
            raise GatewayTimeout("PSP timeout")
        if amount <= 0:
            raise ValueError("amount must be positive")
        if amount > self.balance:
            raise InsufficientFunds(f"need {amount}, have {self.balance}")
        self.balance -= amount
        return self.balance


def checkout(wallet: Wallet, amount: Decimal) -> str:
    try:
        bal = wallet.charge(amount)
        return f"PAID remaining={bal}"
    except InsufficientFunds as e:
        return f"DECLINED {e}"
    except GatewayTimeout:
        return "RETRY_LATER"


def main() -> None:
    w = Wallet(Decimal("50.00"))
    print(checkout(w, Decimal("20.00")))
    print(checkout(w, Decimal("40.00")))
    print(checkout(Wallet(Decimal("10")), Decimal("5.00")))  # ok path separate


if __name__ == "__main__":
    main()
    try:
        Wallet(Decimal("10")).charge(Decimal("1"), fail_timeout=True)
    except GatewayTimeout as e:
        print("timeout:", e)
