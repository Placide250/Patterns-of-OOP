
public class Cellular extends FeatureDecorator {

    public Cellular(Notification notification) {
        super(notification);
    }

    public String getMessage() {
        return notification.getMessage() +
                "\n\n CELLULAR CONNECTIVITY!" +
                "\n   • Stay connected without your iPhone" +
                "\n   • Make calls and send texts from your wrist" +
                "\n   • Stream music on the go" +
                "\n   • LTE connectivity anywhere";
    }
    public void send() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println(" NOTIFICATION TO: " + getCustomerName());
        System.out.println("=".repeat(70));
        System.out.println(getMessage());
        System.out.println("=".repeat(70));
    }
}
