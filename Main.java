import java.util.List;

public class Main {
    public static void main(String[] args) {
        Catalogue<Document> catalogue = new Catalogue<>();
        catalogue.ajouter(new Livre("Clean Code", 2008, "R. Martin", 464));
        catalogue.ajouter(new Dvd("Inception", 2010, 148));
        catalogue.ajouter(new Revue("Science", 2026, 412));

        // Etape 4 : import via la Factory Method
        Importeur importeur = new ImporteurCsv();
        for (Document d : importeur.importer(List.of(
                "livre;Dune;1965;Herbert;412",
                "dvd;Alien;1979;117"))) {
            catalogue.ajouter(d);
        }

        // Etape 5 : nouveau type, sans modifier l'existant
        for (Document d : new ImporteurLignesLivresAudio()
                .importer(List.of("Le Petit Prince;1943;Saint-Exupery;96;95"))) {
            catalogue.ajouter(d);
        }
        catalogue.afficherTout();

        // Etape 3 : l'unicite de la configuration se decide ICI uniquement
        var config = new ConfigurationMediatheque(21, 5);
        EmpruntManager manager = new EmpruntManager(catalogue, config);

        essayer(manager, "Clean Code");
        essayer(manager, "Clean Code");
        essayer(manager, "Science");
        essayer(manager, "Fantome");
    }

    private static void essayer(EmpruntManager m, String titre) {
        try {
            m.emprunter(titre);
            System.out.println("OK : " + titre);
        } catch (DocumentIntrouvableException e) {
            System.out.println("Introuvable : " + e.getMessage());
        } catch (DocumentIndisponibleException e) {
            System.out.println("Indisponible : " + e.getMessage());
        } catch (MediathequeException e) {
            System.out.println("Autre : " + e.getMessage());
        }
    }
}
