public class PushNotification extends Notification{
    public PushNotification(String recipient, String createdAt) {
        super(recipient, createdAt);
    }

    @Override
    public void send() {
        System.out.println("Wyslano powiadomienie");
    }
}
