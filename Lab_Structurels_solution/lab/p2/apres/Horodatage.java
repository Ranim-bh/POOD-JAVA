public class Horodatage extends DecorateurMessage {
    public Horodatage(Message message) {
        super(message);
    }

    @Override
    public String texte() {
        return "[12:00] " + message.texte();
    }
}
