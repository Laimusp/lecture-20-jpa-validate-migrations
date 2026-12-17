package course.jpa;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    protected Product() {}

    public Product(String name, BigDecimal price) {
        if (name == null || name.isBlank() || name.length() > 200) {
            throw new IllegalArgumentException("Название должно содержать от 1 до 200 символов");
        }
        if (price == null || price.signum() < 0 || price.scale() > 2 || price.compareTo(BigDecimal.TEN.pow(10)) >= 0) {
            throw new IllegalArgumentException("Допустимая цена от 0 до 9999999999.99 с точностью до копейки");
        }
        this.name = name.strip();
        this.price = price;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
}
