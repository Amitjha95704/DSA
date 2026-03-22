// public class stringq1 {
//     public static String toUpperCase(String str){
//         StringBuilder sb = new StringBuilder("");

//         char ch = Character.toUpperCase(str.charAt(0));
//         sb.append(ch);

//         for(int i=0; i<=str.length(); i++){
//             if(str.charAt(i) == ' ' && i<str.length()-1){
//                 sb.append(str.charAt(i));
//                 i++;
//                 sb.append(Character.toUpperCase(str.charAt(i)));

//             }else{
//                 sb.append(str.charAt(i));
//             }
//         }
//         return sb.toString();
//     }
//     public static void main(String[] args) {
//         String str = "hi i am amit";
//         System.out.println(toUpperCase(str));

//     }
// }


public class stringq1 {
    public static String toUpperCase(String str) {
        StringBuilder sb = new StringBuilder();

        // Upper case the first character
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        // Iterate through the rest of the string
        for (int i = 1; i < str.length(); i++) {
            // If the current character is a space and the next character exists, capitalize the next character
            if (str.charAt(i) == ' ' && i < str.length() - 1) {
                sb.append(' ');
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "hi i am amit";
        System.out.println(toUpperCase(str));
    }
}
