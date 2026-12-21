// Name: Kingsley Mawuli Torkuebu
// Student ID: 22442654
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // repeat() makes an SMS that is longer than 160 characters
        String longMessage = "Lectures move to the new block next week. ".repeat(5);

        service.add(new SmsNotification("0241234567", "Your lab is at 2pm today."));
        service.add(new SmsNotification("0559876543", longMessage));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Assignment 1 is now on Sakai. Check the deadline."));
        service.add(new PushNotification("tok_abc123xyz", "New grade posted."));
        service.add(new SmsNotification("12345", "This one should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        System.out.println();
        service.scheduleAll("2027-01-15 09:00");
    }
}
