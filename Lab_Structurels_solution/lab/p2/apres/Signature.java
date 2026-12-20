public class Signature extends DecorateurMessage {
    public Signature(Message message) {
        super(message);
    }

    @Override
    public String texte() {
        return message.texte() + " -- Equipe IT";
    }
}
