
public abstract class FeatureDecorator implements Notification {
    protected Notification notification;

    public FeatureDecorator(Notification notification) {
        this.notification = notification;
    }

    public String getCustomerName() {
        return notification.getCustomerName();
    }

    public String getMessage() {
        return notification.getMessage();
    }

    public void send() {
        notification.send();
    }
}
