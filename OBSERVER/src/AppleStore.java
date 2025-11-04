import java.util.ArrayList;
import java.util.List;
public class AppleStore implements Subject {
    private final List<Observer> observers;
    private String watchModel;
    private String releaseDate;
    private double price;

    public AppleStore() {
        this.observers = new ArrayList<>();
    }

    public void registerObserver(Observer observer) {
        observers.add(observer);
        System.out.println("✓ Registered: " + observer.getClass().getSimpleName());
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
        System.out.println("✗ Removed: " + observer.getClass().getSimpleName());
    }

    public void notifyObservers() {
        System.out.println("\n Notifying all subscribers...\n");
        for (Observer observer : observers) {
            observer.update(watchModel, releaseDate, price);
        }
    }

   
    public void announceNewWatch(String watchModel, String releaseDate, double price) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(" APPLE STORE: New Watch Release Announcement! ");
        System.out.println("=".repeat(60));
        this.watchModel = watchModel;
        this.releaseDate = releaseDate;
        this.price = price;
        notifyObservers();
    }
}

