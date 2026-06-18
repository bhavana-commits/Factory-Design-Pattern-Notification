public class EmailNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Sending an email notification");
    }

    @Override
    public NotificationType notifcationType() {
        return NotificationType.EMAIL;
    }
}
