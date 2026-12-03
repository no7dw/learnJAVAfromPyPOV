import java.math.BigDecimal;

public final class UsOnlinePricing implements Pricing {
    @Override
    public BigDecimal taxRate() {
        return new BigDecimal("0.08");
    }
}
