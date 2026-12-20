package sets.notification;

public class EmailNotification implements NotificationChannel {
    public void send(String recipient, String message) {
        System.out.println("EMAIL to " + recipient + ": " + message);
    }
}
