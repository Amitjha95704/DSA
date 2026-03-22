package Backtracking;

// Given a string containing digits from 2-9 inclusive, print all possible letter combinations that
// the number could represent. You can print the answer in any order.
// A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1
// does not map to any letters.

public class keypadcombi {
    final static char[][] L = {
        {},              // 0 doesn't map to any letters
        {},              // 1 doesn't map to any letters
        {'a','b','c'},   // 2 -> "abc"
        {'d','e','f'},   // 3 -> "def"
        {'g','h','i'},   // 4 -> "ghi"
        {'j','k','l'},   // 5 -> "jkl"
        {'m','n','o'},   // 6 -> "mno"
        {'p','q','r','s'},// 7 -> "pqrs"
        {'t','u','v'},   // 8 -> "tuv"
        {'w','x','y','z'} // 9 -> "wxyz"
    };

    public static void letterCombinations(String D) {
        int len = D.length();  // Get the length of the input digit string.
        
        // If the string is empty, just print an empty line and return.
        if (len == 0) {
            System.out.println("");
            return;
        }
        
        // Start the recursive BFS process from position 0 with an empty StringBuilder.
        bfs(0, len, new StringBuilder(), D);
    }

    public static void bfs(int pos, int len, StringBuilder sb, String D) {
        // Base case: 
        // print the combination we've built so far.
        if (pos == len) {
            System.out.print(sb.toString() + " "); 
            return;
        }
       
            // Get the letters corresponding to the digit at position `pos` in the string `D`.
            char[] letters = L[Character.getNumericValue(D.charAt(pos))];
            
            // Loop over all the possible letters for this digit.
            for (int i = 0; i < letters.length; i++) {
                // Create a new StringBuilder by appending the current letter to the existing combination.
                bfs(pos + 1, len, new StringBuilder(sb).append(letters[i]), D);
            }
        }
    


    public static void main(String[] args) {
        letterCombinations("23");
    }

}
