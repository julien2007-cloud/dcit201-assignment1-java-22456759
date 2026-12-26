// Name: ADDY JULIEN OBOE
// Student ID: 22456759
// Question 4: Abstraction (abstract class)

public abstract class Notification {

    private static final int PREVIEW_LENGTH = 30;

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Each channel must supply its own version of these three methods.

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: every channel is sent using the same steps.
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String preview = message;
        if (message.length() > PREVIEW_LENGTH) {
            preview = message.substring(0, PREVIEW_LENGTH) + "...";
        }
        return String.format("%s to %s: %s (GHS %.2f)", getChannel(), recipient, preview, getCost());
    }
}
