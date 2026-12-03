import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Minimal JSON object-of-strings loader (no external deps).
 * Projects use Jackson for real work.
 */
public class LoadPricebook {

    private static final Pattern ENTRY = Pattern.compile("\\\"([^\\\"]+)\\\"\\s*:\\s*\\\"([^\\\"]+)\\\"");

    static Map<String, BigDecimal> loadPrices(Path path) throws Exception {
        String text = Files.readString(path, StandardCharsets.UTF_8);
        Map<String, BigDecimal> out = new LinkedHashMap<>();
        Matcher m = ENTRY.matcher(text);
        while (m.find()) {
            out.put(m.group(1), new BigDecimal(m.group(2)));
        }
        return out;
    }

    public static void main(String[] args) throws Exception {
        Path data = Path.of("modules/07-io-json/data/pricebook.json");
        if (!Files.exists(data)) {
            // when run from module out via helper, resolve from repo root-ish
            data = Path.of("data/pricebook.json");
            if (!Files.exists(data)) {
                data = Path.of("..", "data", "pricebook.json").normalize();
            }
        }
        Map<String, BigDecimal> prices = loadPrices(data);
        prices.forEach((sku, px) -> System.out.println(sku + "=" + px));
        BigDecimal total = prices.get("SKU-TEE").multiply(BigDecimal.valueOf(2))
                .add(prices.get("SKU-MUG"));
        System.out.println("cart_total " + total);
    }
}
