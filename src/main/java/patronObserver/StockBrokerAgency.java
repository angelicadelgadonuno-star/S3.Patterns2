package patronObserver;

public class StockBrokerAgency implements Observer{

    private final String name;

    public StockBrokerAgency(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + "received notification: " + message);
    }

    public String getName() {
        return name;
    }
}
