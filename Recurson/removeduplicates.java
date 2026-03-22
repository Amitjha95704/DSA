package Recurson;

public class removeduplicates {
    public static void removeDupliCates(String str,int idx, StringBuilder newStr, boolean map[]) {
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(idx);
        if(map[currChar - 'a'] == true){
            //  duplicate
            removeDupliCates(str, idx+1, newStr, map);
        } else {
            map[currChar - 'a'] = true;
            removeDupliCates(str, idx+1, newStr.append(currChar), map);
        }
    }
    public static void main(String[] args) {
        String str = "apnacollege";
        removeDupliCates(str, 0, new StringBuilder(""), new boolean[26]);
    }
}
