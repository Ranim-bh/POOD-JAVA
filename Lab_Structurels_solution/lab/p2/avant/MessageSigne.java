public class MessageSigne extends MessageSimple {
    public MessageSigne(String contenu) {
        super(contenu);
    }

    @Override
    public String texte() {
        return super.texte() + " -- Equipe IT";
    }
}
