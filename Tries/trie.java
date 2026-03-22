// package Tries;


// public class trie {
//     public static class Node{
//         Node children[] = new Node[26];
//         boolean eow = false;

//         Node(){
//             for(int i=0; i<26; i++){
//                  children[i] = null;
//             }
//         }
//     }
//         public static Node root = new Node();

//         public static void insert(String word){
//             Node curr = root;
//             for(int level=0; level<word.length(); level++){
//                 int idx = word.charAt(level) - 'a';

//                 if(curr.children[idx] == null){
//                     curr.children[idx] = new Node();
//                 }
//             }

//             curr.eow = true;
//         }


//         public static boolean Search(String key){
//             Node curr = root;
//             for(int level=0; level<key.length(); level++){
//                 int idx = key.charAt(level) - 'a';

//                 if(curr.children[idx] == null){
//                     return false;
//                 }
//             }

//             return curr.eow == true;
//         }

//         public static boolean workBreak(String key){
//             if(key.length() == 0){
//                 return true;
//             }

//             for(int i=1; i<=key.length(); i++){
//                 if(Search(key.substring(0,i)) && workBreak(key.substring(i))){
//                     return true;
//                 }
//             }
//             return false;
//         }

//         public static void main(String[] args) {
//             // String word[] = {"the","a","there","their", "any","thee"};

//             // for(int i=0; i<word.length; i++){
//             //     insert(word[i]);
//             // }

//             // System.out.println(Search("thee"));
//             // System.out.println(Search("thor"));
 
            
//             String arr[] = {"i","like","sam","samsung","mobile","ice"};

//             for(int i=0; i<arr.length; i++){
//                 insert(arr[i]);
//             }

//             String key = "ilikesung";

//             System.out.println(workBreak(key));
//     }
// }


package Tries;

public class trie {
    public static class Node {
        Node children[] = new Node[26];
        boolean eow = false;

        Node() {
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
        }
    }

    public static Node root = new Node();

    public static void insert(String word) {
        Node curr = root;
        for (int level = 0; level < word.length(); level++) {
            int idx = word.charAt(level) - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx]; // Move to the next node
        }

        curr.eow = true; // Mark the end of the word
    }

    public static boolean Search(String key) {
        Node curr = root;
        for (int level = 0; level < key.length(); level++) {
            int idx = key.charAt(level) - 'a';

            if (curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx]; // Move to the next node
        }

        return curr.eow; // Return true if it's the end of a valid word
    }

    public static boolean wordBreak(String key) {
        if (key.length() == 0) {
            return true;
        }

        for (int i = 1; i <= key.length(); i++) { // Note: loop range is <= key.length()
            if (Search(key.substring(0, i)) && wordBreak(key.substring(i))) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String arr[] = {"i", "like", "sam", "samsung", "mobile", "ice"};

        for (int i = 0; i < arr.length; i++) {
            insert(arr[i]);
        }

        String key = "ilikesamsung";

        System.out.println(wordBreak(key)); // Output: true
    }
}
