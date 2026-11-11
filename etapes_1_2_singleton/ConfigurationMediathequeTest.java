import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

// Flagrant delit : avec @Order(1)/(2) dureeParDefaut est ROUGE ; inverser les @Order -> VERT.
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ConfigurationMediathequeTest {
    @Test @Order(1)
    void dureePersonnalisee() {
        ConfigurationMediatheque.getInstance().setDureeEmprunt(7);
        assertEquals(7, ConfigurationMediatheque.getInstance().getDureeEmpruntJours());
    }

    @Test @Order(2)
    void dureeParDefaut() {
        assertEquals(21, ConfigurationMediatheque.getInstance().getDureeEmpruntJours());
    }
}
