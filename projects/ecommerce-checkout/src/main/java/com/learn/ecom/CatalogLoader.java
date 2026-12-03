package com.learn.ecom;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CatalogLoader {
    private final ObjectMapper mapper = new ObjectMapper();

    public Map<String, Product> loadFromClasspath(String resource) throws Exception {
        try (InputStream in = CatalogLoader.class.getClassLoader().getResourceAsStream(resource)) {
            if (in == null) throw new IllegalArgumentException("missing resource " + resource);
            List<Map<String, String>> rows = mapper.readValue(in, new TypeReference<>() {});
            return rows.stream()
                    .map(r -> new Product(r.get("sku"), r.get("name"), new BigDecimal(r.get("unitPrice"))))
                    .collect(Collectors.toMap(Product::sku, Function.identity()));
        }
    }
}
