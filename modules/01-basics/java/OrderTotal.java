import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * E-com: compute order line total with volume discount (Java twin).
 * Run: ../../scripts/run_java_module.sh 01-basics OrderTotal
 */
public class OrderTotal {

    static BigDecimal lineTotal(BigDecimal unitPrice, int qty) {
        BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(qty));
        if (qty >= 10) {
            return percentOff(subtotal, new BigDecimal("0.10"));
        }
        if (subtotal.compareTo(new BigDecimal("100")) >= 0) {
            return percentOff(subtotal, new BigDecimal("0.05"));
        }
        return money(subtotal);
    }

    static BigDecimal percentOff(BigDecimal amount, BigDecimal rate) {
        BigDecimal factor = BigDecimal.ONE.subtract(rate);
        return money(amount.multiply(factor));
    }

    /** Always round money to 2 dp half-up (shop standard). */
    static BigDecimal money(BigDecimal v) {
        return v.setScale(2, RoundingMode.HALF_UP);
    }

    public static void main(String[] args) {
        record Case(BigDecimal price, int qty) {}
        Case[] cases = {
            new Case(new BigDecimal("29.90"), 2),
            new Case(new BigDecimal("29.90"), 10),
            new Case(new BigDecimal("60.00"), 2),
        };
        for (Case c : cases) {
            BigDecimal total = lineTotal(c.price(), c.qty());
            System.out.printf("price=%s qty=%d -> total=%s%n", c.price(), c.qty(), total);
        }
    }
}
