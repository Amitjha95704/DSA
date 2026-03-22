package BinarySearchTree;

// sorted array to balanced bst
public class question1 {

    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;

        }
    }

    public static void preorder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static Node createBst(int arr[], int si, int end) {
        if (si > end) {
            return null;
        }

        int mid = (si + end) / 2;
        Node root = new Node(arr[mid]);
        root.left = createBst(arr, si, mid - 1);
        root.right = createBst(arr, mid + 1, end);
        return root;

    }

    public static void main(String[] args) {
        int arr[] = { 3, 6, 5, 8, 10, 11, 12 };

        //             8
                //   /   \ 
                //   6    11
                //  / \   /  \
                // 3   5  10  12
        Node root = createBst(arr, 0, arr.length-1); 
        preorder(root);
    }
}
