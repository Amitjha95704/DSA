// first non repeating letter in stream charecter question asking in flipkart

package Quees;
import java.util.*;

public class question3 {
    public static void printNonReapiting(String str){
        int freq[] = new int[26];
        Queue<Character> q = new LinkedList<>();

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            q.add(ch);
            freq[ch -'a']++;

            while(!q.isEmpty() && freq[q.peek()-'a'] > 1){
                q.remove();
            }

            if(q.isEmpty()){
                System.out.println(-1 +" ");
            } else {
                System.out.println(q.peek() +" ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        String str = "aabccxb";
        printNonReapiting(str);
    }
}
