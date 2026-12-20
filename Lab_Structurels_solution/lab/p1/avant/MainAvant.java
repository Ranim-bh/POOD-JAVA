public class MainAvant {
    public static void main(String[] args) {
        Alerte alerte = new Alerte(new NotificateurEmail());
        alerte.declencher("admin@it.tn", "Serveur arrete");
    }
}
