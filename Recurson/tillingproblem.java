package Recurson;

public class tillingproblem {
    public static int tillingProblem1(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        int verticallines = tillingProblem1(n-1);
        int horizontallines = tillingProblem1(n-2);

        int totalways = verticallines + horizontallines;
        return totalways;


    }
    public static void main(String[] args) {
        System.out.println(tillingProblem1(4));
    }
}
