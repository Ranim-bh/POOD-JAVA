public class Majuscules extends DecorateurMessage {
    public Majuscules(Message message) {
        super(message);
    }

    @Override
    public String texte() {
        return message.texte().toUpperCase();
    }
}
