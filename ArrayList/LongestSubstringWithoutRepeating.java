package ArrayList;

public class LongestSubstringWithoutRepeating {
    public static void main(String[] args){
        String str = "abcabcbb";
        int n = str.length();
        int freq[] = new int[26];

        for(int i=0; i<n; i++){
            char ch = str.charAt(i);
            freq[ch - 'a']++;
        }
         
       

        // int max =0;
        // for(int i=0; i<26; i++){
        //     if(freq[i] > max){
        //         max = freq[i];
        //     }
        // }
        // System.out.println("Longest Substring Without Repeating Characters: " + max);
    }
}
