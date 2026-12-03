import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void add(Product product, int qty) {
        items.add(new CartItem(product, qty));
    }

    public BigDecimal subtotal() {
        return items.stream()
                .map(CartItem::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal totalWithTax(Pricing pricing) {
        BigDecimal sub = subtotal();
        return sub.add(sub.multiply(pricing.taxRate())).setScale(2, RoundingMode.HALF_UP);
    }

    public List<CartItem> items() {
        return List.copyOf(items);
    }
}
