public class AdaptateurSms implements Notificateur {
    private final ServiceSmsExterne service;

    public AdaptateurSms(ServiceSmsExterne service) {
        this.service = service;
    }

    @Override
    public void notifier(String destinataire, String message) {
        service.envoyerSms(destinataire, message);
    }
}
