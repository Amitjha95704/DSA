import java.util.Scanner;

// public class Pascaltriangle {
//     public static void PascalT(int[][] matrix) {
//         for(int i=0; i<matrix.length; i++){
//             for(int j=0; j<matrix[i].length; j++){
//                 System.out.println(matrix[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }

//     public static int[][] pascal(int n){
//         int[][] ans = new int[n][]; 

//         for(int i=0; i<n; i++){
//             // ith row has i+1 coloumns
//              ans[i] = new int[i+1];
//             //  ist and last elements are 1
//             ans[i][0] = ans[i][i] = 1;

//             for(int j=0; j<n; j++){
//                 ans[i][j] = ans[i-1][j] + ans[i-1][j-1];
//             }

//         }
//         return ans;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter n");
//         int n = sc.nextInt();
//         int[][] ans= pascal(n);
        
//     }
// }


public class Pascaltriangle {
    public static void PascalT(int[][] matrix) {
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[][] pascal(int n){
        int[][] ans = new int[n][]; 
 
        for(int i = 0; i < n; i++){
            // ith row has i+1 columns
            ans[i] = new int[i + 1];
            // first and last elements are 1
            ans[i][0] = ans[i][i] = 1;

            for(int j = 1; j < i; j++){
                ans[i][j] = ans[i - 1][j - 1] + ans[i - 1][j];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");
        int n = sc.nextInt();
        int[][] ans = pascal(n);
        PascalT(ans);
        sc.close();
    }
}