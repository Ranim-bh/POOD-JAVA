public class Email {
    private final String destinataire;
    private final String copie;
    private final String copieCachee;
    private final String objet;
    private final String corps;
    private final boolean accuseReception;
    private final boolean urgent;

    public Email(String destinataire, String copie, String copieCachee,
                 String objet, String corps,
                 boolean accuseReception, boolean urgent) {
        this.destinataire = destinataire;
        this.copie = copie;
        this.copieCachee = copieCachee;
        this.objet = objet;
        this.corps = corps;
        this.accuseReception = accuseReception;
        this.urgent = urgent;
    }

    public String toString() {
        return "Email[to=" + destinataire + ", cc=" + copie + ", objet=" + objet
                + ", accuse=" + accuseReception + ", urgent=" + urgent + "]";
    }
}
