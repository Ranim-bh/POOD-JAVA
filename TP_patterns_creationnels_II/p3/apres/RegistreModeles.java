import java.util.HashMap;
import java.util.Map;

public class RegistreModeles {
    private final Map<String, Brouillon> modeles = new HashMap<>();

    public void enregistrer(String nom, Brouillon modele) {
        modeles.put(nom, modele);
    }

    public Brouillon creer(String nom) {
        Brouillon modele = modeles.get(nom);
        if (modele == null) {
            throw new IllegalArgumentException("Modele inconnu : " + nom);
        }
        return modele.copie();
    }
}
