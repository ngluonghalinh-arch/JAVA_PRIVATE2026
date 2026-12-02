public class AppSender extends BaseMessageSender{
    public AppSender(String senderName) {
        super(senderName);
    }

    @Override
    public String send(String message) {
        return getSenderName() + " gui thong bao ung dung: " + message;
    }
}
