public class SmsNotification extends Notification{
    public SmsNotification(String recipient, String createdAt) {
        super(recipient, createdAt);
    }

    @Override
    public void send() {
        System.out.println("Wyslano SMS");
    }
}
