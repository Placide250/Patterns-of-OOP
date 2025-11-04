
public class ObserverPattern {

    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   APPLE WATCH NOTIFICATION SYSTEM ");
        System.out.println("   Observer Pattern Demonstration");
        System.out.println("=".repeat(60));

        System.out.println("\nObserver Pattern: When Apple announces a new watch,");
        System.out.println("all subscribers are automatically notified!\n");


        AppleStore appleStore = new AppleStore();


        EmailSubscriber john = new EmailSubscriber("john@email.com");
        EmailSubscriber sarah = new EmailSubscriber("sarah@email.com");
        SMSSubscriber mike = new SMSSubscriber("+1-555-0101");
        PushNotificationSubscriber lisa = new PushNotificationSubscriber("lisa_tech");
        PushNotificationSubscriber Sabrina = new PushNotificationSubscriber("Life's good");

        System.out.println("--- Registering Subscribers ---\n");
        appleStore.registerObserver(john);
        appleStore.registerObserver(sarah);
        appleStore.registerObserver(mike);
        appleStore.registerObserver(lisa);
        appleStore.registerObserver(Sabrina);
        appleStore.removeObserver(Sabrina);


        appleStore.announceNewWatch("Apple Watch Series 10", "September 20, 2024", 399.00);

        System.out.println("\n" + "-".repeat(60));


        appleStore.announceNewWatch("Apple Watch Ultra 3", "October 15, 2024", 799.00);


        System.out.println("\n" + "-".repeat(60));
        System.out.println("\n--- Lisa unsubscribed from notifications ---\n");
        appleStore.removeObserver(lisa);


        appleStore.announceNewWatch("Apple Watch SE (3rd Gen)", "November 5, 2024", 249.00);


        System.out.println("\n" + "-".repeat(60));
        System.out.println("\n--- New subscriber joins! ---\n");
        SMSSubscriber alex = new SMSSubscriber("+1-555-0202");
        appleStore.registerObserver(alex);


        appleStore.announceNewWatch("Apple Watch Series 11", "March 15, 2025", 429.00);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("Observer Pattern Complete!");
        System.out.println("All registered observers were notified automatically!");
        System.out.println("=".repeat(60) + "\n");
    }
}
