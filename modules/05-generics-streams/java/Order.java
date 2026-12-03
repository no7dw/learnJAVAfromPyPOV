import java.math.BigDecimal;

public record Order(String id, String status, BigDecimal total) {}
