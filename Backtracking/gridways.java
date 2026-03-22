package Backtracking;

public class gridways {
    public static int findgridways(int i, int j, int m, int n){
        if(i==n-1 && j==m-1){
            return 1;
        } else if(i == n || j == n){
            return 0;

        }

        int w1 = findgridways(i+1, j, m, n);
        int w2 = findgridways(i, j+1, m, n);
        return w1 + w2;
    }
    public static void main(String[] args) {
        int m =3, n=3;
        System.out.println(findgridways(0, 0, m, n));
    }
}
