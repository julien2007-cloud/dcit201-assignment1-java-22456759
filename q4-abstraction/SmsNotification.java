// Name: ADDY JULIEN OBOE
// Student ID: 22456759
// Question 4: Abstraction (SmsNotification)

public class SmsNotification extends Notification implements Schedulable {

    private static final int CHARACTERS_PER_SMS = 160;
    private static final double COST_PER_SMS = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        // Dividing by a double and rounding up charges for any part of 160 characters.
        double parts = Math.ceil(getMessage().length() / (double) CHARACTERS_PER_SMS);
        return parts * COST_PER_SMS;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
