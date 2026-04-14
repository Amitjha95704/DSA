package String;

import java.util.*;

public class NoOfOccurence {
    // public static void countOcuurence(int[] arr){
 
    //     Map<Integer, Integer> map = new HashMap<>();

    //     for(int num : arr){
    //         map.put(num, map.getOrDefault(num,0)+1);
    //     }

    //       for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
    //         System.out.println("Element: " + entry.getKey() +
    //                            " -> Count: " + entry.getValue());
    //     }


    // }
    // public static void main(String[] args) {
    //     int[] arr = {1, 2, 3, 2, 1, 3, 1};
    //     countOcuurence(arr);
    // }

     public static Map<Integer, Integer> countOccurrence(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        return map;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 1, 4, 2};
        Map<Integer, Integer> result = countOccurrence(arr);

        System.out.println(result);
    }
}
