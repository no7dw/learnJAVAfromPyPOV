import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/** Inventory + portfolio value using Map (Java twin). */
public class InventoryAndPrices {

    static boolean reserve(Map<String, Integer> stock, String sku, int qty) {
        int available = stock.getOrDefault(sku, 0);
        if (available < qty) {
            return false;
        }
        stock.put(sku, available - qty);
        return true;
    }

    static BigDecimal portfolioValue(Map<String, Integer> qty, Map<String, BigDecimal> prices) {
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<String, Integer> e : qty.entrySet()) {
            BigDecimal px = prices.getOrDefault(e.getKey(), BigDecimal.ZERO);
            total = total.add(px.multiply(BigDecimal.valueOf(e.getValue())));
        }
        return total;
    }

    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        stock.put("SKU-TEE", 12);
        stock.put("SKU-HAT", 3);

        System.out.println("reserve 5 tee: " + reserve(stock, "SKU-TEE", 5) + " stock=" + stock);
        System.out.println("reserve 4 hat: " + reserve(stock, "SKU-HAT", 4) + " stock=" + stock);

        Map<String, Integer> positions = Map.of("AAPL", 10, "MSFT", 5); // immutable map
        Map<String, BigDecimal> prices = Map.of(
                "AAPL", new BigDecimal("190.50"),
                "MSFT", new BigDecimal("420.00")
        );
        System.out.println("portfolio: " + portfolioValue(positions, prices));
    }
}
