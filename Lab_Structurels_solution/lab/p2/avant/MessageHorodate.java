public class MessageHorodate extends MessageSimple {
    public MessageHorodate(String contenu) {
        super(contenu);
    }

    @Override
    public String texte() {
        return "[12:00] " + super.texte();
    }
}
