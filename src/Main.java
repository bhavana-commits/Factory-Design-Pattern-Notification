//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //If Notification interface is not created then code becomes tightly coupled
        //Create Notification interface
        //Now if we have to creat objects without factory
        /* Notification email_1=new EmailNotification();
        email_1.send();
        Notification email_2=new EmailNotification();
        email_2.send();
        Notification sms_1=new SMSNotification();
        sms_1.send();
        Notification sms_2=new SMSNotification();
        sms_2.send();*/
        //Here 1.email notification and sms notification is being exposed to client
        // 2.also the code becomes messier if any of the constructors changes
        // (like suppose EmailNotification(String))


        NotificationFactory factory = new NotificationFactory();
        Notification email=factory.createNotification(NotificationType.EMAIL);
        email.send();
        Notification sms=factory.createNotification(NotificationType.SMS);
        sms.send();
    }
}