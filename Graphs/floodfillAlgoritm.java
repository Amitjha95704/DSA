package Graphs;

public class floodfillAlgoritm {
    public static void helper(int[][] image, int sr, int sc, int color, boolean vis[][], int orgCol) {

        if(sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length || vis[sr][sc] || image[sr][sc] != orgCol ){
            return;
        }

        // Mark as visited
        vis[sr][sc] = true;
        // Change color
        image[sr][sc] = color;

        // right
        helper(image, sr, sc + 1, color, vis, orgCol);
        // left
        helper(image, sr, sc - 1, color, vis, orgCol);
        // up
        helper(image, sr - 1, sc, color, vis, orgCol);
        // down
        helper(image, sr + 1, sc, color, vis, orgCol);
    }

    public static int[][] floodfillQuestion(int[][] image, int sr, int sc, int color) {
        boolean vis[][] = new boolean[image.length][image[0].length];
        helper(image, sr, sc, color, vis, image[sr][sc]);
        return image;
    }

    public static void printImage(int[][] image) {
        for (int[] row : image) {
            for (int pixel : row) {
                System.out.print(pixel + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] image = {
            {1, 1, 0, 0},
            {1, 1, 1, 0},
            {0, 0, 1, 1},
            {0, 0, 1, 1}
        };
        floodfillQuestion(image, 1, 1, 2);
        printImage(image);
    }
}
