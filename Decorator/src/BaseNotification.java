
public class BaseNotification implements Notification {
    private final String customerName;

    public BaseNotification(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getMessage() {
        return "Dear " + customerName + ",\n\nThe new Apple Watch Series 12 is here!";
    }

   public void send() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println(" NOTIFICATION TO: " + customerName);
        System.out.println("=".repeat(70));
        System.out.println(getMessage());
        System.out.println("=".repeat(70));
    }
}
