// import java.util.ArrayList;
// public class stack {
//     static class stackb {
//     static ArrayList<Integer> list = new ArrayList<>();
        
    
//     public static boolean isEmpty(){
//             return list.size() == 0;
//         }
//         public static void push(int Data){
//             list.add(Data);
//         }
//         public static int pop(){
//             int top = list.get(list.size() -1);
//             list.remove(list.size() -1);
//             return top;
//         }
//         public static int peek(){
//             return list.get(list.size() -1);
//         }
//     }

//         public static void main(String[] args) {
//             stack s = new stack();
//             s.push(1);
//             s.push(2);
//             s.push(3);

//             while(!s.isEmpty()){
//                 System.out.println(s.peek());
//                 s.pop();
//             }
            
//         }
//     }




import java.util.ArrayList;

public class stack {
    static class stackb {
        static ArrayList<Integer> list = new ArrayList<>();
        
        public static boolean isEmpty() {
            return list.size() == 0;
        }
        
        public static void push(int data) {
            list.add(data);
        }
        
        public static int pop() {
            if (isEmpty()) {
                throw new IllegalStateException("Stack is empty");
            }
            int top = list.get(list.size() - 1);
            list.remove(list.size() - 1);
            return top;
        }
        
        public static int peek() {
            if (isEmpty()) {
                throw new IllegalStateException("Stack is empty");
            }
            return list.get(list.size() - 1);
        }
    }

    public static void main(String[] args) {
        // Use stackb class to push and pop elements
        stackb.push(1);
        stackb.push(2);
        stackb.push(3);

        while (!stackb.isEmpty()) {
            System.out.println(stackb.peek());
            stackb.pop();
        }
    }
}