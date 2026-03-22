package HashMap;
import java.util.*;

public class linkedhashmap {
    public static void main(String[] args) {
        
    
    LinkedHashMap<String, Integer>lhm = new LinkedHashMap<>();
    lhm.put("India", 100);
    lhm.put("Usa", 50);  
    lhm.put("china", 150);


    HashMap<String,Integer> hm = new HashMap<>();
    hm.put("India", 100);
    hm.put("Usa", 50);
    hm.put("china", 150);

    TreeMap<String, Integer> tm = new TreeMap<>();
    tm.put("India", 100);
    tm.put("Usa", 50);
    tm.put("China", 150);


    System.out.println(lhm);
    System.out.println(hm);
    System.out.println(tm);
}
}
