package String;

import java.util.*;

public class AllNonRepeat {
    public static final int Max_Char = 26;
    
    public List<Character> allNonRepeatC(String s){
        List<Character> result = new ArrayList<>();

        if(s == null || s.isEmpty()){
            return result;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0)+1);
        }

        for(char c : s.toCharArray()){
            if(map.get(c) == 1){
                result.add(c);
            }
        }
        return result;


    }
    public static void main(String[] args) {
        AllNonRepeat allNonRepeat = new AllNonRepeat();
        String s = "geeksforgeeksl";
        System.out.println(allNonRepeat.allNonRepeatC(s)); // Output: [l]
    }

}
