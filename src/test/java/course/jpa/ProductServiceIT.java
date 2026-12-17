package course.jpa;

import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = "spring.jpa.hibernate.ddl-auto=update")
@ActiveProfiles("prod")
@Transactional
class ProductServiceIT {
    @Autowired ProductService service;
    @Autowired EntityManager manager;

    @Test
    void prodPreventsUpdate() {
        var settings = manager.getEntityManagerFactory().getProperties();
        assertEquals("validate", settings.get("hibernate.hbm2ddl.auto"));
    }

    @Test
    void readFromPostgres() {
        long id = service.create("Книга", new BigDecimal("199.90"));
        manager.flush();
        manager.clear();
        var product = service.find(id);
        assertEquals("Книга", product.getName());
        assertEquals(new BigDecimal("199.90"), product.getPrice());
    }

    @Test
    void invalidProduct() {
        assertThrows(IllegalArgumentException.class, () -> service.create("Книга", new BigDecimal("-1")));
        assertThrows(IllegalArgumentException.class, () -> service.create(" ", BigDecimal.ZERO));
    }
}
