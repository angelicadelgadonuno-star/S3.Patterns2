package patronObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StockAgent {

    private final List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public void stockMarketUp(double newValue){
        notifyObservers("Stock market went UP to " + String.format(Locale.US,"%.2f", newValue));
    }

    public void stockMarketDown(double newValue){
        notifyObservers("Stock market went DOWN to " + String.format(Locale.US,"%.2f", newValue));
    }

}
