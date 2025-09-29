import java.util.HashMap;

public class Dispenser {
    private HashMap<Integer, Integer> denominations = new HashMap<>();
    private ICashDispenseStrategy cashDispenseStrategy;

    public Dispenser(ICashDispenseStrategy cashDispenseStrategy) {
        this.cashDispenseStrategy = cashDispenseStrategy;
    }

    public void dispenseCash(int amount) {
        cashDispenseStrategy.dispenseCash(denominations, amount);
    }   
}
 