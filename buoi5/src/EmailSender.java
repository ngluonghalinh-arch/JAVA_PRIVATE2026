public class EmailSender extends BaseMessageSender{
    public EmailSender(String senderName) {
        super(senderName);
    }

    @Override
    public String send(String message) {
        return getSenderName() + " gui Email: " + message;
    }
}
