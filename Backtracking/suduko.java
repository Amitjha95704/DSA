package Backtracking;

public class suduko {
    public static boolean isSafe(int suduko[][], int row, int col, int digit){
        // coloumn
        for(int i=0; i<=8; i++){
            if(suduko[i][col] == digit){
                return false;
            }
        }

        // for row
        for(int j=0; j<=8; j++){
            if(suduko[row][j] == digit){
                return false;
            }
        }

        // grid

        int sr = (row/3) * 3;
        int sc = (col/3) * 3;
        for(int i=sr; i<sr+3; i++ ){
            for(int j=sc; j<sc+3; j++){
                if(suduko[i][j] == digit){
                return false;
                }
            }
        }
        return true;
    }


    public static boolean sudukoSolver(int suduko[][], int row, int col){
        // base
        if(row == 9 && col == 0){
            return true;
        } 
        // recursion
        int nextRow = row, nextCol = col+1;
        if(col+1 == 9){
            nextRow = row+1;
            nextCol = 0;
        }

        if(suduko[row][col] != 0){
          return sudukoSolver(suduko, nextRow, nextCol);
        }

        for(int digit=1; digit<=9; digit++){
            if(isSafe(suduko, row, col,digit)){
                suduko[row][col] = digit;
                if(sudukoSolver(suduko, nextRow, nextCol)){
                   return true;
                } 
                suduko[row][col] = 0;
            }
        }
        return false;
    }


    public static void printSuduko(int suduko[][]){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                System.out.print(suduko[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int suduko[][] = { { 3, 0, 6, 5, 0, 8, 4, 0, 0 },
        { 5, 2, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 8, 7, 0, 0, 0, 0, 3, 1 },
        { 0, 0, 3, 0, 1, 0, 0, 8, 0 },
        { 9, 0, 0, 8, 6, 3, 0, 0, 5 },
        { 0, 5, 0, 0, 9, 0, 6, 0, 0 },
        { 1, 3, 0, 0, 0, 0, 2, 5, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 7, 4 },
        { 0, 0, 5, 2, 0, 6, 3, 0, 0 } };

        if(sudukoSolver(suduko, 0, 0)){
            System.out.println("solution exist");
            printSuduko(suduko);
        } else {
            System.out.println("solution does not exist");
        }
    }
}
