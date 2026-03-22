// deque - double ended queue

package Quees;
import java.util.*;

public class deque {
public static void main(String[] args) {
    Deque<Integer> deque = new LinkedList<>();
    deque.addFirst(1);
    deque.addFirst(2);
    deque.addLast(5);
    deque.addLast(6);
    System.out.println(deque);
    deque.removeFirst();
    deque.removeLast();
    deque.addLast(3);
    deque.addLast(4);
    System.out.println(deque);
    System.out.println("first el "+ deque.getFirst());
    System.out.println("last el " + deque.getLast());
    
}    
}
