// Name: ADDY JULIEN OBOE
// Student ID: 22456759
// Question 4: Abstraction (PushNotification)

// Push notifications cannot be scheduled, so this class does not implement Schedulable.
public class PushNotification extends Notification {

    private static final int MIN_TOKEN_LENGTH = 12;

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().startsWith("tok_")
                && getRecipient().length() >= MIN_TOKEN_LENGTH;
    }

    @Override
    public double getCost() {
        return 0;
    }
}
