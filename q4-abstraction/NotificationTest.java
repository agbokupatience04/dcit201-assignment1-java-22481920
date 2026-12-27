// Name: Agboku Patience
// Student ID: 22481920
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // SMS notifications
        service.add(new SmsNotification("0249824567", "Your examination results are ready. Please check your student portal."));

        // SMS longer than 160 characters
        service.add(new SmsNotification("0591234567", "Dear student, this is a reminder that registration for the next semester " + "will close soon. Please complete your registration and make "+ "sure all required fees have been paid before the deadline."));

        // Email notification
        service.add(new EmailNotification("student@gmail.com", "Your admission application has been received successfully."));

        // Push notification
        service.add(new PushNotification("tok_1234567890", "You have a new announcement from your faculty."));

        // Invalid recipient
        service.add(new SmsNotification("12345", "This message has an invalid phone number."));

        System.out.println("NOTIFICATION RESULTS");

        System.out.println("--------------------------------");

        double totalCost = service.sendAll();

        System.out.println("--------------------------------");

        System.out.printf("Total Notification Cost: GHS %.2f%n", totalCost);

        System.out.println();

        System.out.println("SCHEDULED NOTIFICATIONS");
        
        System.out.println("--------------------------------");

        service.scheduleAll("2026-12-28 09:00");

    }

}
