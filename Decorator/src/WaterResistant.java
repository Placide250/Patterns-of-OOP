
public class WaterResistant extends FeatureDecorator {

    public WaterResistant(Notification notification) {
        super(notification);
    }

    public String getMessage() {
        return notification.getMessage() +
                "\n\n WATER RESISTANT FEATURE ADDED!" +
                "\n   • Swim-proof up to 50 meters" +
                "\n   • Perfect for swimmers and water sports enthusiasts" +
                "\n   • Track your swimming workouts with confidence";
    }
    public void send() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println(" NOTIFICATION TO: " + getCustomerName());
        System.out.println("=".repeat(70));
        System.out.println(getMessage());
        System.out.println("=".repeat(70));
    }
}
