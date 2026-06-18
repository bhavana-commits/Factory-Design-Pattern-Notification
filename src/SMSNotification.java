public class SMSNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Sending an SMS Notification");
    }

    @Override
    public NotificationType notifcationType() {
        return NotificationType.SMS;
    }
}
