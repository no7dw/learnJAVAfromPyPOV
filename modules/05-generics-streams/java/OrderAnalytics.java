import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderAnalytics {

    static BigDecimal paidGmv(List<Order> orders) {
        return orders.stream()
                .filter(o -> "PAID".equals(o.status()))
                .map(Order::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    static Map<String, Long> countByStatus(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(Order::status, Collectors.counting()));
    }

    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("o1", "PAID", new BigDecimal("120.00")),
                new Order("o2", "PENDING", new BigDecimal("40.00")),
                new Order("o3", "PAID", new BigDecimal("80.50")),
                new Order("o4", "CANCELLED", new BigDecimal("10.00"))
        );
        System.out.println("paid gmv " + paidGmv(orders));
        System.out.println("by status " + countByStatus(orders));
        List<String> big = orders.stream()
                .filter(o -> o.total().compareTo(new BigDecimal("100")) >= 0)
                .map(Order::id)
                .toList();
        System.out.println("big orders " + big);
    }
}
