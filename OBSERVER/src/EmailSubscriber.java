
public class EmailSubscriber implements Observer {
    private final String email;

    public EmailSubscriber(String email) {
        this.email = email;
    }

    @Override
    public void update(String watchModel, String releaseDate, double price) {
        System.out.println("   EMAIL to " + email + ":");
        System.out.println("   Subject: New " + watchModel + " Available!");
        System.out.println("   Release Date: " + releaseDate);
        System.out.printf("   Price: $%.2f%n", price);
        System.out.println("   Click here to pre-order now!");
        System.out.println();
    }
}
