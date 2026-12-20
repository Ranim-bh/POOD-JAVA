public abstract class DecorateurMessage implements Message {
    protected final Message message;

    public DecorateurMessage(Message message) {
        this.message = message;
    }
}
