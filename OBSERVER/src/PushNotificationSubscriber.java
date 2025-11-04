
public class PushNotificationSubscriber implements Observer {
    private final String username;

    public PushNotificationSubscriber(String username) {
        this.username = username;
    }

    @Override
    public void update(String watchModel, String releaseDate, double price) {
        System.out.println(" PUSH NOTIFICATION to @" + username + ":");
        System.out.println("    " + watchModel + " is here!");
        System.out.printf("   Starting at $%.2f | Available: %s%n", price, releaseDate);
        System.out.println();
    }
}
