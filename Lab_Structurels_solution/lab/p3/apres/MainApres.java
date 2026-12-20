public class MainApres {
    public static void main(String[] args) {
        CinemaMaison cinema = new CinemaMaison(new Lumieres(), new Projecteur(),
                new Amplificateur(), new LecteurDvd());

        cinema.regarder("Inception");
        cinema.terminer();
    }
}
