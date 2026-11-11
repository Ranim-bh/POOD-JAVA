public class LivreAudio extends Livre {
    private final int dureeMinutes;

    public LivreAudio(String titre, int annee, String auteur, int nbPages, int dureeMinutes) {
        super(titre, annee, auteur, nbPages); // reutilise tout Livre
        this.dureeMinutes = dureeMinutes;
    }

    public int getDureeMinutes() { return dureeMinutes; }

    @Override
    public String descriptionCourte() {
        return super.descriptionCourte().replace("[Livre]", "[LivreAudio]") + ", " + dureeMinutes + " min";
    }
}
