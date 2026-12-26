// Name: ADDY JULIEN OBOE
// Student ID: 22456759
// Question 4: Abstraction (test program)

public class NotificationTest {

    public static void main(String[] args) {
        String longMessage = "Dear student, registration for the first semester closes on Friday at 5 pm. "
                + "Please log in to the student portal, confirm your courses, print your registration form "
                + "and submit a signed copy to the department office before the deadline.";

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lecture moved to 10 am."));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new SmsNotification("12345", "This SMS has an invalid number."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment has been marked. Check Sakai."));
        service.add(new EmailNotification("kofi.at.ug", "This email address has no @ sign."));
        service.add(new PushNotification("tok_abc12345", "Library closes at 9 pm today."));
        service.add(new PushNotification("tok_abc", "This device token is too short."));

        System.out.println("Length of the long SMS: " + longMessage.length() + " characters");

        System.out.println("\n--- Sending ---");
        double total = service.sendAll();

        System.out.println("\n--- Total cost ---");
        System.out.printf("GHS %.2f%n", total);

        System.out.println("\n--- Scheduling ---");
        service.scheduleAll("2026-10-05 08:00");
    }
}
