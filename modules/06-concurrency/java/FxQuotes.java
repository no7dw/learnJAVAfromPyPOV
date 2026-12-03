import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class FxQuotes {

    static Map.Entry<String, BigDecimal> fetchQuote(String pair) throws InterruptedException {
        Thread.sleep(150); // fake network
        Map<String, BigDecimal> table = Map.of(
                "USDJPY", new BigDecimal("151.20"),
                "EURUSD", new BigDecimal("1.08"),
                "GBPUSD", new BigDecimal("1.27")
        );
        return Map.entry(pair, table.get(pair));
    }

    public static void main(String[] args) throws Exception {
        List<String> pairs = List.of("USDJPY", "EURUSD", "GBPUSD");
        long t0 = System.nanoTime();
        ExecutorService pool = Executors.newFixedThreadPool(3);
        try {
            List<Callable<Map.Entry<String, BigDecimal>>> tasks = pairs.stream()
                    .map(p -> (Callable<Map.Entry<String, BigDecimal>>) () -> fetchQuote(p))
                    .toList();
            List<Future<Map.Entry<String, BigDecimal>>> futures = pool.invokeAll(tasks);
            for (Future<Map.Entry<String, BigDecimal>> f : futures) {
                Map.Entry<String, BigDecimal> e = f.get(1, TimeUnit.SECONDS);
                System.out.println(e.getKey() + " " + e.getValue());
            }
        } finally {
            pool.shutdown();
        }
        double elapsed = (System.nanoTime() - t0) / 1_000_000_000.0;
        System.out.printf("elapsed_sec=%.2f%n", elapsed);
    }
}
