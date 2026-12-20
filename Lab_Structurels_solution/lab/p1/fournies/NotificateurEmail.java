public class NotificateurEmail implements Notificateur {
    @Override
    public void notifier(String destinataire, String message) {
        System.out.println("[Email] " + destinataire + " : " + message);
    }
}
