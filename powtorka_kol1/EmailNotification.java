public class EmailNotification extends Notification implements Loggable{
    public EmailNotification(String recipient, String createdAt) {
        super(recipient, createdAt);
    }

    @Override
    public void log() {
        System.out.println("Zalogowano do Emaila");
    }

    @Override
    public void send() {
        System.out.println("Wyslano Email");
    }
}
