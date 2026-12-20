public class MessageHorodateEtSigne extends MessageSimple {
    public MessageHorodateEtSigne(String contenu) {
        super(contenu);
    }

    @Override
    public String texte() {
        return "[12:00] " + super.texte() + " -- Equipe IT";
    }
}
