import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExample {
    public static void reverselist(ArrayList<Integer> list) {
        int i = 0, j = list.size() - 1;

        while (i < j) {
            Integer temp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, temp);
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0);
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println("Original list: " + list);

        Collections.reverse(list);

        // reverselist(list); 
        System.out.println("Reversed list: " + list);

        Collections.sort(list);
        System.out.println("Ass" + list);

        Collections.sort(list, Collections.reverseOrder());
        System.out.println("desc" + list);


        ArrayList<String> l1 = new ArrayList<>();

        l1.add("Welcome");
        l1.add("To");
        l1.add("physics");
        l1.add("wallah");

        Collections.sort(l1);
        System.out.println(l1);
    }
}
