package hospitaltests;

import hospital.HealthIndexProcessor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HealthIndexTest {
        private final HealthIndexProcessor processor = new HealthIndexProcessor();
 // Test pour un index de santé multiple de 3 uniquement
    @Test
    void testCardiacOnly() {
        assertEquals("Cardiologie", processor.process(33));
    }
 // Test pour un index de santé multiple de 5 uniquement
    @Test
    void testFractureOnly() {
        assertEquals("Traumatologie", processor.process(55));
    }
 // Test pour un index de santé multiple de 3 et 5
    @Test
    void testBothPathologies() {
        assertEquals("Cardiologie, Traumatologie", processor.process(15));
    }
 // Teste le cas où l'index de santé ne correspond à aucune pathologie
    @Test
    void testNoPathology() {
        assertEquals("", processor.process(7));
    }
}
