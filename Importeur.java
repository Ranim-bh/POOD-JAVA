import java.util.ArrayList;
import java.util.List;

public abstract class Importeur {
    // Squelette commun, FINAL : les sous-classes ne peuvent pas le modifier
    public final List<Document> importer(List<String> lignes) {
        List<Document> docs = new ArrayList<>();
        for (String ligne : lignes) {
            if (!ligne.isBlank()) {
                docs.add(creerDocument(ligne)); // <- FACTORY METHOD
            }
        }
        return docs;
    }

    // Les sous-classes DECIDENT de la classe concrete a instancier
    protected abstract Document creerDocument(String ligne);
}
