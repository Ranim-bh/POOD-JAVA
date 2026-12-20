public class Email {
    private final String destinataire;
    private final String copie;
    private final String copieCachee;
    private final String objet;
    private final String corps;
    private final boolean accuseReception;
    private final boolean urgent;

    private Email(Builder b) {
        this.destinataire = b.destinataire;
        this.copie = b.copie;
        this.copieCachee = b.copieCachee;
        this.objet = b.objet;
        this.corps = b.corps;
        this.accuseReception = b.accuseReception;
        this.urgent = b.urgent;
    }

    public String toString() {
        return "Email[to=" + destinataire + ", cc=" + copie + ", objet=" + objet
                + ", accuse=" + accuseReception + ", urgent=" + urgent + "]";
    }

    public static class Builder {
        private final String destinataire;
        private String copie;
        private String copieCachee;
        private String objet = "(sans objet)";
        private String corps;
        private boolean accuseReception;
        private boolean urgent;

        public Builder(String destinataire) {
            this.destinataire = destinataire;
        }

        public Builder copie(String copie) {
            this.copie = copie;
            return this;
        }

        public Builder copieCachee(String copieCachee) {
            this.copieCachee = copieCachee;
            return this;
        }

        public Builder objet(String objet) {
            this.objet = objet;
            return this;
        }

        public Builder corps(String corps) {
            this.corps = corps;
            return this;
        }

        public Builder accuseReception(boolean accuseReception) {
            this.accuseReception = accuseReception;
            return this;
        }

        public Builder urgent(boolean urgent) {
            this.urgent = urgent;
            return this;
        }

        public Email build() {
            if (destinataire == null || destinataire.isBlank()) {
                throw new IllegalStateException("Destinataire obligatoire");
            }
            return new Email(this);
        }
    }
}
