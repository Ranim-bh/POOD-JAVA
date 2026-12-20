public class CinemaMaison {
    private final Lumieres lumieres;
    private final Projecteur projecteur;
    private final Amplificateur ampli;
    private final LecteurDvd lecteur;

    public CinemaMaison(Lumieres lumieres, Projecteur projecteur,
                        Amplificateur ampli, LecteurDvd lecteur) {
        this.lumieres = lumieres;
        this.projecteur = projecteur;
        this.ampli = ampli;
        this.lecteur = lecteur;
    }

    public void regarder(String film) {
        lumieres.baisser(10);
        projecteur.allumer();
        projecteur.regler("DVD");
        ampli.allumer();
        ampli.regler(8);
        lecteur.allumer();
        lecteur.lire(film);
    }

    public void terminer() {
        lecteur.eteindre();
        ampli.eteindre();
        projecteur.eteindre();
        lumieres.allumer();
    }
}
