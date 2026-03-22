import java.util.Scanner;

public class spiralmatrix {

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }




// public static void printSpiral(int[][] matrix, int r, int c) {
    
//     int topRow = 0, bottomRow = r - 1, leftCol = 0, rightCol = c - 1;
//     int totalElements = 0;

//     // // for generating new matrix 

//     // public static int[][] generateSpiral(int n){
    
//     // }

//     while (totalElements < r * c) {
//         // topRow - leftCol to rightCol
//         for (int j = leftCol; j <= rightCol && totalElements < r * c; j++) {
//             System.out.println(matrix[topRow][j] + " ");
//             totalElements++;
//         }
//         topRow++;

//         // rightCol - topRow to bottomRow
//         for (int i = topRow; i <= bottomRow && totalElements < r * c; i++) {
//             System.out.println(matrix[i][rightCol] + " ");
//             totalElements++;
//         }
//         rightCol--;

//         // bottomRow - rightCol to leftCol
//         for (int j = rightCol; j >= leftCol && totalElements < r * c; j--) {
//             System.out.println(matrix[bottomRow][j] + " ");
//             totalElements++;
//         }
//         bottomRow--;

//         // leftCol - bottomRow to topRow
//         for (int i = bottomRow; i >= topRow && totalElements < r * c; i--) {
//             System.out.println(matrix[i][leftCol] + " ");
//             totalElements++;
//         }
//         leftCol++;
//     }
//     System.out.println();
// }

// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter number of rows and columns of the matrix:");
//     int r = sc.nextInt();
//     int c = sc.nextInt();
//     int[][] matrix = new int[r][c];
//     int totalElements = r * c;

//     System.out.println("Enter " + totalElements + " values:");
//     for (int i = 0; i < r; i++) {
//         for (int j = 0; j < c; j++) {
//             matrix[i][j] = sc.nextInt();
//         }
//     }

//     System.out.println("Input matrix:");
//     printMatrix(matrix);

//     System.out.println("Spiral order of the matrix:");
//     printSpiral(matrix, r, c);
// }
// }




// forgenerating spiral matrix

public static int[][] generateSpiral(int n) {
    int[][] matrix = new int[n][n];
    int topRow = 0, bottomRow = n - 1, leftCol = 0, rightCol = n - 1;
    int curr = 1;

    while (curr <= n * n) {
        // topRow - leftCol to rightCol
        for (int j = leftCol; j <= rightCol && curr <= n * n; j++) {
            matrix[topRow][j] = curr++;
        }
        topRow++;

        // rightCol - topRow to bottomRow
        for (int i = topRow; i <= bottomRow && curr <= n * n; i++) {
            matrix[i][rightCol] = curr++;
        }
        rightCol--;

        // bottomRow - rightCol to leftCol
        for (int j = rightCol; j >= leftCol && curr <= n * n; j--) {
            matrix[bottomRow][j] = curr++;
        }
        bottomRow--;

        // leftCol - bottomRow to topRow
        for (int i = bottomRow; i >= topRow && curr <= n * n; i--) {
            matrix[i][leftCol] = curr++;
        }
        leftCol++;
    }

    return matrix;
}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n");
    int n = sc.nextInt();

    System.out.println("spiral matrix");
    int[][] matrix = generateSpiral(n);
    printMatrix(matrix);
    sc.close();
    
}
}