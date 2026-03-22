// import java.util.Scanner;

// public class transpose {

//     public static void printMatrix(int[][] matrix) {
//         for(int i=0; i<matrix.length; i++){  
//             for(int j=0; j<matrix[i].length; j++ ){
//                 System.out.println(matrix[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }


//     public static int[][] findTranspose(int[][] matrix , int r , int c) {
//         int[][] ans = new int[c][r];
        
//         for(int i=0; i<c; i++){
//             for(int j=0; j<r; j++){
//                 ans[i][j] = matrix[j][i];
//             }
//         }
//         return ans;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("int number of rows and coloumn matrix");
//         int r = sc.nextInt();
//         int c = sc.nextInt();
//         int matrix[][] = new int[r][c];
//         int totalElements = r * c;
//         System.out.println("Enter" + totalElements + "values");

//         for(int i=0; i<r; i++){
//             for(int j=0; j<c; j++){
//                 matrix[i][j] = sc.nextInt();
//             }
//         }

//         System.out.println("input matrix");
//         printMatrix(matrix);

//         System.out.println("Transpose of matrix");
//         int[][] ans = findTranspose(matrix , r ,c); 
//         printMatrix(ans);
//     }
    
// }


import java.util.Scanner;

public class Tanspose {

    // Method to print the matrix
    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Method to find the transpose of the matrix
    public static int[][] findTranspose(int[][] matrix, int r, int c) {
        int[][] ans = new int[c][r];
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) {
                ans[i][j] = matrix[j][i];
            }
        }
        return ans;
    }


    public static void transposeInplace(int[][] matrix, int r, int c) {
        for(int i=0; i<r; i++){
            for(int j=i; j<c; j++){

                // swap
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;

            }
        }
        
       
        
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows and columns of the matrix:");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] matrix = new int[r][c];
        int totalElements = r * c;
        
        System.out.println("Enter " + totalElements + " values:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Input matrix:");
        printMatrix(matrix);

        System.out.println("Transpose of matrix:");
        // int[][] ans = findTranspose(matrix, r, c);
        // printMatrix(ans);
        // transposeInplace(matrix, r, c);
        // printMatrix(matrix);
        
        sc.close(); // Close the scanner
    }
}