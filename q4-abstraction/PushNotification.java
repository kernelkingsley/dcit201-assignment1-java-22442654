// Name: Kingsley Mawuli Torkuebu
// Student ID: 22442654
// Question 4: Abstraction

public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().startsWith("tok_") && getRecipient().length() >= 12;
    }

    @Override
    public double getCost() {
        return 0;
    }
}
