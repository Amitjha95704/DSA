package Recurson;

public class naturalsum {
    public static int calFactorial(int n){
        if(n==1){
            return 1;
        }
        int fac1 = calFactorial(n-1);
        int fn = n + fac1;
        return fn;


    }
    public static void main(String[] args) {
        int n = 10;
        System.out.println(calFactorial(n));

    }
    
}
