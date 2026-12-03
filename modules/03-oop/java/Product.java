import java.math.BigDecimal;

/** Immutable product data. */
public record Product(String sku, String name, BigDecimal unitPrice) {
    public Product {
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("sku");
        if (unitPrice == null || unitPrice.signum() < 0) throw new IllegalArgumentException("price");
    }
}
