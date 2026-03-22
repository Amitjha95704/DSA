package Tries;

public class startswithEnd {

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

    // public static boolean Search(String key) {
    //     Node curr = root;
    //     for (int level = 0; level < key.length(); level++) {
    //         int idx = key.charAt(level) - 'a';

    //         if (curr.children[idx] == null) {
    //             return false;
    //         }
    //         curr = curr.children[idx]; // Move to the next node
    //     }

    //     return curr.eow; // Return true if it's the end of a valid word
    // }

    public static boolean StartwithEnd(String prefix){
        Node curr = root;

        for (int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }

   
    public static void main(String[] args) {
        String words[] = {"apple", "app", "mango", "man", "woman"};
        String prefix1 = "app";
        String prefix2 = "moon";
       

        // Insert words into the Trie
        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }

        // Check if prefixes exist
        System.out.println(StartwithEnd(prefix1)); // Expected: true
        System.out.println(StartwithEnd(prefix2)); // Expected: false
        
    }
}
