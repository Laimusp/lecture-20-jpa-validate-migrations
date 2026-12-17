package course.jpa;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
    private final ProductRepository products;

    public ProductService(ProductRepository products) {
        this.products = products;
    }

    @Transactional
    public long create(String name, BigDecimal price) {
        return products.save(new Product(name, price)).getId();
    }

    @Transactional(readOnly = true)
    public Product find(long id) {
        return products.findById(id).orElseThrow(() -> new IllegalArgumentException("Товар не найден"));
    }
}
