import java.time.LocalDate;

public class EmpruntManager {
    private final Catalogue<Document> catalogue;   // COMPOSITION
    private final ConfigurationMediatheque config; // INJECTEE (visible dans la signature)
    private int empruntsEnCours = 0;

    // Les dependances sont VISIBLES : on les voit dans le constructeur
    public EmpruntManager(Catalogue<Document> catalogue, ConfigurationMediatheque config) {
        this.catalogue = catalogue;
        this.config = config;
    }

    public void emprunter(String titre) throws MediathequeException {
        // Quota atteint : on refuse avant toute chose
        if (empruntsEnCours >= config.getNbMaxEmprunts()) {
            throw new DocumentIndisponibleException(titre,
                    "quota d'emprunts atteint (" + config.getNbMaxEmprunts() + ")");
        }
        Document d = catalogue.rechercherParTitre(titre)
                .orElseThrow(() -> new DocumentIntrouvableException(titre));
        if (!(d instanceof Empruntable e)) {
            throw new DocumentIndisponibleException(titre, "consultation sur place uniquement");
        }
        // Si l'exception est levee ici, le compteur n'est PAS incremente.
        e.emprunter();
        empruntsEnCours++;
    }

    // Date de retour = debut + duree d'emprunt de la configuration injectee
    public LocalDate dateRetour(LocalDate debut) {
        return debut.plusDays(config.getDureeEmpruntJours());
    }
}
