import org.junit.jupiter.api.*;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class EmpruntManagerTest {
    private Catalogue<Document> catalogue;

    @BeforeEach
    void preparer() {
        // Chaque test repart d'un catalogue neuf (aucun etat partage)
        catalogue = new Catalogue<>();
        catalogue.ajouter(new Livre("Dune", 1965, "Herbert", 412));
    }

    @Test
    void dureePersonnalisee() {
        var manager = new EmpruntManager(catalogue, new ConfigurationMediatheque(7, 5));
        assertEquals(LocalDate.of(2026, 10, 8), manager.dateRetour(LocalDate.of(2026, 10, 1)));
    }

    @Test
    void dureeParDefaut() {
        var manager = new EmpruntManager(catalogue, new ConfigurationMediatheque(21, 5));
        assertEquals(LocalDate.of(2026, 10, 22), manager.dateRetour(LocalDate.of(2026, 10, 1)));
    }

    @Test
    void quotaAtteint() throws Exception {
        var manager = new EmpruntManager(catalogue, new ConfigurationMediatheque(21, 1));
        manager.emprunter("Dune");
        assertThrows(DocumentIndisponibleException.class, () -> manager.emprunter("Dune"));
    }
}
