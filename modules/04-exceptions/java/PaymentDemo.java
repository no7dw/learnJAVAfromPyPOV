import java.math.BigDecimal;

public class PaymentDemo {
    static String checkout(Wallet wallet, BigDecimal amount) {
        try {
            BigDecimal bal = wallet.charge(amount, false);
            return "PAID remaining=" + bal;
        } catch (InsufficientFundsException e) {
            return "DECLINED " + e.getMessage();
        } catch (GatewayTimeoutException e) {
            return "RETRY_LATER";
        }
    }

    public static void main(String[] args) {
        Wallet w = new Wallet(new BigDecimal("50.00"));
        System.out.println(checkout(w, new BigDecimal("20.00")));
        System.out.println(checkout(w, new BigDecimal("40.00")));
        try {
            new Wallet(new BigDecimal("10")).charge(new BigDecimal("1"), true);
        } catch (GatewayTimeoutException e) {
            System.out.println("timeout: " + e.getMessage());
        }
    }
}
