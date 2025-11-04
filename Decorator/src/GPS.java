
public class GPS extends FeatureDecorator {

    public GPS(Notification notification) {
        super(notification);
    }

    public String getMessage() {
        return notification.getMessage() +
                "\n\n GPS NAVIGATION WITH COMPASS!" +
                "\n   • Built-in GPS for accurate tracking" +
                "\n   • Digital compass for orientation" +
                "\n   • Never get lost on your adventures" +
                "\n   • Works without your iPhone nearby";
    }
    public void send() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println(" NOTIFICATION TO: " + getCustomerName());
        System.out.println("=".repeat(70));
        System.out.println(getMessage());
        System.out.println("=".repeat(70));
    }
}
