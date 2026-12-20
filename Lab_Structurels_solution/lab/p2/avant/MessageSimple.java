public class MessageSimple implements Message {
    private final String contenu;

    public MessageSimple(String contenu) {
        this.contenu = contenu;
    }

    @Override
    public String texte() {
        return contenu;
    }
}
