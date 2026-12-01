public abstract class Notification {
    private String recipient;
    private String createdAt;

    public Notification(String recipient, String createdAt) {
        this.recipient = recipient;
        this.createdAt = createdAt;
    }

    public abstract void send();
}
