// n-Queens we are writing code for in which place we can place the Q
package Backtracking;

// for print only one solution

// public class chessboard {

//     public static boolean isSafe(char board[][], int row, int col){
//         // vertical up
//         for(int i=row-1; i>=0; i--){
//             if(board[i][col] == 'Q'){
//                 return false;
//             }    
//         }

//         // diagonal left up

//         for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--){
//             if(board[i][j] == 'Q'){
//                 return false;
//             }
//         }
//         // diagonal right up

//         for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++){
//             if(board[i][j] == 'Q'){
//                 return false;
//             }
//         }

//         return true;

//     }

//     // for print only one solution we have change the boolean 

//     public static boolean nQuees(char board[][], int row) {
//         // base
//         if (row == board.length) {
//             printBoard(board);
//             count++;
//             
//             return true;
//         }

//         // coloum loop
//         for (int j = 0; j < board.length; j++) {
//             if(isSafe(board, row, j)){
//             board[row][j] = 'Q';
//         // for print one solution only
//            if(nQuees(board, row + 1)){
//             return true;
//            }
//             board[row][j] = 'X';
//             }
//         }
//         return false;
//     }

//     public static void printBoard(char board[][]) {
      
//         System.out.println("------------chess board--------------");
//         for (int i = 0; i < board.length; i++) {
//             for (int j = 0; j < board.length; j++) {
//                 System.out.print(board[i][j] + " ");
//             }
//             System.out.println();
            
//         }
        
     
//     }

//     static int count = 0;

//     public static void main(String[] args) {
//         int n = 4;
//         char board[][] = new char[n][n];
//         // initialize

//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < n; j++) {
//                 board[i][j] = 'X';

//             }
//         }
//         if(nQuees(board, 0)){
//             System.out.println("solution is possible ");
//             printBoard(board);
//         } else {
//             System.out.println("solution is not possible");
//         }

//                 System.out.println("total ways to solve quees : " + count);
//     }

// }


// for all posibble value
public class chessboard {

    public static boolean isSafe(char board[][], int row, int col) {
        // Check vertical up
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // Check diagonal left up
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // Check diagonal right up
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    // Modified method to find all solutions
    public static void nQueens(char board[][], int row) {
        // Base case: all queens are placed
        if (row == board.length) {
            printBoard(board);
            count++;  // Count the number of solutions
            return;  // Do not return true, just return to continue searching for more solutions
        }

        // Try placing a queen in each column of the current row
        for (int j = 0; j < board.length; j++) {
            if (isSafe(board, row, j)) {
                board[row][j] = 'Q';  // Place the queen
                nQueens(board, row + 1);  // Recur to place the queen in the next row
                board[row][j] = 'X';  // Backtrack and remove the queen
            }
        }
    }

    // Method to print the chessboard
    public static void printBoard(char board[][]) {
        System.out.println("------------chess board--------------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Counter to keep track of the number of solutions
    static int count = 0;

    public static void main(String[] args) {
        int n = 4;  // Change the value of n for different board sizes
        char board[][] = new char[n][n];

        // Initialize the board with 'X'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'x';
            }
        }

        // Call the function to solve the N-Queens problem
        nQueens(board, 0);

        // Output the total number of ways to place the queens
        System.out.println("Total ways to solve the N-Queens problem: " + count);
    }
}
