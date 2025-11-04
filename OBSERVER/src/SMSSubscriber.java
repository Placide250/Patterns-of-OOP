
public class SMSSubscriber implements Observer {
    private final String phoneNumber;

    public SMSSubscriber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(String watchModel, String releaseDate, double price) {
        System.out.println(" SMS to " + phoneNumber + ":");
        System.out.printf("   Apple: %s now available for $%.2f! Release: %s%n",
                watchModel, price, releaseDate);
        System.out.println();
    }
}
