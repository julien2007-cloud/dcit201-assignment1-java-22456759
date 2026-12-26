// Name: ADDY JULIEN OBOE
// Student ID: 22456759
// Question 4: Abstraction (NotificationService)

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Prints each result and returns the total cost of the valid notifications.
    public double sendAll() {
        double totalCost = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }
        return totalCost;
    }

    // Skips notifications that are invalid or that cannot be scheduled.
    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
