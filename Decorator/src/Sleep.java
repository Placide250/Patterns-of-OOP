
public class Sleep extends FeatureDecorator {

    public Sleep(Notification notification) {
        super(notification);
    }

    public String getMessage() {
        return notification.getMessage() +
                "\n\n   ADVANCED SLEEP TRACKER!" +
                "\n   • Track sleep stages (REM, Core, Deep)" +
                "\n   • Sleep duration and quality analysis" +
                "\n   • Personalized sleep recommendations" +
                "\n   • Wake up feeling refreshed!";
    }
    public void send() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println(" NOTIFICATION TO: " + getCustomerName());
        System.out.println("=".repeat(70));
        System.out.println(getMessage());
        System.out.println("=".repeat(70));
    }
}
