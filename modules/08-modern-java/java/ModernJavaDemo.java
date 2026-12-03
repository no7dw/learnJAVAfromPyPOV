import java.math.BigDecimal;

public class ModernJavaDemo {

    public record TradeTicket(String symbol, Side side, int qty, BigDecimal price) {
        public enum Side { BUY, SELL }

        public BigDecimal notional() {
            return price.multiply(BigDecimal.valueOf(qty));
        }
    }

    public sealed interface Payment permits CardPayment, WireTransfer {}
    public record CardPayment(String last4) implements Payment {}
    public record WireTransfer(String iban) implements Payment {}

    static String describe(Payment p) {
        // Java 17: pattern matching for instanceof (switch patterns land fully in 21)
        if (p instanceof CardPayment c) {
            return "card ****" + c.last4();
        }
        if (p instanceof WireTransfer w) {
            return "wire " + w.iban();
        }
        throw new IllegalStateException("unexpected payment: " + p);
    }

    static String statusColor(String status) {
        return switch (status) {
            case "PAID" -> "green";
            case "PENDING" -> "yellow";
            case "CANCELLED", "FAILED" -> "red";
            default -> "gray";
        };
    }

    public static void main(String[] args) {
        var ticket = new TradeTicket("AAPL", TradeTicket.Side.BUY, 10, new BigDecimal("190.5"));
        System.out.println(ticket + " notional " + ticket.notional());
        System.out.println(describe(new CardPayment("4242")));
        System.out.println(describe(new WireTransfer("DE00")));
        System.out.println(statusColor("PAID"));

        String report = """
                symbol=%s
                side=%s
                notional=%s
                """.formatted(ticket.symbol(), ticket.side(), ticket.notional());
        System.out.print(report);
    }
}
