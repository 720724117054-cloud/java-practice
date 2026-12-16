
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {

        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    @Override
    void send() {
        System.out.println("\nEMAIL NOTIFICATION");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {

        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        this.phoneNumber = s.phoneNumber;
        this.characterLimit = s.characterLimit;
    }

    @Override
    void send() {
        System.out.println("\nSMS NOTIFICATION");

        String shortMessage = message;

        if (message.length() > characterLimit) {
            shortMessage = message.substring(0, characterLimit);
        }

        System.out.println("Recipient: " + recipient);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Message: " + shortMessage);
    }
}

class PushNotification extends Notification {
    String deviceID;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceID, String priority) {

        super(recipient, message);
        this.deviceID = deviceID;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        this.deviceID = p.deviceID;
        this.priority = p.priority;
    }

    @Override
    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationService {
    public static void main(String[] args) {

        EmailNotification email = new EmailNotification(
            "Arun", "Your order is confirmed",
            "Order Confirmation", true
        );

        SMSNotification sms = new SMSNotification(
            "Arun",
            "Your order is confirmed and will arrive tomorrow",
            "9876543210", 20
        );

        PushNotification push = new PushNotification(
            "Arun", "Your order is confirmed",
            "DEVICE101", "High"
        );

        // Creating copies
        EmailNotification emailCopy =
            new EmailNotification(email);

        SMSNotification smsCopy =
            new SMSNotification(sms);

        PushNotification pushCopy =
            new PushNotification(push);

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
