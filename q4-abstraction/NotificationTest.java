// Name: Owusu Kelvin Lawson
// Student ID: 22453052
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new SmsNotification("0209876543",
                "Dear student, the DCIT 201 lab has moved. ".repeat(5))); // over 160 characters
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results have been released on the portal."));
        service.add(new EmailNotification("student.ug@edu", "This one should fail too."));
        service.add(new PushNotification("tok_abc12345", "Assignment 1 is due soon."));
        service.add(new PushNotification("tok_1", "Token too short."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
