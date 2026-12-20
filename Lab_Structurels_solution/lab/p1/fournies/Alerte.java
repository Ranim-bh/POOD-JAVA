public class Alerte {
    private final Notificateur notificateur;

    public Alerte(Notificateur notificateur) {
        this.notificateur = notificateur;
    }

    public void declencher(String destinataire, String message) {
        notificateur.notifier(destinataire, "ALERTE : " + message);
    }
}
