import java.math.BigDecimal;

public class CartDemo {
    public static void main(String[] args) {
        Product tee = new Product("SKU-TEE", "Logo Tee", new BigDecimal("29.90"));
        Product hat = new Product("SKU-HAT", "Cap", new BigDecimal("15.00"));
        Cart cart = new Cart();
        cart.add(tee, 2);
        cart.add(hat, 1);
        System.out.println("subtotal " + cart.subtotal());
        System.out.println("total " + cart.totalWithTax(new UsOnlinePricing()));
    }
}
