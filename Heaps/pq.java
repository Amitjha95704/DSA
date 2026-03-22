package Heaps;

// import java.util.Comparator;
import java.util.PriorityQueue;

// priority queue
public class pq {

    public static class Students implements Comparable<Students>{
        String name;
        int rank;

        public Students(String name, int rank){
            this.name = name;
            this.rank = rank;
        }

        @Override

        public int compareTo(Students s2){
            return this.rank - s2.rank;
        }
        // @Override
        // public String toString() {
        //     return "Student{name='" + name + "', rank=" + rank + "}";
        // }

        
    }
    public static void main(String[] args) {
        PriorityQueue<Students> pq = new PriorityQueue<>();
        // pq.add(3);  // o(logn)
        // pq.add(2);
        // pq.add(1);
        // pq.add(4);

        // while(!pq.isEmpty()){
        //     System.out.println(pq.peek());  // o(n)
        //     pq.remove();
        // }

        // for object priority

        pq.add(new Students("A", 4));
        pq.add(new Students("B", 5));
        pq.add(new Students("C", 2));
        pq.add(new Students("D", 1));

        while(!pq.isEmpty()){
                System.out.println(pq.peek().name + " -> " + pq.peek().rank);  // o(n)
                pq.remove();
            }


    }
}

// we use Comparator.reverseOrder() for print in reverse order