// Name: Agboku Patience
// Student ID: 22481920
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable{

    public EmailNotification(String recipient,String message){
        super(recipient,message);

    }
    @Override
    public String getChannel(){
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        int atPosition = getRecipient().indexOf("@");
        int dotPosition = getRecipient().lastIndexOf(".");
        return atPosition > 0 && dotPosition > atPosition + 1 && dotPosition < getRecipient().length() - 1;
    }

    @Override
    public double getCost(){
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule email: invalid recipient.";
        }
        return "Email scheduled for " + dateTime + " to " + getRecipient();
    }
}
