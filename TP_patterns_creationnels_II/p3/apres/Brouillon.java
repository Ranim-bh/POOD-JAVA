import java.util.ArrayList;
import java.util.List;

public class Brouillon implements Copiable<Brouillon> {
    private String objet;
    private String corps;
    private List<String> piecesJointes;

    public Brouillon(String objet, String corps, List<String> piecesJointes) {
        this.objet = objet;
        this.corps = corps;
        this.piecesJointes = piecesJointes;
    }

    public String getObjet() {
        return objet;
    }

    public String getCorps() {
        return corps;
    }

    public List<String> getPiecesJointes() {
        return piecesJointes;
    }

    public void setObjet(String o) {
        this.objet = o;
    }

    public Brouillon copie() {
        return new Brouillon(objet, corps, new ArrayList<>(piecesJointes));
    }

    public String toString() {
        return "Brouillon[objet=" + objet + ", pj=" + piecesJointes + "]";
    }
}
