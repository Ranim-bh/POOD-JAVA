public class MainApres {
    public static void main(String[] args) {
        Alerte alerteEmail = new Alerte(new NotificateurEmail());
        alerteEmail.declencher("admin@it.tn", "Serveur arrete");

        Alerte alerteSms = new Alerte(new AdaptateurSms(new ServiceSmsExterne()));
        alerteSms.declencher("+21612345678", "Serveur arrete");
    }
}
