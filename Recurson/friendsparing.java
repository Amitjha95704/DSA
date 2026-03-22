package Recurson;

public class friendsparing {
    public static int friendPairing(int n){
        if(n == 1 || n == 2 ){
            return n;
        }
     
        // single
        int fp = friendPairing(n-1);

        // pair
        int fp1 = friendPairing(n-2);
        int pairways = (n-1)  * fp1;
        //  totalways
        int totalways = fp + pairways;

        return totalways;
    }
    public static void main(String[] args) {
       System.out.println(friendPairing(3));
    }
}
