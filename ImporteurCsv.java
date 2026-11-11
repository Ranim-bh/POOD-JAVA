public class ImporteurCsv extends Importeur {
    @Override
    protected Document creerDocument(String ligne) {
        String[] c = ligne.split(";"); // type;titre;annee;champ3[;champ4]
        return switch (c[0]) {
            // livre;titre;annee;auteur;nbPages
            case "livre" -> new Livre(c[1], Integer.parseInt(c[2]), c[3], Integer.parseInt(c[4]));
            // dvd;titre;annee;dureeMin
            case "dvd"   -> new Dvd(c[1], Integer.parseInt(c[2]), Integer.parseInt(c[3]));
            // revue;titre;annee;numero
            case "revue" -> new Revue(c[1], Integer.parseInt(c[2]), Integer.parseInt(c[3]));
            default -> throw new IllegalArgumentException("Type : " + c[0]);
        };
        // Ce switch est CONFINE dans une seule classe dont c'est l'unique responsabilite.
    }
}
