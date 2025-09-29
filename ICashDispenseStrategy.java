import java.util.HashMap;

public interface ICashDispenseStrategy {
    void dispenseCash(HashMap<Integer,Integer> denominations, int amount);
} 
