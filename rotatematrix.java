import java.util.Scanner;

public class rotatematrix {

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


    public static void reverseArray(int[] arr){
        int i=0, j = arr.length -1; 

        while(i < j){
           int  temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void rotateMatrix(int[][] matrix, int n){
        // transpose
        transposeInplace(matrix, n, n);

        // reverse of an array
        for(int i=0; i<n; i++){

            reverseArray(matrix[i]);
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

        rotateMatrix(matrix, r);

        // System.out.println("Transpose of matrix:");
        // int[][] ans = findTranspose(matrix, r, c);
        // printMatrix(ans);
        

        System.out.println("Rotation of matrix");
        printMatrix(matrix);
    }
}
