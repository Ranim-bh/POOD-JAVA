import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ImporteurTest {
    @Test
    void importCsvCreeLesBonsTypes() {
        List<Document> docs = new ImporteurCsv().importer(List.of(
                "livre;Dune;1965;Herbert;412", "", "dvd;Alien;1979;117", "revue;Science;2026;412"));
        assertEquals(3, docs.size()); // ligne vide ignoree
        assertInstanceOf(Livre.class, docs.get(0));
        assertInstanceOf(Dvd.class, docs.get(1));
        assertInstanceOf(Revue.class, docs.get(2));
    }

    @Test
    void typeInconnu() {
        assertThrows(IllegalArgumentException.class,
                () -> new ImporteurCsv().importer(List.of("cd;Truc;2000")));
    }

    @Test
    void livreAudio() {
        List<Document> docs = new ImporteurLignesLivresAudio()
                .importer(List.of("Le Petit Prince;1943;Saint-Exupery;96;95"));
        LivreAudio la = assertInstanceOf(LivreAudio.class, docs.get(0));
        assertEquals(95, la.getDureeMinutes());
    }
}
