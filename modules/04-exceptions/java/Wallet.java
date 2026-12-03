import java.math.BigDecimal;

public class Wallet {
    private BigDecimal balance;

    public Wallet(BigDecimal balance) {
        this.balance = balance;
    }

    public BigDecimal charge(BigDecimal amount, boolean failTimeout) {
        if (failTimeout) {
            throw new GatewayTimeoutException("PSP timeout");
        }
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        if (amount.compareTo(balance) > 0) {
            throw new InsufficientFundsException("need " + amount + ", have " + balance);
        }
        balance = balance.subtract(amount);
        return balance;
    }

    public BigDecimal balance() {
        return balance;
    }
}
