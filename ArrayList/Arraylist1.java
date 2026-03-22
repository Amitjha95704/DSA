package ArrayList;
// import java.util.ArrayList;
import java.util.*;

public class Arraylist1 {


    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        // add operation

        list.add(2);
        list.add(5);
        list.add(9);
        list.add(6);
        list.add(8);

        System.out.println(list);

        // get operation

        int element = list.get(2);
        System.out.println(element);

        // delete
// 
        list.remove(2);
        System.out.println(list);

        // set
        list.set(2, 10);
        System.out.println(list);

        // contains

        System.out.println(list.contains(3));
        System.out.println(list.contains(11));
 
        // for reverse list
        for(int i=list.size()-1; i>=0; i--){
            System.out.print(list.get(i) + " ");
        }

        // for max number in list

        int max = Integer.MIN_VALUE;
        for(int i=0; i<list.size()-1; i++){
            if(max < list.get(i)){
                max = list.get(i);
            }
            max = Math.max(max, list.get(i));
        }

System.out.println("max element : " + max);


// for minimum number in arraylist
        

int min = Integer.MAX_VALUE;
        for(int i=0; i<list.size()-1; i++){
            if(min > list.get(i)){
                min = list.get(i);
            }
        }

System.out.println("min element : " + min);
    }
}



