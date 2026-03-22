//question 1-  push data at the bottom of the element question ask in amazon
// question 2- reverse a string using the stack question ask in microsoft adobe etc

package Stack;

import java.util.*;

public class question1 {
    public static void pushbottom(Stack<Integer> s, int data) {
        if (s.isEmpty()) {
            s.push(data);
            return;
        }

        int top = s.pop();
        pushbottom(s, 4);
        s.push(top);
    }
    
//    question2
    public static String reversestring(String str) {
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while (idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
        }

        StringBuilder result = new StringBuilder(" ");
        while (!s.isEmpty()) {
            char curr = s.pop();
            result.append(curr);
        }
        return result.toString();
    }

    

    public static void main(String[] args) {
        // for question 1
        // Stack<Integer> s = new Stack<>();
        // s.push(1);
        // s.push(2);
        // s.push(3);
        // pushbottom(s, 4);
        // while(!s.isEmpty()){
        // System.out.println(s.pop());
        // }

        // for question2
        String str = "amit";
        String result = reversestring(str);
        System.out.println(result);

       
    }
}
