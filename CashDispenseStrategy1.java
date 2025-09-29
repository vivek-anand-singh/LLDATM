import java.util.HashMap;

public class CashDispenseStrategy1 implements ICashDispenseStrategy {
    @Override
    public void dispenseCash(HashMap<Integer, Integer> denominations, int amount) {
        // Implementation for dispensing cash using Strategy 1
        System.out.println("Dispensing " + amount + " using CashDispenseStrategy1");
    }
}
