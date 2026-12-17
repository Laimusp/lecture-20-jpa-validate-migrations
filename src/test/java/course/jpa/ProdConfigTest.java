package course.jpa;

import java.io.IOException;
import java.util.Properties;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProdConfigTest {
    @Test
    void bothProfilesValidate() throws IOException {
        for (String file : new String[]{"/application.properties", "/application-prod.properties"}) {
            var properties = new Properties();
            try (var in = getClass().getResourceAsStream(file)) {
                properties.load(in);
            }
            assertEquals("validate", properties.getProperty("spring.jpa.hibernate.ddl-auto"));
            assertEquals("false", properties.getProperty("spring.jpa.open-in-view"));
        }
    }
}
