public class ImporteurLignesLivresAudio extends Importeur {
    @Override
    protected Document creerDocument(String ligne) {
        // format : titre;annee;auteur;nbPages;dureeMinutes
        String[] c = ligne.split(";");
        return new LivreAudio(c[0], Integer.parseInt(c[1]), c[2],
                Integer.parseInt(c[3]), Integer.parseInt(c[4]));
    }
}
