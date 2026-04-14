package String;

public class NonRepeat {
    public static final int Max_Char = 26;
    public static char firstNonRepeat(String s){
        int [] count = new int[Max_Char];

        for(char c : s.toCharArray()){
            count[c - 'a']++;
        }

        for(char c : s.toCharArray()){
            if(count[c - 'a'] == 1){
                return c;
            }
        }
        return '$';
    }
    public static void main(String[] args) {
        String s = "geeksforgeeks";
        System.out.println(firstNonRepeat(s));
    }
}
