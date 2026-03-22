// package Heaps;
// // insert into a heap

// import java.util.ArrayList;

// public class question1 {
//     public static class heap{

//     ArrayList<Integer> arr = new ArrayList<>();

//     public void add(int data){
//         // add at last idx
//         arr.add(data);

//         int x = arr.size()-1; // x is a child idx
//         int par = (arr.size() - 2)/ 2;

//         while(arr.get(x) < arr.get(par)){
//             // swap

//             int temp = arr.get(x);
//             arr.set(x, arr.get(par));
//             arr.set(par, temp);
//         }
        
//     }

//     public int peek(){
//         return arr.get(0);
//     }

//     private void heapify(int i){
//         int left = 2*i +1;
//         int right = 2*i+2;
//         int minIdx = i;

//         if(left < arr.size() && arr.get(minIdx) > arr.get(left)){
//             minIdx = left;
//         }

//         if(right < arr.size() && arr.get(minIdx) > arr.get(right)){
//             minIdx = right;
//         }

//         if(minIdx != i){
//             // swap
//             int temp = arr.get(i);
//             arr.set(i, arr.get(minIdx));
//             arr.set(minIdx, temp);

//             heapify(minIdx);
//         }
//     }

//     public int remove(){
//         int data = arr.get(0);

//         // step - 1 swap first and last
//         int temp = arr.get(0);
//         arr.set(0, arr.size()-1);
//         arr.set(arr.size()-1, temp);

//         // step -2 remove last
//         arr.remove(arr.size()-1);

//         // step -3 heapify
//         heapify(0);
//         return data;

//     }
//     public boolean isEmpty(){
//         return arr.size() == 0;
//     }

//     }
//     public static void main(String[] args) {
//     heap h = new heap();
//    h.add(3);
//    h.add(4);
//    h.add(1);
//    h.add(5);

//    while(!h.isEmpty()){
//     System.out.println(h.peek());
//     h.remove();
//    }

//     }
// }


package Heaps;

import java.util.ArrayList;

public class question1 {
    public static class Heap {
        ArrayList<Integer> arr = new ArrayList<>();

        // Add a new element to the heap
        public void add(int data) {
            // Add the element at the last index
            arr.add(data);

            int x = arr.size() - 1; // Child index
            int par = (x - 1) / 2;  // Parent index

            // Bubble up the element to maintain heap property
            while (x > 0 && arr.get(x) < arr.get(par)) {
                // Swap child and parent
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                // Update indices
                x = par;
                par = (x - 1) / 2;
            }
        }

        // Peek the minimum element
        public int peek() {
            if (arr.isEmpty()) {
                throw new IllegalStateException("Heap is empty");
            }
            return arr.get(0);
        }

        // Heapify the subtree rooted at index i
        private void heapify(int i) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int minIdx = i;

            // Check if left child is smaller
            if (left < arr.size() && arr.get(left) < arr.get(minIdx)) {
                minIdx = left;
            }

            // Check if right child is smaller
            if (right < arr.size() && arr.get(right) < arr.get(minIdx)) {
                minIdx = right;
            }

            // If the smallest is not the current node, swap and recurse
            if (minIdx != i) {
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);

                // Recursively heapify the affected subtree
                heapify(minIdx);
            }
        }

        // Remove and return the minimum element
        public int remove() {
            if (arr.isEmpty()) {
                throw new IllegalStateException("Heap is empty");
            }

            int data = arr.get(0); // The minimum element

            // Step 1: Swap first and last element
            int lastIdx = arr.size() - 1;
            arr.set(0, arr.get(lastIdx));
            arr.remove(lastIdx); // Remove the last element

            // Step 2: Heapify from the root
            if (!arr.isEmpty()) {
                heapify(0);
            }

            return data;
        }

        // Check if the heap is empty
        public boolean isEmpty() {
            return arr.isEmpty();
        }
    }

    public static void main(String[] args) {
        Heap h = new Heap();
        h.add(3);
        h.add(4);
        h.add(1);
        h.add(5);

        while (!h.isEmpty()) {
            System.out.println(h.peek());
            h.remove();
        }
    }
}
