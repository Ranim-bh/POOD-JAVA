public class MainAvant {
    public static void main(String[] args) {
        Lumieres lumieres = new Lumieres();
        Projecteur projecteur = new Projecteur();
        Amplificateur ampli = new Amplificateur();
        LecteurDvd lecteur = new LecteurDvd();

        lumieres.baisser(10);
        projecteur.allumer();
        projecteur.regler("DVD");
        ampli.allumer();
        ampli.regler(8);
        lecteur.allumer();
        lecteur.lire("Inception");

        lecteur.eteindre();
        ampli.eteindre();
        projecteur.eteindre();
        lumieres.allumer();
    }
}
