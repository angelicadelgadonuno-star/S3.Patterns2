package patronObserver;

import java.util.ArrayList;
import java.util.List;

public class StockAgent {

    private final List<Observer> observers = new ArrayList<>();
    private double stockValue;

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
        this.stockValue = newValue;
        notifyObservers("Stock Market went UP to " + newValue);
    }

    public void stockMarketDown(double newValue){
        this.stockValue = newValue;
        notifyObservers("Stock Market went DOWN to " + newValue);
    }

    public double getStockValue(){
        return this.stockValue;
    }
}
