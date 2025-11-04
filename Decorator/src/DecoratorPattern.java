
public class DecoratorPattern {

    public static void main(String[] args) {


        // Sarah - Sleep Tracker only
        System.out.println("\n Customer 1: Sarah (Wants better sleep)");
        Notification sarah = new BaseNotification("Sarah");
        sarah = new Sleep(sarah);
        sarah.send();

        // Michael - Water-Resistant only
        System.out.println("\n\n Customer 2: Michael (Swimmer)");
        Notification michael = new BaseNotification("Michael");
        michael = new WaterResistant(michael);
        michael.send();

        // Emma - GPS only
        System.out.println("\n\n Customer 3: Emma (Outdoor adventurer)");
        Notification emma = new BaseNotification("Emma");
        emma = new GPS(emma);
        emma.send();

        // Lisa - Cellular only
        System.out.println("\n\n Customer 4: Lisa (Always on the move)");
        Notification lisa = new BaseNotification("Lisa");
        lisa = new Cellular(lisa);
        lisa.send();

       // Alex - Multiple features: Water-Resistant + GPS
        System.out.println("\n\n Customer 5: Alex (Triathlete)");
        Notification alex = new BaseNotification("Alex");
        alex = new WaterResistant(alex);
        alex = new GPS(alex);
        alex.send();

        // Grace - Multiple features: Sleep + Cellular
        System.out.println("\n\n Customer 6: Grace (Busy professional)");
        Notification grace = new BaseNotification("Grace");
        grace = new Sleep(grace);
        grace = new Cellular(grace);
        grace.send();

        // David - All features
        System.out.println("\n\n Customer 7: David (Premium user)");
        Notification david = new BaseNotification("David");
        david = new WaterResistant(david);
        david = new Sleep(david);
        david = new GPS(david);
        david = new Cellular(david);
        david.send();

    }
}
