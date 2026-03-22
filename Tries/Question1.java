package Tries;

public class Question1 {
    public static class Node {
        Node children[] = new Node[26];
        boolean eow = false;
        int freq;

        Node() {
            for (int i = 0; i < children.length; i++) {
                children[i] = null;
            }
            freq = 1;
        }
    }

    public static Node root = new Node(); 

    public static void insert(String word) {
        Node curr = root;
        for (int level = 0; level < word.length(); level++) {
            int idx = word.charAt(level) - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            } else {
                curr.children[idx].freq++;
            }
            curr = curr.children[idx];
        }

        curr.eow = true;
    }

     // Find and return the unique prefix for a given word
     public static String findUniquePrefix(String word) {
        Node curr = root;
        StringBuilder prefix = new StringBuilder();

        for (int level = 0; level < word.length(); level++) {
            int idx = word.charAt(level) - 'a';
            prefix.append(word.charAt(level));

            // If frequency becomes 1, this is the unique prefix
            if (curr.children[idx].freq == 1) {
                return prefix.toString();
            }
            curr = curr.children[idx];
        }

        return prefix.toString(); // In case the word itself is the unique prefix
    }


    public static void main(String[] args) {
        String arr[] = {"zebra","dog","duck","dove"};
        for(int i=0; i<arr.length; i++){
            insert(arr[i]);
        }

        // Print unique prefixes for all words
        System.out.println("Unique prefixes are:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + ": " + findUniquePrefix(arr[i]));
        }
    }
}
